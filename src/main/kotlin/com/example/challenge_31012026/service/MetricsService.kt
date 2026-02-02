package com.example.challenge_31012026.service

import com.example.challenge_31012026.metrics.CloudWatch
import com.example.challenge_31012026.dto.Metrics
import org.springframework.stereotype.Service

@Service
class MetricsService(private val metricsHolder: CloudWatch) {
    fun getCloudWatchReads(): Metrics {
        return Metrics(
            uploads = metricsHolder.getFilesUploaded(),
            reads = metricsHolder.getFilesRead(),
            errors = metricsHolder.getNotFoundErrors()
        )
    }
}
