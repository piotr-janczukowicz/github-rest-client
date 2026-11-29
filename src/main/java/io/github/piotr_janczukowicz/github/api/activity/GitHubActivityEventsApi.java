package io.github.piotr_janczukowicz.github.api.activity;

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

public final class GitHubActivityEventsApi extends GitHubResourceApi {
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_PUBLIC_EVENTS = PathTemplate.of("/events");
    private static final PathTemplate LIST_PUBLIC_EVENTS_FOR_REPO_NETWORK =
            PathTemplate.of("/networks/{owner}/{repo}/events");
    private static final PathTemplate LIST_PUBLIC_ORG_EVENTS = PathTemplate.of("/orgs/{org}/events");
    private static final PathTemplate LIST_REPO_EVENTS = PathTemplate.of("/repos/{owner}/{repo}/events");
    private static final PathTemplate LIST_EVENTS_FOR_AUTHENTICATED_USER = PathTemplate.of("/users/{username}/events");
    private static final PathTemplate LIST_ORG_EVENTS_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/users/{username}/events/orgs/{org}");
    private static final PathTemplate LIST_PUBLIC_EVENTS_FOR_USER = PathTemplate.of("/users/{username}/events/public");
    private static final PathTemplate LIST_RECEIVED_EVENTS_FOR_USER =
            PathTemplate.of("/users/{username}/received_events");
    private static final PathTemplate LIST_RECEIVED_PUBLIC_EVENTS_FOR_USER =
            PathTemplate.of("/users/{username}/received_events/public");
    private static final JsonType<List<GitHubEvent>> EVENT_LIST_TYPE = JsonTypes.listOf(GitHubEvent.class);
    private static final GitHubListSpec<GitHubEvent> EVENT_SPEC = GitHubListSpec.pages(EVENT_LIST_TYPE);

    public GitHubActivityEventsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List public events ({@code GET /events}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listPublicEvents() throws IOException {
        return listPublicEvents(GitHubPageRequest.byPage());
    }

    /**
     * List public events ({@code GET /events}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listPublicEvents(final GitHubPageRequest request) throws IOException {
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_PUBLIC_EVENTS, Map.of(), request, EVENT_SPEC);
    }

    /**
     * List public events for repo network ({@code GET /networks/{owner}/{repo}/events}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listPublicEventsForRepoNetwork(final String owner, final String repo)
            throws IOException {
        return listPublicEventsForRepoNetwork(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List public events for repo network ({@code GET /networks/{owner}/{repo}/events}).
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
    public GitHubPage<GitHubEvent> listPublicEventsForRepoNetwork(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_PUBLIC_EVENTS_FOR_REPO_NETWORK, Map.of(), request, EVENT_SPEC, owner, repo);
    }

    /**
     * List public org events ({@code GET /orgs/{org}/events}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listPublicOrgEvents(final String org) throws IOException {
        return listPublicOrgEvents(org, GitHubPageRequest.byPage());
    }

    /**
     * List public org events ({@code GET /orgs/{org}/events}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listPublicOrgEvents(final String org, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, "org");
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_PUBLIC_ORG_EVENTS, Map.of(), request, EVENT_SPEC, org);
    }

    /**
     * List repo events ({@code GET /repos/{owner}/{repo}/events}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listRepoEvents(final String owner, final String repo) throws IOException {
        return listRepoEvents(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List repo events ({@code GET /repos/{owner}/{repo}/events}).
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
    public GitHubPage<GitHubEvent> listRepoEvents(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_REPO_EVENTS, Map.of(), request, EVENT_SPEC, owner, repo);
    }

    /**
     * List events for authenticated user ({@code GET /users/{username}/events}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listEventsForAuthenticatedUser(final String username) throws IOException {
        return listEventsForAuthenticatedUser(username, GitHubPageRequest.byPage());
    }

    /**
     * List events for authenticated user ({@code GET /users/{username}/events}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listEventsForAuthenticatedUser(
            final String username, final GitHubPageRequest request) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_EVENTS_FOR_AUTHENTICATED_USER, Map.of(), request, EVENT_SPEC, username);
    }

    /**
     * List org events for authenticated user ({@code GET /users/{username}/events/orgs/{org}}).
     *
     * @param username the username
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} or {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listOrgEventsForAuthenticatedUser(final String username, final String org)
            throws IOException {
        return listOrgEventsForAuthenticatedUser(username, org, GitHubPageRequest.byPage());
    }

    /**
     * List org events for authenticated user ({@code GET /users/{username}/events/orgs/{org}}).
     *
     * @param username the username
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} or {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listOrgEventsForAuthenticatedUser(
            final String username, final String org, final GitHubPageRequest request) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNotBlank(org, "org");
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_ORG_EVENTS_FOR_AUTHENTICATED_USER, Map.of(), request, EVENT_SPEC, username, org);
    }

    /**
     * List public events for user ({@code GET /users/{username}/events/public}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listPublicEventsForUser(final String username) throws IOException {
        return listPublicEventsForUser(username, GitHubPageRequest.byPage());
    }

    /**
     * List public events for user ({@code GET /users/{username}/events/public}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listPublicEventsForUser(final String username, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_PUBLIC_EVENTS_FOR_USER, Map.of(), request, EVENT_SPEC, username);
    }

    /**
     * List received events for user ({@code GET /users/{username}/received_events}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listReceivedEventsForUser(final String username) throws IOException {
        return listReceivedEventsForUser(username, GitHubPageRequest.byPage());
    }

    /**
     * List received events for user ({@code GET /users/{username}/received_events}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listReceivedEventsForUser(final String username, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_RECEIVED_EVENTS_FOR_USER, Map.of(), request, EVENT_SPEC, username);
    }

    /**
     * List received public events for user ({@code GET /users/{username}/received_events/public}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listReceivedPublicEventsForUser(final String username) throws IOException {
        return listReceivedPublicEventsForUser(username, GitHubPageRequest.byPage());
    }

    /**
     * List received public events for user ({@code GET /users/{username}/received_events/public}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEvent> listReceivedPublicEventsForUser(
            final String username, final GitHubPageRequest request) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_RECEIVED_PUBLIC_EVENTS_FOR_USER, Map.of(), request, EVENT_SPEC, username);
    }
}
