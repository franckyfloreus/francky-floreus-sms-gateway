package com.emrepbu.smsgateway.domain.model

data class ApiConfig(
    val enabled: Boolean = true,
    val apiUrl: String = "https://script.google.com/macros/s/AKfycbxBITuXxupos3lr3VOL6RApAL5BN6iiqvBfu9gjaseX6IqS2vj1sf4HI8qRLhgZReYv6w/exec",
    val authToken: String = "",
    val customSenderName: String = ""
)
