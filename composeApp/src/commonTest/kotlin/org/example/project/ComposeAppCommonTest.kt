package org.example.project

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

class ComposeAppCommonTest: FreeSpec() {

    init {
        "example" {
            3 shouldBe (1 + 2)
        }
    }
}