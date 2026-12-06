package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkAddEnterpriseTeamMembershipsPayloadBuilder {

    private List<String> usernames;

    private GitHubBulkAddEnterpriseTeamMembershipsPayloadBuilder() {}

    public static GitHubBulkAddEnterpriseTeamMembershipsPayloadBuilder builder() {
        return new GitHubBulkAddEnterpriseTeamMembershipsPayloadBuilder();
    }

    public static GitHubBulkAddEnterpriseTeamMembershipsPayloadBuilder builder(final GitHubBulkAddEnterpriseTeamMembershipsPayload from) {
        return new GitHubBulkAddEnterpriseTeamMembershipsPayloadBuilder()
                .usernames(from.usernames());
    }

    public GitHubBulkAddEnterpriseTeamMembershipsPayloadBuilder usernames(final List<String> usernames) {
        this.usernames = usernames;
        return this;
    }

    public GitHubBulkAddEnterpriseTeamMembershipsPayload build() {
        return new GitHubBulkAddEnterpriseTeamMembershipsPayload(usernames);
    }
}
