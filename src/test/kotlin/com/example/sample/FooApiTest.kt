package com.example.sample

import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.content
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import org.springframework.test.web.servlet.setup.MockMvcBuilders

class FooApiTest {
    val controller = FooController()
    val mockMvc: MockMvc = MockMvcBuilders.standaloneSetup(controller).build()

    val path = "/sample/api/foo"

    @Nested
    inner class `GET foo` {
        @Test
        fun `should return 200 with hello message when responseCode is 200`() {
            mockMvc
                .perform(
                    get(path)
                        .param("responseCode", "200")
                        .accept(MediaType.APPLICATION_JSON),
                ).andExpect(status().isOk)
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
        }
    }
}
