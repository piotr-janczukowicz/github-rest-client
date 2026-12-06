package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCopilotOrganizationSeatBreakdownBuilder {

    private Integer total;
    private Integer addedThisCycle;
    private Integer pendingCancellation;
    private Integer pendingInvitation;
    private Integer activeThisCycle;
    private Integer inactiveThisCycle;

    private GitHubCopilotOrganizationSeatBreakdownBuilder() {}

    public static GitHubCopilotOrganizationSeatBreakdownBuilder builder() {
        return new GitHubCopilotOrganizationSeatBreakdownBuilder();
    }

    public static GitHubCopilotOrganizationSeatBreakdownBuilder builder(final GitHubCopilotOrganizationSeatBreakdown from) {
        return new GitHubCopilotOrganizationSeatBreakdownBuilder()
                .total(from.total())
                .addedThisCycle(from.addedThisCycle())
                .pendingCancellation(from.pendingCancellation())
                .pendingInvitation(from.pendingInvitation())
                .activeThisCycle(from.activeThisCycle())
                .inactiveThisCycle(from.inactiveThisCycle());
    }

    public GitHubCopilotOrganizationSeatBreakdownBuilder total(final Integer total) {
        this.total = total;
        return this;
    }

    public GitHubCopilotOrganizationSeatBreakdownBuilder addedThisCycle(final Integer addedThisCycle) {
        this.addedThisCycle = addedThisCycle;
        return this;
    }

    public GitHubCopilotOrganizationSeatBreakdownBuilder pendingCancellation(final Integer pendingCancellation) {
        this.pendingCancellation = pendingCancellation;
        return this;
    }

    public GitHubCopilotOrganizationSeatBreakdownBuilder pendingInvitation(final Integer pendingInvitation) {
        this.pendingInvitation = pendingInvitation;
        return this;
    }

    public GitHubCopilotOrganizationSeatBreakdownBuilder activeThisCycle(final Integer activeThisCycle) {
        this.activeThisCycle = activeThisCycle;
        return this;
    }

    public GitHubCopilotOrganizationSeatBreakdownBuilder inactiveThisCycle(final Integer inactiveThisCycle) {
        this.inactiveThisCycle = inactiveThisCycle;
        return this;
    }

    public GitHubCopilotOrganizationSeatBreakdown build() {
        return new GitHubCopilotOrganizationSeatBreakdown(total, addedThisCycle, pendingCancellation, pendingInvitation, activeThisCycle, inactiveThisCycle);
    }
}
