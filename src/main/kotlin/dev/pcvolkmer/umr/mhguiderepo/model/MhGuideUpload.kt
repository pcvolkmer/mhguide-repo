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


package dev.pcvolkmer.umr.mhguiderepo.model

import org.apache.commons.codec.digest.DigestUtils
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.Id
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.relational.core.mapping.Table
import org.springframework.data.repository.CrudRepository
import java.time.Instant
import java.util.*

typealias MhGuideUploadId = Long

@Table("upload")
data class MhGuideUpload(
    @Id val id: MhGuideUploadId? = null,
    val filename: String,
    val content: String,
    val hash: String = DigestUtils.sha256Hex(content),
    @CreatedDate
    val createdAt: Instant = Instant.now(),
    @LastModifiedDate
    val modifiedAt: Instant? = null
)

interface MhGuideUploadRepository : CrudRepository<MhGuideUpload, MhGuideUploadId> {
    fun findAllByOrderByCreatedAtDesc(): Iterable<MhGuideUpload>

    fun findByHash(hash: String): Optional<MhGuideUpload>
}
