package com.serenitydojo.playwright;

import java.util.Arrays;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.junit.Options;
import com.microsoft.playwright.junit.OptionsFactory;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

//Código usando UsePlaywright
@UsePlaywright(ASimplePlaywrightTest.MyOptions.class)
public class ASimplePlaywrightTest {

    public static class MyOptions implements OptionsFactory{

        @Override
        public Options getOptions(){
            return new Options()
                .setHeadless(false)
                .setLaunchOptions(
                        new BrowserType.LaunchOptions()
                                .setArgs(Arrays.asList("--no-sandbox","--disable-gpu"))
                );
        }
    }


    //Se comenta ya que con el UsePlaywright le delegamos a Playwright hacer el before and after
/*    Playwright playwright;
    Browser browser;
    Page page;*/

  /*  @BeforeEach
    public void setUp() {
        playwright = Playwright.create();
        browser= playwright.chromium().launch();
        page= browser.newPage();
    }

    @AfterEach
    public void tearDown() {
        browser.close();
        playwright.close();

    }*/

    @Test
    void shouldShowThePageTitle(Page page){

        page.navigate("https://practicesoftwaretesting.com");
        String title = page.title();
        Assertions.assertTrue(title.contains("Practice Software Testing"));

    }

    @Test
    void shouldSearchByKeyword( Page page){

        /*Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch();
        Page page = browser.newPage();*/

        page.navigate("https://practicesoftwaretesting.com");
        page.locator("[placeholder=Search]").fill("Pliers");
        page.locator("button:has-text('Search')").click();

        int matchingSearchResults= page.locator(".card").count();

        Assertions.assertTrue(matchingSearchResults > 0);

      /*  browser.close();
        playwright.close();*/

    }
}
