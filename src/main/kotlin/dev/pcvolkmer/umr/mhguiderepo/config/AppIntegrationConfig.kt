/*
 * This file is part of mhguide-repo
 *
 * Copyright (c) 2026  Paul-Christian Volkmer and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published
 * by the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package dev.pcvolkmer.umr.mhguiderepo.config

import dev.pcvolkmer.umr.mhguiderepo.service.FileUploadEvent
import org.slf4j.LoggerFactory
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.ApplicationEventPublisher
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.integration.dsl.IntegrationFlow
import org.springframework.integration.dsl.Pollers
import org.springframework.integration.file.dsl.Files
import org.springframework.util.Assert
import java.io.File
import kotlin.time.Duration.Companion.seconds
import kotlin.time.toJavaDuration

@ConfigurationProperties(AppSourceFsProperties.NAME)
data class AppSourceFsProperties(
    val active: Boolean = false,
    var dir: File?
) {
    companion object {
        const val NAME = "app.source.fs"
    }
}

@Configuration
@EnableConfigurationProperties(AppSourceFsProperties::class)
@ConditionalOnProperty(name = ["app.source.fs.active"], havingValue = "true")
class AppIntegrationConfig {

    @Bean
    @ConditionalOnProperty(name = ["app.source.fs.dir"])
    fun fileInputFlow(
        applicationEventPublisher: ApplicationEventPublisher,
        appSourceFsProperties: AppSourceFsProperties
    ): IntegrationFlow {
        val sourceDir = appSourceFsProperties.dir
        Assert.state(null != sourceDir && sourceDir.isDirectory) {
            "Property 'app.source.fs.active' is 'true' but source directory is not available"
        }
        logger.info("Watching directory '{}' for MAF files", appSourceFsProperties.dir!!.canonicalPath)
        return IntegrationFlow
            .from(
                Files.inboundAdapter(sourceDir!!).patternFilter("*.json")
            ) { e -> e.poller(Pollers.fixedDelay(10.seconds.toJavaDuration())) }
            .log()
            .handle { msg ->
                applicationEventPublisher.publishEvent(FileUploadEvent(File(msg.payload.toString())))
            }
            .get()
    }

    companion object {
        private val logger = LoggerFactory.getLogger(AppIntegrationConfig::class.java)
    }

}
