package com.example.reply.data

import com.example.reply.R

object LocalEmailsDataProvider {
    val allEmails = listOf(
        Email(1L, "Google Express", R.string.email_1_subject, R.string.email_1_body, MailboxType.Inbox, "20m ago"),
        Email(2L, "Ali Connors", R.string.email_2_subject, R.string.email_2_body, MailboxType.Inbox, "40m ago"),
        Email(3L, "Sandra Adams", R.string.email_3_subject, R.string.email_3_body, MailboxType.Sent, "2h ago"),
        Email(4L, "Trevor Hansen", R.string.email_4_subject, R.string.email_4_body, MailboxType.Inbox, "5h ago"),
        Email(5L, "Me", R.string.email_5_subject, R.string.email_5_body, MailboxType.Drafts, "1d ago"),
        Email(6L, "PromoBot", R.string.email_6_subject, R.string.email_6_body, MailboxType.Spam, "3d ago")
    )

    val defaultEmail = allEmails.first()
}
