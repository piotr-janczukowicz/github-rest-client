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

public final class GitHubIssuesTimelineApi extends GitHubResourceApi {
    private static final PathTemplate LIST_EVENTS_FOR_TIMELINE =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/timeline");
    private static final JsonType<List<GitHubTimelineEvent>> TIMELINE_EVENT_LIST_TYPE =
            JsonTypes.listOf(GitHubTimelineEvent.class);
    private static final GitHubListSpec<GitHubTimelineEvent> TIMELINE_EVENT_SPEC =
            GitHubListSpec.pages(TIMELINE_EVENT_LIST_TYPE);

    public GitHubIssuesTimelineApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List events for timeline ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/timeline}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTimelineEvent> listEventsForTimeline(
            final String owner, final String repo, final long issueNumber) throws IOException {
        return listEventsForTimeline(
                owner, repo, issueNumber, GitHubListEventsForTimelineFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List events for timeline ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/timeline}).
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
    public GitHubPage<GitHubTimelineEvent> listEventsForTimeline(
            final String owner, final String repo, final long issueNumber, final GitHubPageRequest request)
            throws IOException {
        return listEventsForTimeline(owner, repo, issueNumber, GitHubListEventsForTimelineFilter.empty(), request);
    }

    /**
     * List events for timeline ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/timeline}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTimelineEvent> listEventsForTimeline(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubListEventsForTimelineFilter filter)
            throws IOException {
        return listEventsForTimeline(owner, repo, issueNumber, filter, GitHubPageRequest.byPage());
    }

    /**
     * List events for timeline ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/timeline}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTimelineEvent> listEventsForTimeline(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubListEventsForTimelineFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(
                LIST_EVENTS_FOR_TIMELINE,
                filter.toQueryParameters(),
                request,
                TIMELINE_EVENT_SPEC,
                owner,
                repo,
                issueNumber);
    }
}
