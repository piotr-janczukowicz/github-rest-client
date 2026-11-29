package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubLabel;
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

public final class GitHubIssuesLabelsApi extends GitHubResourceApi {
    private static final String PARAM_NAME = "name";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_LABELS_ON_ISSUE =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/labels");
    private static final PathTemplate REMOVE_LABEL =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/labels/{name}");
    private static final PathTemplate LIST_LABELS_FOR_REPO = PathTemplate.of("/repos/{owner}/{repo}/labels");
    private static final PathTemplate GET_LABEL = PathTemplate.of("/repos/{owner}/{repo}/labels/{name}");
    private static final PathTemplate LIST_LABELS_FOR_MILESTONE =
            PathTemplate.of("/repos/{owner}/{repo}/milestones/{milestone_number}/labels");
    private static final JsonType<List<GitHubLabel>> LABEL_LIST_TYPE = JsonTypes.listOf(GitHubLabel.class);
    private static final GitHubListSpec<GitHubLabel> LABEL_SPEC = GitHubListSpec.pages(LABEL_LIST_TYPE);

    public GitHubIssuesLabelsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List labels on issue ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLabel> listLabelsOnIssue(final String owner, final String repo, final long issueNumber)
            throws IOException {
        return listLabelsOnIssue(owner, repo, issueNumber, GitHubPageRequest.byPage());
    }

    /**
     * List labels on issue ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLabel> listLabelsOnIssue(
            final String owner, final String repo, final long issueNumber, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_LABELS_ON_ISSUE, Map.of(), request, LABEL_SPEC, owner, repo, issueNumber);
    }

    /**
     * Add labels ({@code POST /repos/{owner}/{repo}/issues/{issue_number}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubLabel> addLabels(
            final String owner, final String repo, final long issueNumber, final GitHubAddLabelsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_LABELS_ON_ISSUE, owner, repo, issueNumber), payload), LABEL_LIST_TYPE);
    }

    /**
     * Add labels ({@code POST /repos/{owner}/{repo}/issues/{issue_number}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubLabel> addLabels(final String owner, final String repo, final long issueNumber)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(post(LIST_LABELS_ON_ISSUE, owner, repo, issueNumber), LABEL_LIST_TYPE);
    }

    /**
     * Set labels ({@code PUT /repos/{owner}/{repo}/issues/{issue_number}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @SuppressWarnings("PMD.LinguisticNaming")
    public List<GitHubLabel> setLabels(
            final String owner, final String repo, final long issueNumber, final GitHubSetLabelsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(LIST_LABELS_ON_ISSUE, owner, repo, issueNumber), payload), LABEL_LIST_TYPE);
    }

    /**
     * Set labels ({@code PUT /repos/{owner}/{repo}/issues/{issue_number}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @SuppressWarnings("PMD.LinguisticNaming")
    public List<GitHubLabel> setLabels(final String owner, final String repo, final long issueNumber)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(put(LIST_LABELS_ON_ISSUE, owner, repo, issueNumber), LABEL_LIST_TYPE);
    }

    /**
     * Remove all labels ({@code DELETE /repos/{owner}/{repo}/issues/{issue_number}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeAllLabels(final String owner, final String repo, final long issueNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(LIST_LABELS_ON_ISSUE, owner, repo, issueNumber));
    }

    /**
     * Remove label ({@code DELETE /repos/{owner}/{repo}/issues/{issue_number}/labels/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param name the name
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubLabel> removeLabel(
            final String owner, final String repo, final long issueNumber, final String name) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(name, PARAM_NAME);
        return caller.fetch(delete(REMOVE_LABEL, owner, repo, issueNumber, name), LABEL_LIST_TYPE);
    }

    /**
     * List labels for repo ({@code GET /repos/{owner}/{repo}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLabel> listLabelsForRepo(final String owner, final String repo) throws IOException {
        return listLabelsForRepo(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List labels for repo ({@code GET /repos/{owner}/{repo}/labels}).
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
    public GitHubPage<GitHubLabel> listLabelsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_LABELS_FOR_REPO, Map.of(), request, LABEL_SPEC, owner, repo);
    }

    /**
     * Create label ({@code POST /repos/{owner}/{repo}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubLabel createLabel(final String owner, final String repo, final GitHubCreateLabelPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_LABELS_FOR_REPO, owner, repo), payload), GitHubLabel.class);
    }

    /**
     * Get label ({@code GET /repos/{owner}/{repo}/labels/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param name the name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubLabel> getLabel(final String owner, final String repo, final String name) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(name, PARAM_NAME);
        return caller.find(get(GET_LABEL, owner, repo, name), GitHubLabel.class);
    }

    /**
     * Update label ({@code PATCH /repos/{owner}/{repo}/labels/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param name the name
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code name} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubLabel updateLabel(
            final String owner, final String repo, final String name, final GitHubUpdateLabelPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(name, PARAM_NAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_LABEL, owner, repo, name), payload), GitHubLabel.class);
    }

    /**
     * Update label ({@code PATCH /repos/{owner}/{repo}/labels/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param name the name
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubLabel updateLabel(final String owner, final String repo, final String name) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(name, PARAM_NAME);
        return caller.fetch(patch(GET_LABEL, owner, repo, name), GitHubLabel.class);
    }

    /**
     * Delete label ({@code DELETE /repos/{owner}/{repo}/labels/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param name the name
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteLabel(final String owner, final String repo, final String name) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(name, PARAM_NAME);
        caller.send(delete(GET_LABEL, owner, repo, name));
    }

    /**
     * List labels for milestone ({@code GET /repos/{owner}/{repo}/milestones/{milestone_number}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param milestoneNumber the milestone_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLabel> listLabelsForMilestone(
            final String owner, final String repo, final long milestoneNumber) throws IOException {
        return listLabelsForMilestone(owner, repo, milestoneNumber, GitHubPageRequest.byPage());
    }

    /**
     * List labels for milestone ({@code GET /repos/{owner}/{repo}/milestones/{milestone_number}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param milestoneNumber the milestone_number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLabel> listLabelsForMilestone(
            final String owner, final String repo, final long milestoneNumber, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_LABELS_FOR_MILESTONE, Map.of(), request, LABEL_SPEC, owner, repo, milestoneNumber);
    }
}
