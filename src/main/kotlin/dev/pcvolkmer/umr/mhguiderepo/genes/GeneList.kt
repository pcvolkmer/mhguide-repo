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

import org.apache.commons.csv.CSVFormat
import java.io.InputStreamReader
import java.util.*


object GeneList {

    fun findByHgncId(hgncId: String?): Optional<Gene> {
        return Optional.ofNullable(
            genes().first({ gene -> gene.hgncId.equals(hgncId, true) })
        )
    }

    fun findBySymbol(symbol: String?): Optional<Gene> {
        return Optional.ofNullable(
            genes().first { gene -> gene.symbol.equals(symbol, ignoreCase = true) }
        )
    }

    private fun genes(): List<Gene> {
        val result = ArrayList<Gene>()

        val inputStream =
            GeneList::class.java.classLoader.getResourceAsStream("genes.csv") ?: return emptyList()

        val parser =
            CSVFormat.RFC4180
                .builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .setDelimiter('\t')
                .get()
                .parse(InputStreamReader(inputStream))
        for (row in parser) {
            result.add(
                Gene(
                    row["HGNC ID"],
                    row["Ensembl ID(supplied by Ensembl)"],
                    row["Approved symbol"],
                    row["Approved name"],
                    row["Chromosome"]
                )
            )
        }

        return result
    }
}
