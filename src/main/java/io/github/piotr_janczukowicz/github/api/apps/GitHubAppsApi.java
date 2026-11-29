package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubAppsApi {

    private final LazyValue<GitHubAppApi> app;
    private final LazyValue<GitHubAppsInstallationsApi> installations;
    private final LazyValue<GitHubAppsMarketplaceApi> marketplace;
    private final LazyValue<GitHubAppsOauthApplicationsApi> oauthApplications;
    private final LazyValue<GitHubAppsWebhooksApi> webhooks;

    public GitHubAppsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.app = new LazyValue<>(() -> new GitHubAppApi(caller));
        this.installations = new LazyValue<>(() -> new GitHubAppsInstallationsApi(caller));
        this.marketplace = new LazyValue<>(() -> new GitHubAppsMarketplaceApi(caller));
        this.oauthApplications = new LazyValue<>(() -> new GitHubAppsOauthApplicationsApi(caller));
        this.webhooks = new LazyValue<>(() -> new GitHubAppsWebhooksApi(caller));
    }

    public GitHubAppApi app() {
        return app.get();
    }

    public GitHubAppsInstallationsApi installations() {
        return installations.get();
    }

    public GitHubAppsMarketplaceApi marketplace() {
        return marketplace.get();
    }

    public GitHubAppsOauthApplicationsApi oauthApplications() {
        return oauthApplications.get();
    }

    public GitHubAppsWebhooksApi webhooks() {
        return webhooks.get();
    }
}
