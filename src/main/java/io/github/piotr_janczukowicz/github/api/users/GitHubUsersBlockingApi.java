package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class GitHubUsersBlockingApi extends GitHubResourceApi {
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_BLOCKED_BY_AUTHENTICATED_USER = PathTemplate.of("/user/blocks");
    private static final PathTemplate CHECK_BLOCKED = PathTemplate.of("/user/blocks/{username}");
    private static final JsonType<List<GitHubSimpleUser>> SIMPLE_USER_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleUser.class);
    private static final GitHubListSpec<GitHubSimpleUser> SIMPLE_USER_SPEC =
            GitHubListSpec.pages(SIMPLE_USER_LIST_TYPE);

    public GitHubUsersBlockingApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List blocked by authenticated user ({@code GET /user/blocks}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubSimpleUser> listBlockedByAuthenticatedUser() throws IOException {
        return listBlockedByAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List blocked by authenticated user ({@code GET /user/blocks}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubSimpleUser> listBlockedByAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireFlavor("users/list-blocked-by-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(request, "request");
        return list(LIST_BLOCKED_BY_AUTHENTICATED_USER, Map.of(), request, SIMPLE_USER_SPEC);
    }

    /**
     * Check blocked ({@code GET /user/blocks/{username}}).
     *
     * @param username the username
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public boolean checkBlocked(final String username) throws IOException {
        requireFlavor("users/check-blocked", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.exists(get(CHECK_BLOCKED, username));
    }

    /**
     * Block ({@code PUT /user/blocks/{username}}).
     *
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void block(final String username) throws IOException {
        requireFlavor("users/block", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(put(CHECK_BLOCKED, username));
    }

    /**
     * Unblock ({@code DELETE /user/blocks/{username}}).
     *
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void unblock(final String username) throws IOException {
        requireFlavor("users/unblock", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(CHECK_BLOCKED, username));
    }
}
