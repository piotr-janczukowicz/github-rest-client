package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateBudgetBudgetBudgetAlertingBuilder {

    private Boolean willAlert;
    private List<String> alertRecipients;

    private GitHubUpdateBudgetBudgetBudgetAlertingBuilder() {}

    public static GitHubUpdateBudgetBudgetBudgetAlertingBuilder builder() {
        return new GitHubUpdateBudgetBudgetBudgetAlertingBuilder();
    }

    public static GitHubUpdateBudgetBudgetBudgetAlertingBuilder builder(final GitHubUpdateBudgetBudgetBudgetAlerting from) {
        return new GitHubUpdateBudgetBudgetBudgetAlertingBuilder()
                .willAlert(from.willAlert())
                .alertRecipients(from.alertRecipients());
    }

    public GitHubUpdateBudgetBudgetBudgetAlertingBuilder willAlert(final Boolean willAlert) {
        this.willAlert = willAlert;
        return this;
    }

    public GitHubUpdateBudgetBudgetBudgetAlertingBuilder alertRecipients(final List<String> alertRecipients) {
        this.alertRecipients = alertRecipients;
        return this;
    }

    public GitHubUpdateBudgetBudgetBudgetAlerting build() {
        return new GitHubUpdateBudgetBudgetBudgetAlerting(willAlert, alertRecipients);
    }
}
