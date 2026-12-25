package com.example.reply.data

import androidx.annotation.StringRes

data class Email(
    val id: Long,
    val sender: String,
    @StringRes val subject: Int,
    @StringRes val body: Int,
    val mailbox: MailboxType = MailboxType.Inbox,
    val createdAt: String = "20m ago"
)
