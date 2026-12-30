package tests;

import base.BaseTest;
import pages.TextBoxPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TextBoxTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void verifyFullNameSubmission() {

        TextBoxPage page = new TextBoxPage(driver);

        page.enterFullName("John Smith");
        page.enterEmail("john@gmail.com");
        page.enterCurrentAddress("Bangalore");
        page.enterPermanentAddress("India");

        page.clickSubmit();

        String actualName = page.getDisplayedName();

        Assert.assertEquals(
                actualName,
                "Name:John Smith",
                "Name validation failed"
        );
    }

    @Test(groups = {"regression"})
    public void verifyEmailSubmission() {

        TextBoxPage page = new TextBoxPage(driver);

        page.enterFullName("John Smith");
        page.enterEmail("john@gmail.com");
        page.enterCurrentAddress("Bangalore");
        page.enterPermanentAddress("India");

        page.clickSubmit();

        String actualEmail = page.getDisplayedEmail();

        Assert.assertEquals(
                actualEmail,
                "Email:john@gmail.com",
                "Email validation failed"
        );
    }
}
