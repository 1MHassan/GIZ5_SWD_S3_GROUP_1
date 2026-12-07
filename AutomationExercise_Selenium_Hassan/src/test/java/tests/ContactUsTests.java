package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactUsPage;
import pages.HomePage;
import utils.DataFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ContactUsTests extends BaseTest {

    @Test(description = "Contact Us form (with attachment) is submitted successfully")
    public void submitContactFormWithAttachment() throws IOException {
        Path attachment = Files.createTempFile("support-note", ".txt");
        Files.writeString(attachment, "Attachment created by the automation suite");
        attachment.toFile().deleteOnExit();

        ContactUsPage contact = new HomePage(driver()).nav().goToContactUs();
        Assert.assertEquals(contact.heading(), "GET IN TOUCH");

        contact.submitForm("QA Tester", DataFactory.randomEmail(),
                "Order question", "Hello, this is an automated test message.",
                attachment.toAbsolutePath().toString());

        Assert.assertTrue(contact.isSuccessVisible(), "Success banner expected");
        Assert.assertEquals(contact.successMessage(), "Success! Your details have been submitted successfully.");

        HomePage home = contact.clickHome();
        Assert.assertTrue(home.isLoaded(), "Home button should return to the landing page");
    }
}
