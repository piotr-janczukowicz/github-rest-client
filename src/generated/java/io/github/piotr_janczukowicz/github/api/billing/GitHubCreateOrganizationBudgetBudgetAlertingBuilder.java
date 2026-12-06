package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateOrganizationBudgetBudgetAlertingBuilder {

    private Boolean willAlert;
    private List<String> alertRecipients;

    private GitHubCreateOrganizationBudgetBudgetAlertingBuilder() {}

    public static GitHubCreateOrganizationBudgetBudgetAlertingBuilder builder() {
        return new GitHubCreateOrganizationBudgetBudgetAlertingBuilder();
    }

    public static GitHubCreateOrganizationBudgetBudgetAlertingBuilder builder(final GitHubCreateOrganizationBudgetBudgetAlerting from) {
        return new GitHubCreateOrganizationBudgetBudgetAlertingBuilder()
                .willAlert(from.willAlert())
                .alertRecipients(from.alertRecipients());
    }

    public GitHubCreateOrganizationBudgetBudgetAlertingBuilder willAlert(final Boolean willAlert) {
        this.willAlert = willAlert;
        return this;
    }

    public GitHubCreateOrganizationBudgetBudgetAlertingBuilder alertRecipients(final List<String> alertRecipients) {
        this.alertRecipients = alertRecipients;
        return this;
    }

    public GitHubCreateOrganizationBudgetBudgetAlerting build() {
        return new GitHubCreateOrganizationBudgetBudgetAlerting(willAlert, alertRecipients);
    }
}
