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

public final class GitHubUsersFollowersApi extends GitHubResourceApi {
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_FOLLOWERS_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/followers");
    private static final PathTemplate LIST_FOLLOWED_BY_AUTHENTICATED_USER = PathTemplate.of("/user/following");
    private static final PathTemplate CHECK_PERSON_IS_FOLLOWED_BY_AUTHENTICATE =
            PathTemplate.of("/user/following/{username}");
    private static final PathTemplate LIST_FOLLOWERS_FOR_USER = PathTemplate.of("/users/{username}/followers");
    private static final PathTemplate LIST_FOLLOWING_FOR_USER = PathTemplate.of("/users/{username}/following");
    private static final PathTemplate CHECK_FOLLOWING_FOR_USER =
            PathTemplate.of("/users/{username}/following/{target_user}");
    private static final JsonType<List<GitHubSimpleUser>> SIMPLE_USER_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleUser.class);
    private static final GitHubListSpec<GitHubSimpleUser> SIMPLE_USER_SPEC =
            GitHubListSpec.pages(SIMPLE_USER_LIST_TYPE);

    public GitHubUsersFollowersApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List followers for authenticated user ({@code GET /user/followers}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listFollowersForAuthenticatedUser() throws IOException {
        return listFollowersForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List followers for authenticated user ({@code GET /user/followers}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listFollowersForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_FOLLOWERS_FOR_AUTHENTICATED_USER, Map.of(), request, SIMPLE_USER_SPEC);
    }

    /**
     * List followed by authenticated user ({@code GET /user/following}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listFollowedByAuthenticatedUser() throws IOException {
        return listFollowedByAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List followed by authenticated user ({@code GET /user/following}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listFollowedByAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_FOLLOWED_BY_AUTHENTICATED_USER, Map.of(), request, SIMPLE_USER_SPEC);
    }

    /**
     * Check person is followed by authenticated ({@code GET /user/following/{username}}).
     *
     * @param username the username
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public boolean checkPersonIsFollowedByAuthenticated(final String username) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        return caller.exists(get(CHECK_PERSON_IS_FOLLOWED_BY_AUTHENTICATE, username));
    }

    /**
     * Follow ({@code PUT /user/following/{username}}).
     *
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void follow(final String username) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(put(CHECK_PERSON_IS_FOLLOWED_BY_AUTHENTICATE, username));
    }

    /**
     * Unfollow ({@code DELETE /user/following/{username}}).
     *
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void unfollow(final String username) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(CHECK_PERSON_IS_FOLLOWED_BY_AUTHENTICATE, username));
    }

    /**
     * List followers for user ({@code GET /users/{username}/followers}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listFollowersForUser(final String username) throws IOException {
        return listFollowersForUser(username, GitHubPageRequest.byPage());
    }

    /**
     * List followers for user ({@code GET /users/{username}/followers}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listFollowersForUser(final String username, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_FOLLOWERS_FOR_USER, Map.of(), request, SIMPLE_USER_SPEC, username);
    }

    /**
     * List following for user ({@code GET /users/{username}/following}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listFollowingForUser(final String username) throws IOException {
        return listFollowingForUser(username, GitHubPageRequest.byPage());
    }

    /**
     * List following for user ({@code GET /users/{username}/following}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listFollowingForUser(final String username, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_FOLLOWING_FOR_USER, Map.of(), request, SIMPLE_USER_SPEC, username);
    }

    /**
     * Check following for user ({@code GET /users/{username}/following/{target_user}}).
     *
     * @param username the username
     * @param targetUser the target_user
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code username} or {@code targetUser} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public boolean checkFollowingForUser(final String username, final String targetUser) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNotBlank(targetUser, "targetUser");
        return caller.exists(get(CHECK_FOLLOWING_FOR_USER, username, targetUser));
    }
}
