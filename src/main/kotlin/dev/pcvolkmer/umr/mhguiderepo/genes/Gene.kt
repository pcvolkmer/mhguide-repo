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

package dev.pcvolkmer.umr.mhguiderepo.genes


data class Gene(
    val hgncId: String,
    val ensemblId: String,
    val symbol: String,
    val name: String,
    val chromosome: String,
) {

    /**
     * Returns a list of chromosomes using form 'chr?'
     *
     * @return a list of chromosomes
     */
    fun getChromosomesInPropertyForm(): List<String> {
        return this.chromosome.split(" ".toRegex()).dropLastWhile { it.isEmpty() }.toTypedArray().mapNotNull(
            { value ->
                val match = "^(\\d+|X|Y)".toRegex().find(value)
                    ?: return@mapNotNull null
                return@mapNotNull String.format("chr%s", match.value)
            })
    }


}
