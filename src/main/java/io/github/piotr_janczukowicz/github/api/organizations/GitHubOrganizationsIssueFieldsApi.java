package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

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

public final class GitHubOrganizationsIssueFieldsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final PathTemplate LIST_ISSUE_FIELDS = PathTemplate.of("/orgs/{org}/issue-fields");
    private static final PathTemplate UPDATE_ISSUE_FIELD = PathTemplate.of("/orgs/{org}/issue-fields/{issue_field_id}");
    private static final JsonType<List<GitHubIssueField>> ISSUE_FIELD_LIST_TYPE =
            JsonTypes.listOf(GitHubIssueField.class);

    public GitHubOrganizationsIssueFieldsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List issue fields ({@code GET /orgs/{org}/issue-fields}).
     *
     * @param org the org
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubIssueField> listIssueFields(final String org) throws IOException {
        requireFlavor("orgs/list-issue-fields", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(LIST_ISSUE_FIELDS, org), ISSUE_FIELD_LIST_TYPE);
    }

    /**
     * Create issue field ({@code POST /orgs/{org}/issue-fields}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubIssueField createIssueField(final String org, final GitHubCreateIssueFieldPayload payload)
            throws IOException {
        requireFlavor("orgs/create-issue-field", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_ISSUE_FIELDS, org), payload), GitHubIssueField.class);
    }

    /**
     * Update issue field ({@code PATCH /orgs/{org}/issue-fields/{issue_field_id}}).
     *
     * @param org the org
     * @param issueFieldId the issue field id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubIssueField updateIssueField(
            final String org, final long issueFieldId, final GitHubUpdateIssueFieldPayload payload) throws IOException {
        requireFlavor("orgs/update-issue-field", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(UPDATE_ISSUE_FIELD, org, issueFieldId), payload), GitHubIssueField.class);
    }

    /**
     * Delete issue field ({@code DELETE /orgs/{org}/issue-fields/{issue_field_id}}).
     *
     * @param org the org
     * @param issueFieldId the issue field id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteIssueField(final String org, final long issueFieldId) throws IOException {
        requireFlavor("orgs/delete-issue-field", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(UPDATE_ISSUE_FIELD, org, issueFieldId));
    }
}
