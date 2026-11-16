package com.example.cookbookapi

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CookBookApiApplication

fun main(args: Array<String>) {
    runApplication<CookBookApiApplication>(*args)
}
