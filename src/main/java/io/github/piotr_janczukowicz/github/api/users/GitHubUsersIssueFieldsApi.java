package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubUsersIssueFieldsApi extends GitHubResourceApi {
    private static final PathTemplate LIST_ISSUE_FIELDS_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/issue-fields");
    private static final PathTemplate UPDATE_ISSUE_FIELD_FOR_AUTHENTICATED_USE =
            PathTemplate.of("/user/issue-fields/{issue_field_id}");
    private static final JsonType<List<GitHubUserIssueField>> USER_ISSUE_FIELD_LIST_TYPE =
            JsonTypes.listOf(GitHubUserIssueField.class);

    public GitHubUsersIssueFieldsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List issue fields for authenticated user ({@code GET /user/issue-fields}).
     *
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubUserIssueField> listIssueFieldsForAuthenticatedUser() throws IOException {
        requireFlavor("users/list-issue-fields-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        return caller.fetch(get(LIST_ISSUE_FIELDS_FOR_AUTHENTICATED_USER), USER_ISSUE_FIELD_LIST_TYPE);
    }

    /**
     * Create issue field for authenticated user ({@code POST /user/issue-fields}).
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
    public GitHubUserIssueField createIssueFieldForAuthenticatedUser(final GitHubCreateUserIssueFieldPayload payload)
            throws IOException {
        requireFlavor("users/create-issue-field-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_ISSUE_FIELDS_FOR_AUTHENTICATED_USER), payload), GitHubUserIssueField.class);
    }

    /**
     * Update issue field for authenticated user ({@code PATCH /user/issue-fields/{issue_field_id}}).
     *
     * @param issueFieldId the issue field id
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubUserIssueField updateIssueFieldForAuthenticatedUser(
            final long issueFieldId, final GitHubUpdateUserIssueFieldPayload payload) throws IOException {
        requireFlavor("users/update-issue-field-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(UPDATE_ISSUE_FIELD_FOR_AUTHENTICATED_USE, issueFieldId), payload),
                GitHubUserIssueField.class);
    }

    /**
     * Delete issue field for authenticated user ({@code DELETE /user/issue-fields/{issue_field_id}}).
     *
     * @param issueFieldId the issue field id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteIssueFieldForAuthenticatedUser(final long issueFieldId) throws IOException {
        requireFlavor("users/delete-issue-field-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        caller.send(delete(UPDATE_ISSUE_FIELD_FOR_AUTHENTICATED_USE, issueFieldId));
    }
}
