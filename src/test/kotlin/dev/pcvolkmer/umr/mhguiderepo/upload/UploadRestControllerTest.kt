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
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.springframework.context.ApplicationEventPublisher
import org.springframework.http.MediaType
import org.springframework.mock.web.MockMultipartFile
import org.springframework.test.context.junit.jupiter.SpringExtension
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import org.springframework.test.web.servlet.setup.MockMvcBuilders

@ExtendWith(SpringExtension::class)
@ExtendWith(MockitoExtension::class)
class UploadRestControllerTest {

    private lateinit var mockMvc: MockMvc
    private lateinit var applicationEventPublisher: ApplicationEventPublisher

    @BeforeEach
    fun setup(
        @Mock applicationEventPublisher: ApplicationEventPublisher
    ) {
        val controller = UploadRestController(applicationEventPublisher)
        this.mockMvc = MockMvcBuilders.standaloneSetup(controller).build()
        this.applicationEventPublisher = applicationEventPublisher
    }

    @Test
    fun shouldSendUploadEventForJsonUpload() {
        val file = MockMultipartFile("file", "test.json", "application/json", "{}".toByteArray());

        mockMvc.perform(
            MockMvcRequestBuilders.multipart("/uploads").file(file)
        )
            .andExpect(status().is2xxSuccessful)

        verify(
            applicationEventPublisher,
            times(1)
        ).publishEvent(any<FileUploadedEvent>())
    }

    @Test
    fun shouldSendDeletionRequestEvent() {
        mockMvc.perform(
            delete("/uploads/{id}", 1)
                .accept(MediaType.APPLICATION_JSON)
        )
            .andExpect(status().is2xxSuccessful)

        verify(
            applicationEventPublisher,
            times(1)
        ).publishEvent(any<FileDeletionRequestedEvent>())
    }

}
