package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder {

    private List<String> usernames;

    private GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder() {}

    public static GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder builder() {
        return new GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder();
    }

    public static GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder builder(final GitHubBulkRemoveEnterpriseTeamMembershipsPayload from) {
        return new GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder()
                .usernames(from.usernames());
    }

    public GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder usernames(final List<String> usernames) {
        this.usernames = usernames;
        return this;
    }

    public GitHubBulkRemoveEnterpriseTeamMembershipsPayload build() {
        return new GitHubBulkRemoveEnterpriseTeamMembershipsPayload(usernames);
    }
}
