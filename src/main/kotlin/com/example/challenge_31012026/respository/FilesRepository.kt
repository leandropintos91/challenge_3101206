package com.example.challenge_31012026.respository

import org.springframework.stereotype.Service
import com.example.challenge_31012026.exceptions.FileNotFoundException
import com.example.challenge_31012026.dto.FilesDto
import java.nio.file.Files
import java.nio.file.Paths
import java.nio.file.StandardOpenOption

@Service
class FilesRepository {
	fun saveFile(filesDto: FilesDto) {
		val storagePath = Paths.get("storage", filesDto.filename)
		Files.write(
			storagePath,
			filesDto.content.toByteArray(),
			StandardOpenOption.CREATE,
			StandardOpenOption.TRUNCATE_EXISTING
		)
	}

	fun readFile(filename: String): String {
		val storagePath = Paths.get("storage", filename)
		if (!Files.exists(storagePath)) {
			throw FileNotFoundException("File not found: $filename")
		}
		return Files.readString(storagePath)
	}

    
}
