package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBudgetBudgetAlertingBuilder {

    private boolean willAlert;
    private List<String> alertRecipients;

    private GitHubBudgetBudgetAlertingBuilder() {}

    public static GitHubBudgetBudgetAlertingBuilder builder() {
        return new GitHubBudgetBudgetAlertingBuilder();
    }

    public static GitHubBudgetBudgetAlertingBuilder builder(final GitHubBudgetBudgetAlerting from) {
        return new GitHubBudgetBudgetAlertingBuilder()
                .willAlert(from.willAlert())
                .alertRecipients(from.alertRecipients());
    }

    public GitHubBudgetBudgetAlertingBuilder willAlert(final boolean willAlert) {
        this.willAlert = willAlert;
        return this;
    }

    public GitHubBudgetBudgetAlertingBuilder alertRecipients(final List<String> alertRecipients) {
        this.alertRecipients = alertRecipients;
        return this;
    }

    public GitHubBudgetBudgetAlerting build() {
        return new GitHubBudgetBudgetAlerting(willAlert, alertRecipients);
    }
}
