import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class TasksTest {
    @Test
    fun testIsPrime() {
        assertTrue(isPrime(2))
        assertTrue(isPrime(5))
        assertTrue(!isPrime(4))
    }

    @Test
    fun testQuadratic() {
        assertEquals(1.0, discriminant(1.0, -5.0, 6.0))
        assertEquals(2, rootsNumber(1.0, -5.0, 6.0))
        assertEquals(1, rootsNumber(1.0, -2.0, 1.0))
        assertEquals(0, rootsNumber(1.0, 0.0, 1.0))
    }

    @Test
    fun testNumberArrayHelper() {
        val helper = NumberArrayHelper(intArrayOf(-2, 4, 5, -1, 3))
        assertEquals(12, helper.sumOfPositive())
        assertEquals(120, helper.product())
        assertEquals(1.8, helper.average(), 1e-6)
    }

    @Test
    fun testVector() {
        val v1 = Vector(1.0, 2.0, 3.0)
        val v2 = Vector(3.0, 2.0, 1.0)
        assertEquals(10.0, v1 * v2, 1e-6)
        assertEquals(10.0, v1 scalar v2, 1e-6)
        assertEquals(10.0, dotProduct(v1, v2), 1e-6)
    }
}
