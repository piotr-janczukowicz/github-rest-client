package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateBudgetBudgetBudgetAlertingBuilder {

    private Boolean willAlert;
    private List<String> alertRecipients;

    private GitHubCreateBudgetBudgetBudgetAlertingBuilder() {}

    public static GitHubCreateBudgetBudgetBudgetAlertingBuilder builder() {
        return new GitHubCreateBudgetBudgetBudgetAlertingBuilder();
    }

    public static GitHubCreateBudgetBudgetBudgetAlertingBuilder builder(final GitHubCreateBudgetBudgetBudgetAlerting from) {
        return new GitHubCreateBudgetBudgetBudgetAlertingBuilder()
                .willAlert(from.willAlert())
                .alertRecipients(from.alertRecipients());
    }

    public GitHubCreateBudgetBudgetBudgetAlertingBuilder willAlert(final Boolean willAlert) {
        this.willAlert = willAlert;
        return this;
    }

    public GitHubCreateBudgetBudgetBudgetAlertingBuilder alertRecipients(final List<String> alertRecipients) {
        this.alertRecipients = alertRecipients;
        return this;
    }

    public GitHubCreateBudgetBudgetBudgetAlerting build() {
        return new GitHubCreateBudgetBudgetBudgetAlerting(willAlert, alertRecipients);
    }
}
