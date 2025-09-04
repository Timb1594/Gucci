package org.gucci.layers.web.pages.selections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.gucci.layers.web.pages.BasePage;

import static com.codeborne.selenide.Selenide.$x;

public class TestCasesPage extends BasePage<TestCasesPage> {
    public SelenideElement testCasesHeader = $x("//h2[@class='title text-center']");

    @Override
    public TestCasesPage waitForPageLoaded() {
        testCasesHeader.shouldBe(Condition.visible);
        return this;
    }

}
