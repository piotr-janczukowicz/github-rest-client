package io.github.piotr_janczukowicz.github.api.organizations;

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

public final class GitHubOrganizationsBlockingApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_BLOCKED_USERS = PathTemplate.of("/orgs/{org}/blocks");
    private static final PathTemplate CHECK_BLOCKED_USER = PathTemplate.of("/orgs/{org}/blocks/{username}");
    private static final JsonType<List<GitHubSimpleUser>> SIMPLE_USER_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleUser.class);
    private static final GitHubListSpec<GitHubSimpleUser> SIMPLE_USER_SPEC =
            GitHubListSpec.pages(SIMPLE_USER_LIST_TYPE);

    public GitHubOrganizationsBlockingApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List blocked users ({@code GET /orgs/{org}/blocks}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubSimpleUser> listBlockedUsers(final String org) throws IOException {
        return listBlockedUsers(org, GitHubPageRequest.byPage());
    }

    /**
     * List blocked users ({@code GET /orgs/{org}/blocks}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubSimpleUser> listBlockedUsers(final String org, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("orgs/list-blocked-users", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return list(LIST_BLOCKED_USERS, Map.of(), request, SIMPLE_USER_SPEC, org);
    }

    /**
     * Check blocked user ({@code GET /orgs/{org}/blocks/{username}}).
     *
     * @param org the org
     * @param username the username
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public boolean checkBlockedUser(final String org, final String username) throws IOException {
        requireFlavor("orgs/check-blocked-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.exists(get(CHECK_BLOCKED_USER, org, username));
    }

    /**
     * Block user ({@code PUT /orgs/{org}/blocks/{username}}).
     *
     * @param org the org
     * @param username the username
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void blockUser(final String org, final String username) throws IOException {
        requireFlavor("orgs/block-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(put(CHECK_BLOCKED_USER, org, username));
    }

    /**
     * Unblock user ({@code DELETE /orgs/{org}/blocks/{username}}).
     *
     * @param org the org
     * @param username the username
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void unblockUser(final String org, final String username) throws IOException {
        requireFlavor("orgs/unblock-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(CHECK_BLOCKED_USER, org, username));
    }
}
