package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitHubActivityNotificationsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_NOTIFICATIONS_FOR_AUTHENTICATED_USE = PathTemplate.of("/notifications");
    private static final PathTemplate GET_THREAD = PathTemplate.of("/notifications/threads/{thread_id}");
    private static final PathTemplate GET_THREAD_SUBSCRIPTION_FOR_AUTHENTICATE =
            PathTemplate.of("/notifications/threads/{thread_id}/subscription");
    private static final PathTemplate LIST_REPO_NOTIFICATIONS_FOR_AUTHENTICATE =
            PathTemplate.of("/repos/{owner}/{repo}/notifications");
    private static final JsonType<List<GitHubThread>> THREAD_LIST_TYPE = JsonTypes.listOf(GitHubThread.class);
    private static final GitHubListSpec<GitHubThread> THREAD_CURSOR_SPEC =
            GitHubListSpec.array(GitHubPageRequestKindValidators.CURSOR, THREAD_LIST_TYPE);

    public GitHubActivityNotificationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List notifications for authenticated user ({@code GET /notifications}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubThread> listNotificationsForAuthenticatedUser() throws IOException {
        return listNotificationsForAuthenticatedUser(
                GitHubListNotificationsForAuthenticatedUserFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List notifications for authenticated user ({@code GET /notifications}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubThread> listNotificationsForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        return listNotificationsForAuthenticatedUser(
                GitHubListNotificationsForAuthenticatedUserFilter.empty(), request);
    }

    /**
     * List notifications for authenticated user ({@code GET /notifications}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubThread> listNotificationsForAuthenticatedUser(
            final GitHubListNotificationsForAuthenticatedUserFilter filter) throws IOException {
        return listNotificationsForAuthenticatedUser(filter, GitHubPageRequest.byCursor());
    }

    /**
     * List notifications for authenticated user ({@code GET /notifications}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubThread> listNotificationsForAuthenticatedUser(
            final GitHubListNotificationsForAuthenticatedUserFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(
                LIST_NOTIFICATIONS_FOR_AUTHENTICATED_USE, filter.toQueryParameters(), request, THREAD_CURSOR_SPEC);
    }

    /**
     * Mark notifications as read ({@code PUT /notifications}).
     *
     * @param payload the request body
     * @return the resource, or empty when GitHub answers with no body
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubMarkNotificationsAsReadResponse> markNotificationsAsRead(
            final GitHubMarkNotificationsAsReadPayload payload) throws IOException {
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetchOptional(
                caller.json(put(LIST_NOTIFICATIONS_FOR_AUTHENTICATED_USE), payload),
                GitHubMarkNotificationsAsReadResponse.class);
    }

    /**
     * Mark notifications as read ({@code PUT /notifications}).
     *
     * @return the resource, or empty when GitHub answers with no body
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubMarkNotificationsAsReadResponse> markNotificationsAsRead() throws IOException {
        return caller.fetchOptional(
                put(LIST_NOTIFICATIONS_FOR_AUTHENTICATED_USE), GitHubMarkNotificationsAsReadResponse.class);
    }

    /**
     * Get thread ({@code GET /notifications/threads/{thread_id}}).
     *
     * @param threadId the thread_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubThread> getThread(final long threadId) throws IOException {
        return caller.find(get(GET_THREAD, threadId), GitHubThread.class);
    }

    /**
     * Mark thread as read ({@code PATCH /notifications/threads/{thread_id}}).
     *
     * @param threadId the thread_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void markThreadAsRead(final long threadId) throws IOException {
        caller.send(patch(GET_THREAD, threadId));
    }

    /**
     * Mark thread as done ({@code DELETE /notifications/threads/{thread_id}}).
     *
     * @param threadId the thread_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void markThreadAsDone(final long threadId) throws IOException {
        caller.send(delete(GET_THREAD, threadId));
    }

    /**
     * Get thread subscription for authenticated user ({@code GET /notifications/threads/{thread_id}/subscription}).
     *
     * @param threadId the thread_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubThreadSubscription> getThreadSubscriptionForAuthenticatedUser(final long threadId)
            throws IOException {
        return caller.find(get(GET_THREAD_SUBSCRIPTION_FOR_AUTHENTICATE, threadId), GitHubThreadSubscription.class);
    }

    /**
     * Set thread subscription ({@code PUT /notifications/threads/{thread_id}/subscription}).
     *
     * @param threadId the thread_id
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubThreadSubscription setThreadSubscription(
            final long threadId, final GitHubSetThreadSubscriptionPayload payload) throws IOException {
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_THREAD_SUBSCRIPTION_FOR_AUTHENTICATE, threadId), payload),
                GitHubThreadSubscription.class);
    }

    /**
     * Set thread subscription ({@code PUT /notifications/threads/{thread_id}/subscription}).
     *
     * @param threadId the thread_id
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubThreadSubscription setThreadSubscription(final long threadId) throws IOException {
        return caller.fetch(put(GET_THREAD_SUBSCRIPTION_FOR_AUTHENTICATE, threadId), GitHubThreadSubscription.class);
    }

    /**
     * Delete thread subscription ({@code DELETE /notifications/threads/{thread_id}/subscription}).
     *
     * @param threadId the thread_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteThreadSubscription(final long threadId) throws IOException {
        caller.send(delete(GET_THREAD_SUBSCRIPTION_FOR_AUTHENTICATE, threadId));
    }

    /**
     * List repo notifications for authenticated user ({@code GET /repos/{owner}/{repo}/notifications}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubThread> listRepoNotificationsForAuthenticatedUser(final String owner, final String repo)
            throws IOException {
        return listRepoNotificationsForAuthenticatedUser(
                owner,
                repo,
                GitHubListRepoNotificationsForAuthenticatedUserFilter.empty(),
                GitHubPageRequest.byCursor());
    }

    /**
     * List repo notifications for authenticated user ({@code GET /repos/{owner}/{repo}/notifications}).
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
    public GitHubPage<GitHubThread> listRepoNotificationsForAuthenticatedUser(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listRepoNotificationsForAuthenticatedUser(
                owner, repo, GitHubListRepoNotificationsForAuthenticatedUserFilter.empty(), request);
    }

    /**
     * List repo notifications for authenticated user ({@code GET /repos/{owner}/{repo}/notifications}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubThread> listRepoNotificationsForAuthenticatedUser(
            final String owner, final String repo, final GitHubListRepoNotificationsForAuthenticatedUserFilter filter)
            throws IOException {
        return listRepoNotificationsForAuthenticatedUser(owner, repo, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List repo notifications for authenticated user ({@code GET /repos/{owner}/{repo}/notifications}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubThread> listRepoNotificationsForAuthenticatedUser(
            final String owner,
            final String repo,
            final GitHubListRepoNotificationsForAuthenticatedUserFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(
                LIST_REPO_NOTIFICATIONS_FOR_AUTHENTICATE,
                filter.toQueryParameters(),
                request,
                THREAD_CURSOR_SPEC,
                owner,
                repo);
    }

    /**
     * Mark repo notifications as read ({@code PUT /repos/{owner}/{repo}/notifications}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubMarkRepoNotificationsAsReadResponse> markRepoNotificationsAsRead(
            final String owner, final String repo, final GitHubMarkRepoNotificationsAsReadPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetchOptional(
                caller.json(put(LIST_REPO_NOTIFICATIONS_FOR_AUTHENTICATE, owner, repo), payload),
                GitHubMarkRepoNotificationsAsReadResponse.class);
    }

    /**
     * Mark repo notifications as read ({@code PUT /repos/{owner}/{repo}/notifications}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubMarkRepoNotificationsAsReadResponse> markRepoNotificationsAsRead(
            final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetchOptional(
                put(LIST_REPO_NOTIFICATIONS_FOR_AUTHENTICATE, owner, repo),
                GitHubMarkRepoNotificationsAsReadResponse.class);
    }
}
