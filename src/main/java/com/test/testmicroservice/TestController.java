package com.test.testmicroservice;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/get")
    public Mono<Map<String,Object>> get() {
        return Mono.just(Map.of("message", "hello from testmicroservice", "path", "/get"));
    }

    @PostMapping(path = "/post", consumes = MediaType.TEXT_PLAIN_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
    public Mono<String> postPlain(@RequestBody String body) {
        return Mono.just("received: " + body);
    }

    @PostMapping(path = "/postjson", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<Map<String,Object>> postJson(@RequestBody Map<String,Object> payload) {
        return Mono.just(Map.of("received", payload, "note", "json received"));
    }

    @GetMapping("/image/webp")
    public Mono<String> image() {
        return Mono.just("image placeholder (webp)");
    }

    @GetMapping("/httpbin/anything/png")
    public Mono<Map<String,Object>> anythingPng() {
        return Mono.just(Map.of(
                "message", "testmicroservice /httpbin/anything/png",
                "path", "/httpbin/anything/png"
        ));
    }

}
