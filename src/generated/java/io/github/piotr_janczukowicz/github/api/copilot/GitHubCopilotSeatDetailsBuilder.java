package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCopilotAssigningTeam;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitHubCopilotSeatDetailsBuilder {

    private GitHubSimpleUser assignee;
    private GitHubOrganizationSimple organization;
    private GitHubCopilotAssigningTeam assigningTeam;
    private LocalDate pendingCancellationDate;
    private Instant lastActivityAt;
    private String lastActivityEditor;
    private Instant lastAuthenticatedAt;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubCopilotSeatPlanType planType;

    private GitHubCopilotSeatDetailsBuilder() {}

    public static GitHubCopilotSeatDetailsBuilder builder() {
        return new GitHubCopilotSeatDetailsBuilder();
    }

    public static GitHubCopilotSeatDetailsBuilder builder(final GitHubCopilotSeatDetails from) {
        return new GitHubCopilotSeatDetailsBuilder()
                .assignee(from.assignee())
                .organization(from.organization())
                .assigningTeam(from.assigningTeam())
                .pendingCancellationDate(from.pendingCancellationDate())
                .lastActivityAt(from.lastActivityAt())
                .lastActivityEditor(from.lastActivityEditor())
                .lastAuthenticatedAt(from.lastAuthenticatedAt())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .planType(from.planType());
    }

    public GitHubCopilotSeatDetailsBuilder assignee(final GitHubSimpleUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubCopilotSeatDetailsBuilder organization(final GitHubOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubCopilotSeatDetailsBuilder assigningTeam(final GitHubCopilotAssigningTeam assigningTeam) {
        this.assigningTeam = assigningTeam;
        return this;
    }

    public GitHubCopilotSeatDetailsBuilder pendingCancellationDate(final LocalDate pendingCancellationDate) {
        this.pendingCancellationDate = pendingCancellationDate;
        return this;
    }

    public GitHubCopilotSeatDetailsBuilder lastActivityAt(final Instant lastActivityAt) {
        this.lastActivityAt = lastActivityAt;
        return this;
    }

    public GitHubCopilotSeatDetailsBuilder lastActivityEditor(final String lastActivityEditor) {
        this.lastActivityEditor = lastActivityEditor;
        return this;
    }

    public GitHubCopilotSeatDetailsBuilder lastAuthenticatedAt(final Instant lastAuthenticatedAt) {
        this.lastAuthenticatedAt = lastAuthenticatedAt;
        return this;
    }

    public GitHubCopilotSeatDetailsBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCopilotSeatDetailsBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCopilotSeatDetailsBuilder planType(final GitHubCopilotSeatPlanType planType) {
        this.planType = planType;
        return this;
    }

    public GitHubCopilotSeatDetails build() {
        return new GitHubCopilotSeatDetails(assignee, organization, assigningTeam, pendingCancellationDate, lastActivityAt, lastActivityEditor, lastAuthenticatedAt, createdAt, updatedAt, planType);
    }
}
