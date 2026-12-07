package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationTagMembershipBuilder {

    private String automationId;
    private List<String> tagIds;
    private List<String> unavailableTagIds;
    private String version;

    private GitHubAutomationTagMembershipBuilder() {}

    public static GitHubAutomationTagMembershipBuilder builder() {
        return new GitHubAutomationTagMembershipBuilder();
    }

    public static GitHubAutomationTagMembershipBuilder builder(final GitHubAutomationTagMembership from) {
        return new GitHubAutomationTagMembershipBuilder()
                .automationId(from.automationId())
                .tagIds(from.tagIds())
                .unavailableTagIds(from.unavailableTagIds())
                .version(from.version());
    }

    public GitHubAutomationTagMembershipBuilder automationId(final String automationId) {
        this.automationId = automationId;
        return this;
    }

    public GitHubAutomationTagMembershipBuilder tagIds(final List<String> tagIds) {
        this.tagIds = tagIds;
        return this;
    }

    public GitHubAutomationTagMembershipBuilder unavailableTagIds(final List<String> unavailableTagIds) {
        this.unavailableTagIds = unavailableTagIds;
        return this;
    }

    public GitHubAutomationTagMembershipBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubAutomationTagMembership build() {
        return new GitHubAutomationTagMembership(automationId, tagIds, unavailableTagIds, version);
    }
}
