package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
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

public final class GitHubUserApi extends GitHubResourceApi {
    private static final PathTemplate GET_AUTHENTICATED = PathTemplate.of("/user");
    private static final PathTemplate GET_BY_ID = PathTemplate.of("/user/{account_id}");
    private static final PathTemplate LIST = PathTemplate.of("/users");
    private static final PathTemplate GET_BY_USERNAME = PathTemplate.of("/users/{username}");
    private static final PathTemplate GET_CONTEXT_FOR_USER = PathTemplate.of("/users/{username}/hovercard");
    private static final JsonType<List<GitHubSimpleUser>> SIMPLE_USER_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleUser.class);
    private static final GitHubListSpec<GitHubSimpleUser> SIMPLE_USER_SINCE_SPEC =
            GitHubListSpec.since(SIMPLE_USER_LIST_TYPE);

    public GitHubUserApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get authenticated ({@code GET /user}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubUserView getAuthenticated() throws IOException {
        return caller.fetch(get(GET_AUTHENTICATED), GitHubUserView.class);
    }

    /**
     * Update authenticated ({@code PATCH /user}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubAuthenticatedUser updateAuthenticated(final GitHubUpdateAuthenticatedUserPayload payload)
            throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(GET_AUTHENTICATED), payload), GitHubAuthenticatedUser.class);
    }

    /**
     * Update authenticated ({@code PATCH /user}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubAuthenticatedUser updateAuthenticated() throws IOException {
        return caller.fetch(patch(GET_AUTHENTICATED), GitHubAuthenticatedUser.class);
    }

    /**
     * Get by id ({@code GET /user/{account_id}}).
     *
     * @param accountId the account_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubUserView> getById(final long accountId) throws IOException {
        return caller.find(get(GET_BY_ID, accountId), GitHubUserView.class);
    }

    /**
     * List ({@code GET /users}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> list() throws IOException {
        return list(GitHubPageRequest.bySince());
    }

    /**
     * List ({@code GET /users}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> list(final GitHubPageRequest request) throws IOException {
        requireNonNull(request, "request");
        return pageList(LIST, Map.of(), request, SIMPLE_USER_SINCE_SPEC);
    }

    /**
     * Get by username ({@code GET /users/{username}}).
     *
     * @param username the username
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubUserView> getByUsername(final String username) throws IOException {
        requireNotBlank(username, "username");
        return caller.find(get(GET_BY_USERNAME, username), GitHubUserView.class);
    }

    /**
     * Get context for user ({@code GET /users/{username}/hovercard}).
     *
     * @param username the username
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubUserContext> getContextForUser(final String username) throws IOException {
        return getContextForUser(username, GitHubGetUserContextFilter.empty());
    }

    /**
     * Get context for user ({@code GET /users/{username}/hovercard}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubUserContext> getContextForUser(final String username, final GitHubGetUserContextFilter filter)
            throws IOException {
        requireNotBlank(username, "username");
        requireNonNull(filter, "filter");
        return caller.find(
                get(GET_CONTEXT_FOR_USER, username).withQuery(filter.toQueryParameters()), GitHubUserContext.class);
    }
}
