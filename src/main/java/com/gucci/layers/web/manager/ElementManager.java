package com.gucci.layers.web.manager;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;

public class ElementManager {
    private final int DELAY = 30;

    public ElementManager click(SelenideElement element){
        element
                .shouldBe(visible, Duration.ofSeconds(DELAY))
                .shouldBe(enabled, Duration.ofSeconds(DELAY))
                .shouldNotHave(attribute("disabled"),Duration.ofSeconds(DELAY))
                .shouldBe()
    }
}
