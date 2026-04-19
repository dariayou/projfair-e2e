package app.pages.supervisor;

import app.pages.BasePage;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class ProposalListPage extends BasePage {
    public ElementsCollection proposalCardsList = $$("[data-test^='supervisor-project-proposal-card']");
    public SelenideElement showRejectionReasonButton = $("[data-test='supervisor-project-proposal-card-rejection-reason-button']");
    public SelenideElement rejectionModal = $("[data-test='supervisor-project-proposal-card-show-rejection-modal'] section.modal.m");
    public SelenideElement rejectionReasonText = $("[data-test='project-proposal-rejection-reason-modal-reason-text']");
    public SelenideElement saveAsDraftButton = $("[data-test='supervisor-project-proposal-card-save-as-draft-button']");
    public SelenideElement editProposalButton = $("[data-test='supervisor-project-proposal-card-edit-button']");
    public ProposalListPage(String pageUrl) {
        super(pageUrl);
    }
}
