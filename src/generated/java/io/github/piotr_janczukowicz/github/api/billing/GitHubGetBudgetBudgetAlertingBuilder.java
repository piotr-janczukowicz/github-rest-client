package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetBudgetBudgetAlertingBuilder {

    private Boolean willAlert;
    private List<String> alertRecipients;

    private GitHubGetBudgetBudgetAlertingBuilder() {}

    public static GitHubGetBudgetBudgetAlertingBuilder builder() {
        return new GitHubGetBudgetBudgetAlertingBuilder();
    }

    public static GitHubGetBudgetBudgetAlertingBuilder builder(final GitHubGetBudgetBudgetAlerting from) {
        return new GitHubGetBudgetBudgetAlertingBuilder()
                .willAlert(from.willAlert())
                .alertRecipients(from.alertRecipients());
    }

    public GitHubGetBudgetBudgetAlertingBuilder willAlert(final Boolean willAlert) {
        this.willAlert = willAlert;
        return this;
    }

    public GitHubGetBudgetBudgetAlertingBuilder alertRecipients(final List<String> alertRecipients) {
        this.alertRecipients = alertRecipients;
        return this;
    }

    public GitHubGetBudgetBudgetAlerting build() {
        return new GitHubGetBudgetBudgetAlerting(willAlert, alertRecipients);
    }
}
