package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueFieldValue;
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

public final class GitHubIssueFieldValuesApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_ISSUE_FIELD_VALUES_FOR_ISSUE =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/issue-field-values");
    private static final PathTemplate DELETE_ISSUE_FIELD_VALUE =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/issue-field-values/{issue_field_id}");
    private static final JsonType<List<GitHubIssueFieldValue>> ISSUE_FIELD_VALUE_LIST_TYPE =
            JsonTypes.listOf(GitHubIssueFieldValue.class);
    private static final GitHubListSpec<GitHubIssueFieldValue> ISSUE_FIELD_VALUE_SPEC =
            GitHubListSpec.pages(ISSUE_FIELD_VALUE_LIST_TYPE);

    public GitHubIssueFieldValuesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List issue field values for issue ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/issue-field-values}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueFieldValue> listIssueFieldValuesForIssue(
            final String owner, final String repo, final long issueNumber) throws IOException {
        return listIssueFieldValuesForIssue(owner, repo, issueNumber, GitHubPageRequest.byPage());
    }

    /**
     * List issue field values for issue ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/issue-field-values}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueFieldValue> listIssueFieldValuesForIssue(
            final String owner, final String repo, final long issueNumber, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return list(
                LIST_ISSUE_FIELD_VALUES_FOR_ISSUE, Map.of(), request, ISSUE_FIELD_VALUE_SPEC, owner, repo, issueNumber);
    }

    /**
     * Add issue field values ({@code POST /repos/{owner}/{repo}/issues/{issue_number}/issue-field-values}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubIssueFieldValue> addIssueFieldValues(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubAddIssueFieldValuesPayload payload)
            throws IOException {
        requireFlavor("issues/add-issue-field-values", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_ISSUE_FIELD_VALUES_FOR_ISSUE, owner, repo, issueNumber), payload),
                ISSUE_FIELD_VALUE_LIST_TYPE);
    }

    /**
     * Set issue field values ({@code PUT /repos/{owner}/{repo}/issues/{issue_number}/issue-field-values}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @SuppressWarnings("PMD.LinguisticNaming")
    public List<GitHubIssueFieldValue> setIssueFieldValues(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubSetIssueFieldValuesPayload payload)
            throws IOException {
        requireFlavor("issues/set-issue-field-values", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(LIST_ISSUE_FIELD_VALUES_FOR_ISSUE, owner, repo, issueNumber), payload),
                ISSUE_FIELD_VALUE_LIST_TYPE);
    }

    /**
     * Delete issue field value ({@code DELETE
     * /repos/{owner}/{repo}/issues/{issue_number}/issue-field-values/{issue_field_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param issueFieldId the issue field id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteIssueFieldValue(
            final String owner, final String repo, final long issueNumber, final long issueFieldId) throws IOException {
        requireFlavor("issues/delete-issue-field-value", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(DELETE_ISSUE_FIELD_VALUE, owner, repo, issueNumber, issueFieldId));
    }
}
