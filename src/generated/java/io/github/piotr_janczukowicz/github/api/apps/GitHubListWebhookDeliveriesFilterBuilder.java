package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookDeliveryStatus;

@Generated
public final class GitHubListWebhookDeliveriesFilterBuilder {

    private GitHubWebhookDeliveryStatus status;

    private GitHubListWebhookDeliveriesFilterBuilder() {}

    public static GitHubListWebhookDeliveriesFilterBuilder builder() {
        return new GitHubListWebhookDeliveriesFilterBuilder();
    }

    public static GitHubListWebhookDeliveriesFilterBuilder builder(final GitHubListWebhookDeliveriesFilter from) {
        return new GitHubListWebhookDeliveriesFilterBuilder()
                .status(from.status());
    }

    public GitHubListWebhookDeliveriesFilterBuilder status(final GitHubWebhookDeliveryStatus status) {
        this.status = status;
        return this;
    }

    public GitHubListWebhookDeliveriesFilter build() {
        return new GitHubListWebhookDeliveriesFilter(status);
    }
}
