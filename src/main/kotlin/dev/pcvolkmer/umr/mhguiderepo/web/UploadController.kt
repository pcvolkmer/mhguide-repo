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
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.multipart.MultipartFile

@Controller
class UploadController {

    @GetMapping(path = ["/uploads"])
    fun index(model: Model): String {
        TODO("select existing uploads")
        return "uploads"
    }

    @PostMapping(path = ["/uploads"])
    fun upload(file: MultipartFile): String {
        return "redirect:/uploads"
    }

    @GetMapping(path = ["/uploads/{id}"])
    fun uploads(@PathVariable id: MafUploadId, model: Model): String {
        return "upload"
    }

}
