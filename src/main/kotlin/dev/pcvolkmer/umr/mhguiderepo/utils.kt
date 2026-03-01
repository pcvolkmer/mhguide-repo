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

package dev.pcvolkmer.umr.mhguiderepo

import java.util.*

fun String.normalizedTumorSampleBarcode(): Optional<String> {
    val normalizedRegex = "[EHNRZ]/20\\d{2}/\\d+".toRegex()
    val otherRegex = "([EHNRZ])(\\d+)-(\\d{2})_?.*".toRegex()

    if (this matches normalizedRegex) {
        return Optional.of(this)
    } else if (this matches otherRegex) {
        val matches = otherRegex.find(this) ?: return Optional.empty()
        val (letter, number, shortYear) = matches.destructured
        return Optional.of("$letter/20$shortYear/$number")
    }

    return Optional.empty()
}
