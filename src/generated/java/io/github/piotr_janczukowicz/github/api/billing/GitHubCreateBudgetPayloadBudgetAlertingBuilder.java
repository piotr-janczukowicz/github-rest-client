package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateBudgetPayloadBudgetAlertingBuilder {

    private boolean willAlert;
    private List<String> alertRecipients;

    private GitHubCreateBudgetPayloadBudgetAlertingBuilder() {}

    public static GitHubCreateBudgetPayloadBudgetAlertingBuilder builder() {
        return new GitHubCreateBudgetPayloadBudgetAlertingBuilder();
    }

    public static GitHubCreateBudgetPayloadBudgetAlertingBuilder builder(final GitHubCreateBudgetPayloadBudgetAlerting from) {
        return new GitHubCreateBudgetPayloadBudgetAlertingBuilder()
                .willAlert(from.willAlert())
                .alertRecipients(from.alertRecipients());
    }

    public GitHubCreateBudgetPayloadBudgetAlertingBuilder willAlert(final boolean willAlert) {
        this.willAlert = willAlert;
        return this;
    }

    public GitHubCreateBudgetPayloadBudgetAlertingBuilder alertRecipients(final List<String> alertRecipients) {
        this.alertRecipients = alertRecipients;
        return this;
    }

    public GitHubCreateBudgetPayloadBudgetAlerting build() {
        return new GitHubCreateBudgetPayloadBudgetAlerting(willAlert, alertRecipients);
    }
}
