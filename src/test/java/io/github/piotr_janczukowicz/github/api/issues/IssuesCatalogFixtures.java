package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueState;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueTypeColor;
import io.github.piotr_janczukowicz.github.api.common.GitHubMilestoneState;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class IssuesCatalogFixtures {

    private IssuesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAddAssigneesAssigneeDetails addAssigneesAssigneeDetails() {
        return GitHubAddAssigneesAssigneeDetailsBuilder.builder()
                .login("login")
                .rationale("rationale")
                .suggest(true)
                .confidence(GitHubIssueUpdateConfidence.LOW)
                .build();
    }

    public static GitHubAddAssigneesPayload addAssigneesPayload() {
        return GitHubAddAssigneesPayloadBuilder.builder()
                .assignees(List.of(GitHubAddAssigneesAssignee.of("text")))
                .build();
    }

    public static GitHubAddBlockedByDependencyPayload addBlockedByDependencyPayload() {
        return GitHubAddBlockedByDependencyPayloadBuilder.builder()
                .issueId(3_000_000_000L)
                .build();
    }

    public static GitHubAddIssueFieldValuesPayload addIssueFieldValuesPayload() {
        return GitHubAddIssueFieldValuesPayloadBuilder.builder()
                .issueFieldValues(List.of(createIssueFieldValue()))
                .build();
    }

    public static GitHubAddLabelsLabelDetails addLabelsLabelDetails() {
        return GitHubAddLabelsLabelDetailsBuilder.builder()
                .name("name")
                .rationale("rationale")
                .suggest(true)
                .confidence(GitHubIssueUpdateConfidence.LOW)
                .build();
    }

    public static GitHubAddLabelsPayload addLabelsPayload() {
        return GitHubAddLabelsPayloadBuilder.builder()
                .labels(List.of(GitHubAddLabelsLabel.of("text")))
                .build();
    }

    public static GitHubAddRelatesToPayload addRelatesToPayload() {
        return GitHubAddRelatesToPayloadBuilder.builder()
                .issueId(3_000_000_000L)
                .build();
    }

    public static GitHubAddSubIssuePayload addSubIssuePayload() {
        return GitHubAddSubIssuePayloadBuilder.builder()
                .subIssueId(3_000_000_000L)
                .replaceParent(true)
                .build();
    }

    public static GitHubCreateCommentPayload createCommentPayload() {
        return GitHubCreateCommentPayloadBuilder.builder().body("body").build();
    }

    public static GitHubCreateIssueArtifactPayload createIssueArtifactPayload() {
        return GitHubCreateIssueArtifactPayloadBuilder.builder()
                .type(GitHubCreateIssueArtifactType.GENERIC)
                .name("name")
                .body("body")
                .build();
    }

    public static GitHubCreateIssueFieldValue createIssueFieldValue() {
        return GitHubCreateIssueFieldValueBuilder.builder()
                .fieldId(3_000_000_000L)
                .value(GitHubIssueFieldValue.of("text"))
                .build();
    }

    public static GitHubCreateIssueLabelDetails createIssueLabelDetails() {
        return GitHubCreateIssueLabelDetailsBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description(OptionalNull.of("description"))
                .color(OptionalNull.of("color"))
                .build();
    }

    public static GitHubCreateIssuePayload createIssuePayload() {
        return GitHubCreateIssuePayloadBuilder.builder()
                .title(GitHubCreateIssueTitle.of("text"))
                .body("body")
                .status("In progress")
                .milestone(OptionalNull.of(GitHubIssueMilestoneReference.of("text")))
                .labels(List.of(GitHubCreateIssueLabel.of("text")))
                .assignees(List.of("assignee"))
                .issueFieldValues(List.of(createIssueFieldValue()))
                .type(OptionalNull.of("Epic"))
                .parentIssueId(3_000_000_000L)
                .build();
    }

    public static GitHubCreateLabelPayload createLabelPayload() {
        return GitHubCreateLabelPayloadBuilder.builder()
                .name("name")
                .color("color")
                .description("description")
                .build();
    }

    public static GitHubCreateMilestonePayload createMilestonePayload() {
        return GitHubCreateMilestonePayloadBuilder.builder()
                .title("title")
                .state(GitHubMilestoneState.OPEN)
                .description("description")
                .dueOn(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubGetIssueArtifactResponseWithVersions getIssueArtifactResponseWithVersions() {
        return GitHubGetIssueArtifactResponseWithVersionsBuilder.builder()
                .artifact(issueArtifact())
                .hasNextPage(true)
                .totalCount(1)
                .versions(List.of(getIssueArtifactResponseWithVersionsVersion()))
                .build();
    }

    public static GitHubGetIssueArtifactResponseWithVersionsVersion getIssueArtifactResponseWithVersionsVersion() {
        return GitHubGetIssueArtifactResponseWithVersionsVersionBuilder.builder()
                .version(1)
                .name("Updated implementation plan")
                .body("## Updated plan\n\nBuild the feature in three phases.")
                .bodyHtml("<h2>Updated plan</h2>\n<p>Build the feature in three phases.</p>")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .actor(getIssueArtifactResponseWithVersionsVersionActor())
                .build();
    }

    public static GitHubGetIssueArtifactResponseWithVersionsVersionActor
            getIssueArtifactResponseWithVersionsVersionActor() {
        return GitHubGetIssueArtifactResponseWithVersionsVersionActorBuilder.builder()
                .login("monalisa")
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubIssueArtifact issueArtifact() {
        return GitHubIssueArtifactBuilder.builder()
                .id(3_000_000_000L)
                .htmlUrl("https://github.com/octocat/Hello-World/issues/1347/artifacts/1")
                .number(1)
                .type("plan")
                .name("Implementation plan")
                .body("## Plan\n\nBuild the feature in two phases.")
                .bodyHtml("<h2>Plan</h2>\n<p>Build the feature in two phases.</p>")
                .description("Build the feature in two phases.")
                .creator(issueArtifactCreator())
                .updatedByActor(issueArtifactUpdatedByActor())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubIssueArtifactCreator issueArtifactCreator() {
        return GitHubIssueArtifactCreatorBuilder.builder()
                .login("octocat")
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubIssueArtifactUpdatedByActor issueArtifactUpdatedByActor() {
        return GitHubIssueArtifactUpdatedByActorBuilder.builder()
                .login("monalisa")
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubIssueEvent issueEvent() {
        return GitHubIssueEventBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOklzc3VlRXZlbnQx")
                .url("https://api.github.com/repos/octocat/Hello-World/issues/events/1")
                .actor(CommonCatalogFixtures.simpleUser())
                .event("closed")
                .commitId("6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .commitUrl(
                        "https://api.github.com/repos/octocat/Hello-World/commits/6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .issue(CommonCatalogFixtures.issue())
                .label(issueEventLabel())
                .assignee(CommonCatalogFixtures.simpleUser())
                .assigner(CommonCatalogFixtures.simpleUser())
                .reviewRequester(CommonCatalogFixtures.simpleUser())
                .requestedReviewer(CommonCatalogFixtures.simpleUser())
                .requestedTeam(CommonCatalogFixtures.team())
                .dismissedReview(issueEventDismissedReview())
                .milestone(issueEventMilestone())
                .projectCard(issueEventProjectCard())
                .rename(issueEventRename())
                .issueType(issueTypeWebhook())
                .prevIssueType(issueTypeWebhook())
                .subIssue(issueReference())
                .parentIssue(issueReference())
                .blockedBy(issueReference())
                .blocking(issueReference())
                .intent(issueEventIntent())
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .lockReason("lock_reason")
                .performedViaGithubApp(CommonCatalogFixtures.integration())
                .build();
    }

    public static GitHubIssueEventDismissedReview issueEventDismissedReview() {
        return GitHubIssueEventDismissedReviewBuilder.builder()
                .state("state")
                .reviewId(3_000_000_000L)
                .dismissalMessage("dismissal_message")
                .dismissalCommitId("dismissal_commit_id")
                .build();
    }

    public static GitHubIssueEventForIssue issueEventForIssue() {
        return GitHubIssueEventForIssueBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("url")
                .actor(CommonCatalogFixtures.simpleUser())
                .event("event")
                .commitId("commit_id")
                .commitUrl("commit_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .performedViaGithubApp(CommonCatalogFixtures.integration())
                .label(issueEventLabel())
                .intent(issueEventIntent())
                .build();
    }

    public static GitHubIssueEventIntent issueEventIntent() {
        return GitHubIssueEventIntentBuilder.builder()
                .rationale("rationale")
                .confidence(GitHubIssueSuggestionConfidence.LOW)
                .build();
    }

    public static GitHubIssueEventLabel issueEventLabel() {
        return GitHubIssueEventLabelBuilder.builder()
                .name("name")
                .color("color")
                .build();
    }

    public static GitHubIssueEventMilestone issueEventMilestone() {
        return GitHubIssueEventMilestoneBuilder.builder().title("title").build();
    }

    public static GitHubIssueEventProjectCard issueEventProjectCard() {
        return GitHubIssueEventProjectCardBuilder.builder()
                .url("url")
                .id(3_000_000_000L)
                .projectUrl("project_url")
                .projectId(3_000_000_000L)
                .columnName("column_name")
                .previousColumnName("previous_column_name")
                .build();
    }

    public static GitHubIssueEventRename issueEventRename() {
        return GitHubIssueEventRenameBuilder.builder().from("from").to("to").build();
    }

    public static GitHubIssueReference issueReference() {
        return GitHubIssueReferenceBuilder.builder()
                .number(1)
                .title("title")
                .state("state")
                .stateReason("state_reason")
                .repository(CommonCatalogFixtures.simpleRepository())
                .issueType(issueReferenceIssueType())
                .build();
    }

    public static GitHubIssueReferenceIssueType issueReferenceIssueType() {
        return GitHubIssueReferenceIssueTypeBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("name")
                .color("color")
                .build();
    }

    public static GitHubIssueSuggestion issueSuggestion() {
        return GitHubIssueSuggestionBuilder.builder()
                .id(3_000_000_000L)
                .issueId(3_000_000_000L)
                .action(GitHubIssueSuggestionAction.SET_TYPE)
                .state(GitHubIssueSuggestionState.PENDING)
                .targetId(3_000_000_000L)
                .targetValue(GitHubIssueSuggestionTargetValue.of("text"))
                .rationale("rationale")
                .confidence(GitHubIssueSuggestionConfidence.LOW)
                .actorId(3_000_000_000L)
                .issueEventId(3_000_000_000L)
                .resolvedBy(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubIssueTypeWebhook issueTypeWebhook() {
        return GitHubIssueTypeWebhookBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .color(GitHubIssueTypeColor.GRAY)
                .build();
    }

    public static GitHubIssueUpdate issueUpdate() {
        return GitHubIssueUpdateBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("https://api.github.com/repositories/42/issues/1")
                .repositoryUrl("repository_url")
                .labelsUrl("labels_url")
                .commentsUrl("comments_url")
                .eventsUrl("events_url")
                .htmlUrl("html_url")
                .number(1)
                .state(GitHubIssueState.OPEN)
                .status(CommonCatalogFixtures.issueStatus())
                .stateReason(GitHubIssueStateReason.COMPLETED)
                .title("Widget creation fails in Safari on OS X 10.8")
                .body(
                        "It looks like the new widget form is broken on Safari. When I try and create the widget, Safari crashes. This is reproducible on 10.8, but not 10.9. Maybe a browser bug?")
                .user(CommonCatalogFixtures.simpleUser())
                .labels(List.of(CommonCatalogFixtures.issueLabel()))
                .assignees(List.of(CommonCatalogFixtures.simpleUser()))
                .milestone(CommonCatalogFixtures.milestone())
                .locked(true)
                .activeLockReason("active_lock_reason")
                .comments(1)
                .pullRequest(CommonCatalogFixtures.issuePullRequest())
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .draft(true)
                .closedBy(CommonCatalogFixtures.simpleUser())
                .bodyHtml("body_html")
                .bodyText("body_text")
                .timelineUrl("timeline_url")
                .type(CommonCatalogFixtures.issueType())
                .repository(CommonCatalogFixtures.repository())
                .performedViaGithubApp(CommonCatalogFixtures.integration())
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .reactions(CommonCatalogFixtures.reactionRollup())
                .subIssuesSummary(CommonCatalogFixtures.subIssuesSummary())
                .parentIssueUrl("parent_issue_url")
                .pinnedComment(CommonCatalogFixtures.issueComment())
                .issueDependenciesSummary(CommonCatalogFixtures.issueDependenciesSummary())
                .issueFieldValues(List.of(CommonCatalogFixtures.issueFieldValue()))
                .suggestions(issueUpdateSuggestions())
                .build();
    }

    public static GitHubIssueUpdateAssigneeSuggestion issueUpdateAssigneeSuggestion() {
        return GitHubIssueUpdateAssigneeSuggestionBuilder.builder()
                .login("login")
                .rationale("rationale")
                .suggest(true)
                .confidence(GitHubIssueUpdateConfidence.LOW)
                .ignored(true)
                .ignoredReason(GitHubIssueUpdateIgnoredReason.ALREADY_APPLIED)
                .build();
    }

    public static GitHubIssueUpdateFieldSuggestion issueUpdateFieldSuggestion() {
        return GitHubIssueUpdateFieldSuggestionBuilder.builder()
                .fieldId(3_000_000_000L)
                .value(GitHubIssueUpdateFieldSuggestionValue.of("text"))
                .rationale("rationale")
                .suggest(true)
                .confidence(GitHubIssueUpdateConfidence.LOW)
                .ignored(true)
                .ignoredReason(GitHubIssueUpdateIgnoredReason.ALREADY_APPLIED)
                .build();
    }

    public static GitHubIssueUpdateLabelSuggestion issueUpdateLabelSuggestion() {
        return GitHubIssueUpdateLabelSuggestionBuilder.builder()
                .name("name")
                .rationale("rationale")
                .suggest(true)
                .confidence(GitHubIssueUpdateConfidence.LOW)
                .ignored(true)
                .ignoredReason(GitHubIssueUpdateIgnoredReason.ALREADY_APPLIED)
                .build();
    }

    public static GitHubIssueUpdateStateSuggestion issueUpdateStateSuggestion() {
        return GitHubIssueUpdateStateSuggestionBuilder.builder()
                .value("value")
                .stateReason("state_reason")
                .duplicateIssueId(3_000_000_000L)
                .rationale("rationale")
                .suggest(true)
                .confidence(GitHubIssueUpdateConfidence.LOW)
                .ignored(true)
                .ignoredReason(GitHubIssueUpdateIgnoredReason.ALREADY_APPLIED)
                .build();
    }

    public static GitHubIssueUpdateSuggestions issueUpdateSuggestions() {
        return GitHubIssueUpdateSuggestionsBuilder.builder()
                .type(List.of(issueUpdateTypeSuggestion()))
                .issueFieldValues(List.of(issueUpdateFieldSuggestion()))
                .labels(List.of(issueUpdateLabelSuggestion()))
                .assignees(List.of(issueUpdateAssigneeSuggestion()))
                .state(List.of(issueUpdateStateSuggestion()))
                .build();
    }

    public static GitHubIssueUpdateTypeSuggestion issueUpdateTypeSuggestion() {
        return GitHubIssueUpdateTypeSuggestionBuilder.builder()
                .value("value")
                .rationale("rationale")
                .suggest(true)
                .confidence(GitHubIssueUpdateConfidence.LOW)
                .ignored(true)
                .ignoredReason(GitHubIssueUpdateIgnoredReason.ALREADY_APPLIED)
                .build();
    }

    public static GitHubListCommentsFilter listCommentsFilter() {
        return GitHubListCommentsFilterBuilder.builder()
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListCommentsForRepoFilter listCommentsForRepoFilter() {
        return GitHubListCommentsForRepoFilterBuilder.builder()
                .sort(GitHubListCommentsForRepoSort.CREATED)
                .direction(GitHubDirection.ASC)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListEventsForTimelineFilter listEventsForTimelineFilter() {
        return GitHubListEventsForTimelineFilterBuilder.builder()
                .exclude("exclude")
                .build();
    }

    public static GitHubListIssueArtifactsFilter listIssueArtifactsFilter() {
        return GitHubListIssueArtifactsFilterBuilder.builder()
                .type(GitHubListIssueArtifactsType.GENERIC)
                .build();
    }

    public static GitHubListIssuesFilter listIssuesFilter() {
        return GitHubListIssuesFilterBuilder.builder()
                .filter(GitHubListIssuesFilterKind.ASSIGNED)
                .state(GitHubListIssuesState.OPEN)
                .labels("labels")
                .sort(GitHubListIssuesSort.CREATED)
                .direction(GitHubDirection.ASC)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .collab(true)
                .orgs(true)
                .owned(true)
                .pulls(true)
                .build();
    }

    public static GitHubListIssuesForAuthenticatedUserFilter listIssuesForAuthenticatedUserFilter() {
        return GitHubListIssuesForAuthenticatedUserFilterBuilder.builder()
                .filter(GitHubListIssuesFilterKind.ASSIGNED)
                .state(GitHubListIssuesState.OPEN)
                .labels("labels")
                .sort(GitHubListIssuesSort.CREATED)
                .direction(GitHubDirection.ASC)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListIssuesForOrgFilter listIssuesForOrgFilter() {
        return GitHubListIssuesForOrgFilterBuilder.builder()
                .filter(GitHubListIssuesFilterKind.ASSIGNED)
                .state(GitHubListIssuesState.OPEN)
                .labels("labels")
                .type("type")
                .sort(GitHubListIssuesSort.CREATED)
                .direction(GitHubDirection.ASC)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListIssuesForRepoFilter listIssuesForRepoFilter() {
        return GitHubListIssuesForRepoFilterBuilder.builder()
                .milestone("milestone")
                .state(GitHubListIssuesState.OPEN)
                .assignee("assignee")
                .type("type")
                .creator("creator")
                .mentioned("mentioned")
                .issueFieldValues("issue_field_values")
                .labels("labels")
                .sort(GitHubListIssuesSort.CREATED)
                .direction(GitHubDirection.ASC)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListMilestonesFilter listMilestonesFilter() {
        return GitHubListMilestonesFilterBuilder.builder()
                .state(GitHubListIssuesState.OPEN)
                .sort(GitHubListMilestonesSort.DUE_ON)
                .direction(GitHubDirection.ASC)
                .build();
    }

    public static GitHubListSuggestionsFilter listSuggestionsFilter() {
        return GitHubListSuggestionsFilterBuilder.builder()
                .state(GitHubListIssueSuggestionsState.PENDING)
                .action(GitHubIssueSuggestionAction.SET_TYPE)
                .build();
    }

    public static GitHubLockIssuePayload lockIssuePayload() {
        return GitHubLockIssuePayloadBuilder.builder()
                .lockReason(GitHubIssueLockReason.OFF_TOPIC)
                .build();
    }

    public static GitHubRemoveAssigneesPayload removeAssigneesPayload() {
        return GitHubRemoveAssigneesPayloadBuilder.builder()
                .assignees(List.of("assignee"))
                .build();
    }

    public static GitHubRemoveSubIssuePayload removeSubIssuePayload() {
        return GitHubRemoveSubIssuePayloadBuilder.builder()
                .subIssueId(3_000_000_000L)
                .build();
    }

    public static GitHubReprioritizeSubIssuePayload reprioritizeSubIssuePayload() {
        return GitHubReprioritizeSubIssuePayloadBuilder.builder()
                .subIssueId(3_000_000_000L)
                .afterId(3_000_000_000L)
                .beforeId(3_000_000_000L)
                .build();
    }

    public static GitHubSetIssueFieldValue setIssueFieldValue() {
        return GitHubSetIssueFieldValueBuilder.builder()
                .fieldId(3_000_000_000L)
                .value(GitHubSetIssueFieldValueValue.of("text"))
                .build();
    }

    public static GitHubSetIssueFieldValuesPayload setIssueFieldValuesPayload() {
        return GitHubSetIssueFieldValuesPayloadBuilder.builder()
                .issueFieldValues(List.of(setIssueFieldValue()))
                .build();
    }

    public static GitHubSetLabelsLabelDetails setLabelsLabelDetails() {
        return GitHubSetLabelsLabelDetailsBuilder.builder().name("name").build();
    }

    public static GitHubSetLabelsPayload setLabelsPayload() {
        return GitHubSetLabelsPayloadBuilder.builder()
                .labels(List.of(GitHubSetLabelsLabel.of("text")))
                .build();
    }

    public static GitHubTimelineCommitParent timelineCommitParent() {
        return GitHubTimelineCommitParentBuilder.builder()
                .sha("7638417db6d59f3c431d3e1f261cc637155684cd")
                .url("url")
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubTimelineCommitTree timelineCommitTree() {
        return GitHubTimelineCommitTreeBuilder.builder()
                .sha("7638417db6d59f3c431d3e1f261cc637155684cd")
                .url("url")
                .build();
    }

    public static GitHubTimelineEvent timelineEvent() {
        return GitHubTimelineEventBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("url")
                .actor(CommonCatalogFixtures.simpleUser())
                .event("event")
                .commitId("commit_id")
                .commitUrl("commit_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .performedViaGithubApp(CommonCatalogFixtures.integration())
                .label(issueEventLabel())
                .intent(issueEventIntent())
                .build();
    }

    public static GitHubTimelineEventLinks timelineEventLinks() {
        return GitHubTimelineEventLinksBuilder.builder()
                .html(CommonCatalogFixtures.link())
                .pullRequest(CommonCatalogFixtures.link())
                .build();
    }

    public static GitHubTimelineEventSource timelineEventSource() {
        return GitHubTimelineEventSourceBuilder.builder()
                .type("type")
                .issue(CommonCatalogFixtures.issue())
                .build();
    }

    public static GitHubTimelineGitUser timelineGitUser() {
        return GitHubTimelineGitUserBuilder.builder()
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .email("monalisa.octocat@example.com")
                .name("Monalisa Octocat")
                .build();
    }

    public static GitHubTimelineVerification timelineVerification() {
        return GitHubTimelineVerificationBuilder.builder()
                .verified(true)
                .reason("reason")
                .signature("signature")
                .payload("payload")
                .verifiedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubUpdateCommentPayload updateCommentPayload() {
        return GitHubUpdateCommentPayloadBuilder.builder().body("body").build();
    }

    public static GitHubUpdateIssueArtifactPayload updateIssueArtifactPayload() {
        return GitHubUpdateIssueArtifactPayloadBuilder.builder().name("name").build();
    }

    public static GitHubUpdateIssueAssigneeDetails updateIssueAssigneeDetails() {
        return GitHubUpdateIssueAssigneeDetailsBuilder.builder()
                .login("login")
                .rationale("rationale")
                .suggest(true)
                .confidence(GitHubIssueUpdateConfidence.LOW)
                .build();
    }

    public static GitHubUpdateIssueFieldValue updateIssueFieldValue() {
        return GitHubUpdateIssueFieldValueBuilder.builder()
                .fieldId(3_000_000_000L)
                .value(GitHubIssueFieldValue.of("text"))
                .rationale("rationale")
                .suggest(true)
                .confidence(GitHubIssueUpdateConfidence.LOW)
                .build();
    }

    public static GitHubUpdateIssueLabelDetails updateIssueLabelDetails() {
        return GitHubUpdateIssueLabelDetailsBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description(OptionalNull.of("description"))
                .color(OptionalNull.of("color"))
                .rationale("rationale")
                .suggest(true)
                .confidence(GitHubIssueUpdateConfidence.LOW)
                .build();
    }

    public static GitHubUpdateIssuePayload updateIssuePayload() {
        return GitHubUpdateIssuePayloadBuilder.builder()
                .title(OptionalNull.of(GitHubUpdateIssueTitle.of("text")))
                .body(OptionalNull.of("body"))
                .state(GitHubIssueState.OPEN)
                .status("In progress")
                .stateReason(OptionalNull.of(GitHubIssueStateReason.COMPLETED))
                .duplicateIssueId(3_000_000_000L)
                .milestone(OptionalNull.of(GitHubIssueMilestoneReference.of("text")))
                .labels(List.of(GitHubUpdateIssueLabel.of("text")))
                .assignees(List.of(GitHubUpdateIssueAssignee.of("text")))
                .issueFieldValues(List.of(updateIssueFieldValue()))
                .type(OptionalNull.of(GitHubUpdateIssueType.of("text")))
                .build();
    }

    public static GitHubUpdateIssueTypeDetails updateIssueTypeDetails() {
        return GitHubUpdateIssueTypeDetailsBuilder.builder()
                .value(OptionalNull.of("Epic"))
                .rationale("rationale")
                .suggest(true)
                .confidence(GitHubIssueUpdateConfidence.LOW)
                .build();
    }

    public static GitHubUpdateLabelPayload updateLabelPayload() {
        return GitHubUpdateLabelPayloadBuilder.builder()
                .newName("new_name")
                .color("color")
                .description("description")
                .archived(true)
                .build();
    }

    public static GitHubUpdateMilestonePayload updateMilestonePayload() {
        return GitHubUpdateMilestonePayloadBuilder.builder()
                .title("title")
                .state(GitHubMilestoneState.OPEN)
                .description("description")
                .dueOn(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}
