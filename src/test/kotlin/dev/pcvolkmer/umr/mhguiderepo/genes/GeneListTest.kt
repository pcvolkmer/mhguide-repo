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

import dev.pcvolkmer.umr.mhguiderepo.genes.GeneList.findByHgncId
import dev.pcvolkmer.umr.mhguiderepo.genes.GeneList.findBySymbol
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import java.util.*

class GeneListTest {

    @Test
    fun findByHgncId() {
        val actual: Optional<Gene> = findByHgncId("HGNC:1097")

        assertThat(actual)
            .isPresent()
            .hasValueSatisfying(
                { gene ->
                    assertThat(gene?.hgncId).isEqualTo("HGNC:1097")
                    assertThat(gene?.ensemblId).isEqualTo("ENSG00000157764")
                    assertThat(gene?.symbol).isEqualTo("BRAF")
                    assertThat(gene?.name).isEqualTo("B-Raf proto-oncogene, serine/threonine kinase")
                    assertThat(gene?.chromosome).isEqualTo("7q34")
                    assertThat(gene?.getChromosomesInPropertyForm()).containsOnly("chr7")
                })
    }

    @Test
    fun findByHgncSymbol() {
        val actual: Optional<Gene> = findBySymbol("ABCD1")

        assertThat(actual)
            .isPresent()
            .hasValueSatisfying(
                { gene ->
                    assertThat(gene?.hgncId).isEqualTo("HGNC:61")
                    assertThat(gene?.ensemblId).isEqualTo("ENSG00000101986")
                    assertThat(gene?.symbol).isEqualTo("ABCD1")
                    assertThat(gene?.name).isEqualTo("ATP binding cassette subfamily D member 1")
                    assertThat(gene?.chromosome).isEqualTo("Xq28")
                    assertThat(gene?.getChromosomesInPropertyForm()).containsOnly("chrX")
                })
    }

}
