package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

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

public final class GitHubOrganizationsIssueTypesApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final PathTemplate LIST_ISSUE_TYPES = PathTemplate.of("/orgs/{org}/issue-types");
    private static final PathTemplate UPDATE_ISSUE_TYPE = PathTemplate.of("/orgs/{org}/issue-types/{issue_type_id}");
    private static final JsonType<List<GitHubIssueType>> ISSUE_TYPE_LIST_TYPE = JsonTypes.listOf(GitHubIssueType.class);

    public GitHubOrganizationsIssueTypesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List issue types ({@code GET /orgs/{org}/issue-types}).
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
    public List<GitHubIssueType> listIssueTypes(final String org) throws IOException {
        requireFlavor("orgs/list-issue-types", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(LIST_ISSUE_TYPES, org), ISSUE_TYPE_LIST_TYPE);
    }

    /**
     * Create issue type ({@code POST /orgs/{org}/issue-types}).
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
    public GitHubIssueType createIssueType(final String org, final GitHubIssueTypeRequest payload) throws IOException {
        requireFlavor("orgs/create-issue-type", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_ISSUE_TYPES, org), payload), GitHubIssueType.class);
    }

    /**
     * Update issue type ({@code PUT /orgs/{org}/issue-types/{issue_type_id}}).
     *
     * @param org the org
     * @param issueTypeId the issue type id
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
    public GitHubIssueType updateIssueType(
            final String org, final long issueTypeId, final GitHubIssueTypeRequest payload) throws IOException {
        requireFlavor("orgs/update-issue-type", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(put(UPDATE_ISSUE_TYPE, org, issueTypeId), payload), GitHubIssueType.class);
    }

    /**
     * Delete issue type ({@code DELETE /orgs/{org}/issue-types/{issue_type_id}}).
     *
     * @param org the org
     * @param issueTypeId the issue type id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteIssueType(final String org, final long issueTypeId) throws IOException {
        requireFlavor("orgs/delete-issue-type", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(UPDATE_ISSUE_TYPE, org, issueTypeId));
    }
}
