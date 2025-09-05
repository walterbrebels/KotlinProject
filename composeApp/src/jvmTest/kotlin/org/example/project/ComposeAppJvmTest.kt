package org.example.project

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

class ComposeAppJvmTest: FreeSpec() {

    init {
        "example" {
            3 shouldBe (1 + 2)
        }
    }
}