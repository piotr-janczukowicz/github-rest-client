package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserAccessRestrictionsPayloadBuilder {

    private List<String> users;

    private GitHubUserAccessRestrictionsPayloadBuilder() {}

    public static GitHubUserAccessRestrictionsPayloadBuilder builder() {
        return new GitHubUserAccessRestrictionsPayloadBuilder();
    }

    public static GitHubUserAccessRestrictionsPayloadBuilder builder(final GitHubUserAccessRestrictionsPayload from) {
        return new GitHubUserAccessRestrictionsPayloadBuilder()
                .users(from.users());
    }

    public GitHubUserAccessRestrictionsPayloadBuilder users(final List<String> users) {
        this.users = users;
        return this;
    }

    public GitHubUserAccessRestrictionsPayload build() {
        return new GitHubUserAccessRestrictionsPayload(users);
    }
}
