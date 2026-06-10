package com.marcusferreira.post.service.commons

import com.fasterxml.uuid.Generators
import com.fasterxml.uuid.impl.TimeBasedEpochGenerator
import java.util.UUID

class IdGenerator {

    companion object {
        private val timeBasedEpochGenerator: TimeBasedEpochGenerator = Generators.timeBasedEpochGenerator()

        fun generateTimeBasedUUID(): UUID {
            return timeBasedEpochGenerator.generate()
        }
    }

}