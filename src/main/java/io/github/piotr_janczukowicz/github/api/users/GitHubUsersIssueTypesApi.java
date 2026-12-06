package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueType;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueTypeRequest;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubUsersIssueTypesApi extends GitHubResourceApi {
    private static final PathTemplate LIST_ISSUE_TYPES_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/issue-types");
    private static final PathTemplate UPDATE_ISSUE_TYPE_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/issue-types/{issue_type_id}");
    private static final JsonType<List<GitHubIssueType>> ISSUE_TYPE_LIST_TYPE = JsonTypes.listOf(GitHubIssueType.class);

    public GitHubUsersIssueTypesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List issue types for authenticated user ({@code GET /user/issue-types}).
     *
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubIssueType> listIssueTypesForAuthenticatedUser() throws IOException {
        requireFlavor("users/list-issue-types-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        return caller.fetch(get(LIST_ISSUE_TYPES_FOR_AUTHENTICATED_USER), ISSUE_TYPE_LIST_TYPE);
    }

    /**
     * Create issue type for authenticated user ({@code POST /user/issue-types}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubIssueType createIssueTypeForAuthenticatedUser(final GitHubIssueTypeRequest payload)
            throws IOException {
        requireFlavor("users/create-issue-type-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_ISSUE_TYPES_FOR_AUTHENTICATED_USER), payload), GitHubIssueType.class);
    }

    /**
     * Update issue type for authenticated user ({@code PUT /user/issue-types/{issue_type_id}}).
     *
     * @param issueTypeId the issue type id
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubIssueType updateIssueTypeForAuthenticatedUser(
            final long issueTypeId, final GitHubIssueTypeRequest payload) throws IOException {
        requireFlavor("users/update-issue-type-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(UPDATE_ISSUE_TYPE_FOR_AUTHENTICATED_USER, issueTypeId), payload),
                GitHubIssueType.class);
    }

    /**
     * Delete issue type for authenticated user ({@code DELETE /user/issue-types/{issue_type_id}}).
     *
     * @param issueTypeId the issue type id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteIssueTypeForAuthenticatedUser(final long issueTypeId) throws IOException {
        requireFlavor("users/delete-issue-type-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        caller.send(delete(UPDATE_ISSUE_TYPE_FOR_AUTHENTICATED_USER, issueTypeId));
    }
}
