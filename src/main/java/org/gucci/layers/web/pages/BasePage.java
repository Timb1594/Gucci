package org.gucci.layers.web.pages;

import org.gucci.layers.web.manager.ElementManager;

public abstract class BasePage <T extends BasePage> {
    public abstract T  waitForPageLoaded();
    protected final ElementManager elementManager = new ElementManager();
}
