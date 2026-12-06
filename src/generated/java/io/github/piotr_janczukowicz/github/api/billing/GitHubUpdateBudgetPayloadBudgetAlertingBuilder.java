package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateBudgetPayloadBudgetAlertingBuilder {

    private Boolean willAlert;
    private List<String> alertRecipients;

    private GitHubUpdateBudgetPayloadBudgetAlertingBuilder() {}

    public static GitHubUpdateBudgetPayloadBudgetAlertingBuilder builder() {
        return new GitHubUpdateBudgetPayloadBudgetAlertingBuilder();
    }

    public static GitHubUpdateBudgetPayloadBudgetAlertingBuilder builder(final GitHubUpdateBudgetPayloadBudgetAlerting from) {
        return new GitHubUpdateBudgetPayloadBudgetAlertingBuilder()
                .willAlert(from.willAlert())
                .alertRecipients(from.alertRecipients());
    }

    public GitHubUpdateBudgetPayloadBudgetAlertingBuilder willAlert(final Boolean willAlert) {
        this.willAlert = willAlert;
        return this;
    }

    public GitHubUpdateBudgetPayloadBudgetAlertingBuilder alertRecipients(final List<String> alertRecipients) {
        this.alertRecipients = alertRecipients;
        return this;
    }

    public GitHubUpdateBudgetPayloadBudgetAlerting build() {
        return new GitHubUpdateBudgetPayloadBudgetAlerting(willAlert, alertRecipients);
    }
}
