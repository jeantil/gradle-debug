package com.example.sample

import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod

@Validated
@RequestMapping("\${api.base-path:}")
interface FooApi {
    @RequestMapping(
            method = [RequestMethod.GET],
            value = ["/sample/api/foo"],
            produces = ["application/json"]
    )
    fun operation(): ResponseEntity<String>{
        return ResponseEntity.ok("foo")
    }
}