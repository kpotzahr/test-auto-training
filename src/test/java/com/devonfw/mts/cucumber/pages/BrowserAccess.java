package com.devonfw.mts.cucumber.pages;

import java.util.Arrays;

import org.springframework.stereotype.Component;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

@Component
public class BrowserAccess {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext browserContext;
    private Page page;

    public Page page() {
        if (null == page) {
            openBrowser();
        }

        return page;
    }

    public void openBrowser() {
        if (null != page) {
            return;
        }
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(true)
                .setArgs(Arrays.asList("--lang=en", "--disable-search-engine-choice-screen")));
        browserContext = browser.newContext(new Browser.NewContextOptions().setLocale("en"));
        browserContext.setDefaultTimeout(30_000);
        page = browserContext.newPage();
    }

    public boolean isBrowserOpen() {
        return null != page;
    }

    public void closeBrowser() {
        if (null != page) {
            try {
                page.close();
                browserContext.close();
                browser.close();
            } finally {
                page = null;
                browserContext = null;
                browser = null;
            }
        }
        if (null != playwright) {
            try {
                playwright.close();
            } finally {
                playwright = null;
            }
        }
    }

    public byte[] takeScreenshot() {
        if (null != page) {
            return page.screenshot();
        } else {
            return null;
        }
    }
}