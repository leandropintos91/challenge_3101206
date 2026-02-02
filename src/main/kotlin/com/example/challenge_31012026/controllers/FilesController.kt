package com.example.challenge_31012026.controllers

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import com.example.challenge_31012026.respository.FilesRepository
import com.example.challenge_31012026.dto.FilesDto
import com.example.challenge_31012026.service.MetricsService
import com.example.challenge_31012026.dto.Metrics

import com.example.challenge_31012026.exceptions.FileNotFoundException
import com.example.challenge_31012026.metrics.CloudWatch


@RestController
class FilesController(
	private var filesRepository: FilesRepository,
	private var cloudWatch: CloudWatch,
	private var metricsService: MetricsService
) {

	@GetMapping("/metrics")
	fun getMetrics(): Metrics {
		return metricsService.getCloudWatchReads()
	}

	@PostMapping("/files")
	fun postFiles(@RequestBody request: FilesDto): ResponseEntity<String> {
		return try {
			filesRepository.saveFile(request)
            cloudWatch.fileUploaded()
			ResponseEntity.ok("File saved: ${request.filename}")
		} catch (e: Exception) {
			e.printStackTrace()
			ResponseEntity.internalServerError().body("Error when saving file: ${e.message}")
		}
	}

    @GetMapping("/files/{filename}")
	fun getFile(@PathVariable filename: String): ResponseEntity<String> {
		return try {
			val content = filesRepository.readFile(filename)
            cloudWatch.fileRead()
			ResponseEntity.ok(content)
		} catch (e: FileNotFoundException) {
            cloudWatch.notFoundError()
			ResponseEntity.status(404).body("File not found: $filename")
		} catch (e: Exception) {
			ResponseEntity.internalServerError().body("Error reading file: ${e.message}")
		}
	}
    
}
