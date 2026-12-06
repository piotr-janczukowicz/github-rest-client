package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdatePatAccessesPayloadBuilder {

    private GitHubOrganizationPatAccessUpdateAction action;
    private List<Long> patIds;

    private GitHubUpdatePatAccessesPayloadBuilder() {}

    public static GitHubUpdatePatAccessesPayloadBuilder builder() {
        return new GitHubUpdatePatAccessesPayloadBuilder();
    }

    public static GitHubUpdatePatAccessesPayloadBuilder builder(final GitHubUpdatePatAccessesPayload from) {
        return new GitHubUpdatePatAccessesPayloadBuilder()
                .action(from.action())
                .patIds(from.patIds());
    }

    public GitHubUpdatePatAccessesPayloadBuilder action(final GitHubOrganizationPatAccessUpdateAction action) {
        this.action = action;
        return this;
    }

    public GitHubUpdatePatAccessesPayloadBuilder patIds(final List<Long> patIds) {
        this.patIds = patIds;
        return this;
    }

    public GitHubUpdatePatAccessesPayload build() {
        return new GitHubUpdatePatAccessesPayload(action, patIds);
    }
}
