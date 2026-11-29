package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubIssuesEventsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_EVENTS_FOR_REPO = PathTemplate.of("/repos/{owner}/{repo}/issues/events");
    private static final PathTemplate GET_EVENT = PathTemplate.of("/repos/{owner}/{repo}/issues/events/{event_id}");
    private static final PathTemplate LIST_EVENTS =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/events");
    private static final JsonType<List<GitHubIssueEvent>> ISSUE_EVENT_LIST_TYPE =
            JsonTypes.listOf(GitHubIssueEvent.class);
    private static final JsonType<List<GitHubIssueEventForIssue>> ISSUE_EVENT_FOR_ISSUE_LIST_TYPE =
            JsonTypes.listOf(GitHubIssueEventForIssue.class);
    private static final GitHubListSpec<GitHubIssueEvent> ISSUE_EVENT_SPEC =
            GitHubListSpec.pages(ISSUE_EVENT_LIST_TYPE);
    private static final GitHubListSpec<GitHubIssueEventForIssue> ISSUE_EVENT_FOR_ISSUE_SPEC =
            GitHubListSpec.pages(ISSUE_EVENT_FOR_ISSUE_LIST_TYPE);

    public GitHubIssuesEventsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List events for repo ({@code GET /repos/{owner}/{repo}/issues/events}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueEvent> listEventsForRepo(final String owner, final String repo) throws IOException {
        return listEventsForRepo(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List events for repo ({@code GET /repos/{owner}/{repo}/issues/events}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueEvent> listEventsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(LIST_EVENTS_FOR_REPO, Map.of(), request, ISSUE_EVENT_SPEC, owner, repo);
    }

    /**
     * Get event ({@code GET /repos/{owner}/{repo}/issues/events/{event_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param eventId the event_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubIssueEvent> getEvent(final String owner, final String repo, final long eventId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_EVENT, owner, repo, eventId), GitHubIssueEvent.class);
    }

    /**
     * List events ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/events}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueEventForIssue> listEvents(
            final String owner, final String repo, final long issueNumber) throws IOException {
        return listEvents(owner, repo, issueNumber, GitHubPageRequest.byPage());
    }

    /**
     * List events ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/events}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueEventForIssue> listEvents(
            final String owner, final String repo, final long issueNumber, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(LIST_EVENTS, Map.of(), request, ISSUE_EVENT_FOR_ISSUE_SPEC, owner, repo, issueNumber);
    }
}
