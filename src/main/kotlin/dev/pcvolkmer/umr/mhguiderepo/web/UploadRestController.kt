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

package dev.pcvolkmer.umr.mhguiderepo.web

import dev.pcvolkmer.umr.mhguiderepo.model.MafUploadId
import dev.pcvolkmer.umr.mhguiderepo.model.MafUploadRepository
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
class UploadRestController(
    private val mafUploadRepository: MafUploadRepository
) {

    @DeleteMapping(path = ["/uploads/{id}"])
    fun deleteUpload(@PathVariable id: MafUploadId) {
        mafUploadRepository.deleteById(id)
    }

}
