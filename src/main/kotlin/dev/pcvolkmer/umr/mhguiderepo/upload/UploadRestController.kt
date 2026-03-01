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

package dev.pcvolkmer.umr.mhguiderepo.upload

import dev.pcvolkmer.umr.mhguiderepo.FileDeletionRequestedEvent
import dev.pcvolkmer.umr.mhguiderepo.FileUploadedEvent
import dev.pcvolkmer.umr.mhguiderepo.model.MhGuideUploadId
import org.springframework.context.ApplicationEventPublisher
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.multipart.MultipartFile
import java.util.zip.ZipInputStream

@RestController
class UploadRestController(
    private val applicationEventPublisher: ApplicationEventPublisher
) {

    @PostMapping(path = ["/uploads"])
    fun upload(file: MultipartFile) {
        if (file.contentType == "application/json") {
            applicationEventPublisher.publishEvent(FileUploadedEvent(
                String(file.inputStream.readAllBytes()))
            )
        } else if (file.contentType == "application/zip") {
            val zip = ZipInputStream(file.inputStream)
            val entry = zip.nextEntry
            if (null != entry && entry.name.endsWith(".json")) {
                applicationEventPublisher.publishEvent(FileUploadedEvent(
                    String(zip.readAllBytes()))
                )
            }
        }


    }

    @DeleteMapping(path = ["/uploads/{id}"])
    fun deleteUpload(@PathVariable id: MhGuideUploadId) {
        applicationEventPublisher.publishEvent(FileDeletionRequestedEvent(id))
    }

}

