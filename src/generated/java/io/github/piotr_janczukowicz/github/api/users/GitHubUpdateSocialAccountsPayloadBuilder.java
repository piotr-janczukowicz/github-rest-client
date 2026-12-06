package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateSocialAccountsPayloadBuilder {

    private List<String> accountUrls;

    private GitHubUpdateSocialAccountsPayloadBuilder() {}

    public static GitHubUpdateSocialAccountsPayloadBuilder builder() {
        return new GitHubUpdateSocialAccountsPayloadBuilder();
    }

    public static GitHubUpdateSocialAccountsPayloadBuilder builder(final GitHubUpdateSocialAccountsPayload from) {
        return new GitHubUpdateSocialAccountsPayloadBuilder()
                .accountUrls(from.accountUrls());
    }

    public GitHubUpdateSocialAccountsPayloadBuilder accountUrls(final List<String> accountUrls) {
        this.accountUrls = accountUrls;
        return this;
    }

    public GitHubUpdateSocialAccountsPayload build() {
        return new GitHubUpdateSocialAccountsPayload(accountUrls);
    }
}
