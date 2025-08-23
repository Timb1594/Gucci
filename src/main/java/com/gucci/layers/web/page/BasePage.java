package com.gucci.layers.web.page;

public abstract class BasePage <T extends BasePage {
    public abstract T waitForPageLoaded();
    protected finaL ElemenentManager elementManager;
}
