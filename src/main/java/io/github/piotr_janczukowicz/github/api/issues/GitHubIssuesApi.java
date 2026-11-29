package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubIssuesApi {

    private final LazyValue<GitHubIssuesArtifactsApi> artifacts;
    private final LazyValue<GitHubIssuesAssigneesApi> assignees;
    private final LazyValue<GitHubIssuesCommentsApi> comments;
    private final LazyValue<GitHubIssuesEventsApi> events;
    private final LazyValue<GitHubIssueApi> issue;
    private final LazyValue<GitHubIssuesIssueDependenciesApi> issueDependencies;
    private final LazyValue<GitHubIssuesIssueFieldValuesApi> issueFieldValues;
    private final LazyValue<GitHubIssuesLabelsApi> labels;
    private final LazyValue<GitHubIssuesMilestonesApi> milestones;
    private final LazyValue<GitHubIssuesSubIssuesApi> subIssues;
    private final LazyValue<GitHubIssuesTimelineApi> timeline;

    public GitHubIssuesApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.artifacts = new LazyValue<>(() -> new GitHubIssuesArtifactsApi(caller));
        this.assignees = new LazyValue<>(() -> new GitHubIssuesAssigneesApi(caller));
        this.comments = new LazyValue<>(() -> new GitHubIssuesCommentsApi(caller));
        this.events = new LazyValue<>(() -> new GitHubIssuesEventsApi(caller));
        this.issue = new LazyValue<>(() -> new GitHubIssueApi(caller));
        this.issueDependencies = new LazyValue<>(() -> new GitHubIssuesIssueDependenciesApi(caller));
        this.issueFieldValues = new LazyValue<>(() -> new GitHubIssuesIssueFieldValuesApi(caller));
        this.labels = new LazyValue<>(() -> new GitHubIssuesLabelsApi(caller));
        this.milestones = new LazyValue<>(() -> new GitHubIssuesMilestonesApi(caller));
        this.subIssues = new LazyValue<>(() -> new GitHubIssuesSubIssuesApi(caller));
        this.timeline = new LazyValue<>(() -> new GitHubIssuesTimelineApi(caller));
    }

    public GitHubIssuesArtifactsApi artifacts() {
        return artifacts.get();
    }

    public GitHubIssuesAssigneesApi assignees() {
        return assignees.get();
    }

    public GitHubIssuesCommentsApi comments() {
        return comments.get();
    }

    public GitHubIssuesEventsApi events() {
        return events.get();
    }

    public GitHubIssueApi issue() {
        return issue.get();
    }

    public GitHubIssuesIssueDependenciesApi issueDependencies() {
        return issueDependencies.get();
    }

    public GitHubIssuesIssueFieldValuesApi issueFieldValues() {
        return issueFieldValues.get();
    }

    public GitHubIssuesLabelsApi labels() {
        return labels.get();
    }

    public GitHubIssuesMilestonesApi milestones() {
        return milestones.get();
    }

    public GitHubIssuesSubIssuesApi subIssues() {
        return subIssues.get();
    }

    public GitHubIssuesTimelineApi timeline() {
        return timeline.get();
    }
}
