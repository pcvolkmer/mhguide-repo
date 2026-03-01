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

import dev.pcvolkmer.umr.mhguiderepo.normalizedTumorSampleBarcode
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam

@Controller
class HomeController {

    @GetMapping(path = ["/"])
    fun index(
        @RequestParam(required = false, defaultValue = "") l: String,
        @RequestParam(required = false, defaultValue = "") y: String,
        @RequestParam(required = false, defaultValue = "") s: String,
        @RequestParam(required = false, defaultValue = "") code: String,
        model: Model
    ): String {
        val c = "$l/20$y/$s"
        if (l.isNotBlank() && y.toIntOrNull() != null && s.toIntOrNull() != null && y.toIntOrNull()!! > 0 && s.toIntOrNull()!! > 0) {
            // Todo: Implement variant selection
        } else if (code.normalizedTumorSampleBarcode().isPresent) {
            val (l, year, s) = code.split('/')
            val y = year.subSequence(2, 4)
            return "redirect:/?l=$l&y=$y&s=$s"
        } else {
            model.addAttribute("invalidcode", c != "/20/" && !c.normalizedTumorSampleBarcode().isPresent)
        }
        return "index"
    }

}
