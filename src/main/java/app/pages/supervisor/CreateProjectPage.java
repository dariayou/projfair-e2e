package app.pages.supervisor;

import app.pages.BasePage;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class CreateProjectPage extends BasePage {
    public SelenideElement goalInput = $("[data-test='project-proposal-form-project-goal-field']");
    public SelenideElement nameInput = $("[data-test='project-proposal-form-project-name-field']");
    public SelenideElement expectedResultInput = $("[data-test='project-proposal-form-project-expected-result']");
    public SelenideElement skillsFormedInput = $("[data-test='project-proposal-form-skills-formed']");
    public SelenideElement descriptionInput = $("[data-test='project-proposal-form-project-description']");
    public SelenideElement submitButton = $("[data-test='create-project-page-submit-project-proposal-button']");
    public SelenideElement confirmModal = $(".modal");
    public CreateProjectPage(String pageUrl) {
        super(pageUrl);
    }
}