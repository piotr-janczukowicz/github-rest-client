package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubTeamAccessRestrictionsPayloadBuilder {

    private List<String> teams;

    private GitHubTeamAccessRestrictionsPayloadBuilder() {}

    public static GitHubTeamAccessRestrictionsPayloadBuilder builder() {
        return new GitHubTeamAccessRestrictionsPayloadBuilder();
    }

    public static GitHubTeamAccessRestrictionsPayloadBuilder builder(final GitHubTeamAccessRestrictionsPayload from) {
        return new GitHubTeamAccessRestrictionsPayloadBuilder()
                .teams(from.teams());
    }

    public GitHubTeamAccessRestrictionsPayloadBuilder teams(final List<String> teams) {
        this.teams = teams;
        return this;
    }

    public GitHubTeamAccessRestrictionsPayload build() {
        return new GitHubTeamAccessRestrictionsPayload(teams);
    }
}
