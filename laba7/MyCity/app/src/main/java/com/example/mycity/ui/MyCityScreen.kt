package com.example.mycity.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.LocalMovies
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.mycity.R
import com.example.mycity.model.CategoryType
import com.example.mycity.model.Place

enum class MyCityScreen(@StringRes val titleRes: Int) {
    Categories(R.string.categories_title),
    Places(R.string.places_title),
    Details(R.string.details_title)
}

@Composable
fun MyCityApp(
    windowSize: WindowWidthSizeClass,
    viewModel: MyCityViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val uiState by viewModel.uiState.collectAsState()

    when (windowSize) {
        WindowWidthSizeClass.Expanded -> {
            MyCityExpandedLayout(
                uiState = uiState,
                onCategorySelected = { viewModel.selectCategory(it) },
                onPlaceSelected = { viewModel.selectPlace(it) }
            )
        }
        WindowWidthSizeClass.Medium -> {
            Row(modifier = Modifier.fillMaxSize()) {
                MyCityNavigationRail(
                    selectedCategory = uiState.currentCategory,
                    onCategorySelected = { category ->
                        viewModel.selectCategory(category)
                        navController.navigate(MyCityScreen.Places.name) {
                            popUpTo(MyCityScreen.Categories.name)
                        }
                    }
                )
                MyCityCompactNavigation(
                    uiState = uiState,
                    viewModel = viewModel,
                    navController = navController,
                    modifier = Modifier.weight(1f)
                )
            }
        }
        else -> {
            MyCityCompactNavigation(
                uiState = uiState,
                viewModel = viewModel,
                navController = navController
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MyCityCompactNavigation(
    uiState: MyCityUiState,
    viewModel: MyCityViewModel,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = MyCityScreen.valueOf(
        backStackEntry?.destination?.route ?: MyCityScreen.Categories.name
    )

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    val title = when (currentScreen) {
                        MyCityScreen.Categories -> stringResource(R.string.app_name)
                        MyCityScreen.Places -> stringResource(uiState.currentCategory.titleRes)
                        MyCityScreen.Details -> uiState.selectedPlace.name
                    }
                    Text(title)
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                navigationIcon = {
                    if (navController.previousBackStackEntry != null) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.back_button)
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MyCityScreen.Categories.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(MyCityScreen.Categories.name) {
                CategoriesListScreen(
                    onCategoryClick = { category ->
                        viewModel.selectCategory(category)
                        navController.navigate(MyCityScreen.Places.name)
                    }
                )
            }
            composable(MyCityScreen.Places.name) {
                PlacesListScreen(
                    places = uiState.places,
                    selectedPlace = null,
                    onPlaceClick = { place ->
                        viewModel.selectPlace(place)
                        navController.navigate(MyCityScreen.Details.name)
                    }
                )
            }
            composable(MyCityScreen.Details.name) {
                PlaceDetailScreen(place = uiState.selectedPlace)
            }
        }
    }
}

@Composable
private fun MyCityExpandedLayout(
    uiState: MyCityUiState,
    onCategorySelected: (CategoryType) -> Unit,
    onPlaceSelected: (Place) -> Unit
) {
    PermanentNavigationDrawer(
        drawerContent = {
            PermanentDrawerSheet(modifier = Modifier.width(220.dp)) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp)
                )
                CategoryType.entries.forEach { category ->
                    NavigationDrawerItem(
                        selected = uiState.currentCategory == category,
                        onClick = { onCategorySelected(category) },
                        icon = { Icon(categoryIcon(category), contentDescription = null) },
                        label = { Text(stringResource(category.titleRes)) },
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                }
            }
        }
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            PlacesListScreen(
                places = uiState.places,
                selectedPlace = uiState.selectedPlace,
                onPlaceClick = onPlaceSelected,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
            PlaceDetailScreen(
                place = uiState.selectedPlace,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
        }
    }
}

@Composable
private fun MyCityNavigationRail(
    selectedCategory: CategoryType,
    onCategorySelected: (CategoryType) -> Unit
) {
    NavigationRail {
        CategoryType.entries.forEach { category ->
            NavigationRailItem(
                selected = selectedCategory == category,
                onClick = { onCategorySelected(category) },
                icon = { Icon(categoryIcon(category), contentDescription = stringResource(category.titleRes)) }
            )
        }
    }
}

@Composable
private fun CategoriesListScreen(
    onCategoryClick: (CategoryType) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(CategoryType.entries) { category ->
            Card(
                onClick = { onCategoryClick(category) },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = categoryIcon(category),
                        contentDescription = null,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = stringResource(category.titleRes),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun PlacesListScreen(
    places: List<Place>,
    selectedPlace: Place?,
    onPlaceClick: (Place) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(places, key = { it.id }) { place ->
            val isSelected = selectedPlace?.id == place.id
            Card(
                onClick = { onPlaceClick(place) },
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant
                    }
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(place.imageRes),
                        contentDescription = place.name,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(text = place.name, style = MaterialTheme.typography.titleMedium)
                        Text(text = place.address, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun PlaceDetailScreen(
    place: Place,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Image(
            painter = painterResource(place.imageRes),
            contentDescription = place.name,
            modifier = Modifier
                .size(120.dp)
                .align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = place.name,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = place.address,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = place.description,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

private fun categoryIcon(category: CategoryType): ImageVector = when (category) {
    CategoryType.Restaurants -> Icons.Default.Restaurant
    CategoryType.Parks -> Icons.Default.Park
    CategoryType.Cafes -> Icons.Default.Coffee
    CategoryType.Cinemas -> Icons.Default.LocalMovies
    CategoryType.Malls -> Icons.Default.ShoppingBag
}

@Preview(showBackground = true)
@Composable
fun MyCityCompactPreview() {
    MaterialTheme {
        Surface {
            MyCityApp(windowSize = WindowWidthSizeClass.Compact)
        }
    }
}

@Preview(showBackground = true, widthDp = 1000)
@Composable
fun MyCityExpandedPreview() {
    MaterialTheme {
        Surface {
            MyCityApp(windowSize = WindowWidthSizeClass.Expanded)
        }
    }
}
