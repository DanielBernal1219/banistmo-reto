package co.com.banistmo.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public final class ProductPage {

    public static final Target PRODUCT_TITLE = Target.the("product title {0}")
            .locatedBy("//h1[contains(normalize-space(),'{0}')]");

    public static final Target CONTACT_SECTION = Target.the("contact section at the end of the page")
            .locatedBy("//h2[normalize-space()='¿Necesitas contactarnos?']");

    public static final Target TAB = Target.the("tab {0}")
            .locatedBy("//li[@role='tab'][normalize-space()='{0}']");

    public static final Target PDF_DOCUMENT_LINK = Target.the("PDF link of document {0}")
            .locatedBy("//a[@aria-label='{0}'][contains(@href,'.pdf')]");

    private ProductPage() {
    }
}
