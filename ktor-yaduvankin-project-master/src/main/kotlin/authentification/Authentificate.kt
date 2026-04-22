package com.example.authentification

import io.ktor.util.*
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec


private val hashKey = System.getenv("HASHKEY").toByteArray()
private val hmaccKey = SecretKeySpec(hashKey, "HmacSHA1")


fun hash(password: String): String {
    val hmac: Mac = Mac.getInstance("HmacSHA1")
    hmac.init(hmaccKey)

    return  hex(hmac.doFinal(password.toByteArray(Charsets.UTF_8)))
}