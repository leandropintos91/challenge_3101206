package com.example.challenge_31012026.metrics

import org.springframework.stereotype.Component
import java.util.concurrent.atomic.AtomicInteger

@Component
class CloudWatch {
    private val filesUploaded = AtomicInteger(0)
    private val filesRead = AtomicInteger(0)
    private val notFoundErrors = AtomicInteger(0)

    fun fileUploaded() {
        filesUploaded.incrementAndGet()
    }

    fun fileRead() {
        filesRead.incrementAndGet()
    }

    fun notFoundError() {
        notFoundErrors.incrementAndGet()
    }

    fun getFilesUploaded(): Int = filesUploaded.get()
    fun getFilesRead(): Int = filesRead.get()
    fun getNotFoundErrors(): Int = notFoundErrors.get()
}
