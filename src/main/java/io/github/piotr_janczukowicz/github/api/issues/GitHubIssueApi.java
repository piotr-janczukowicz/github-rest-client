package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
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
import java.util.Optional;

public final class GitHubIssueApi extends GitHubResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST = PathTemplate.of("/issues");
    private static final PathTemplate LIST_FOR_ORG = PathTemplate.of("/orgs/{org}/issues");
    private static final PathTemplate LIST_FOR_REPO = PathTemplate.of("/repos/{owner}/{repo}/issues");
    private static final PathTemplate GET = PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}");
    private static final PathTemplate LOCK = PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/lock");
    private static final PathTemplate LIST_RELATES_TO =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/relates_to");
    private static final PathTemplate REMOVE_RELATES_TO =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/relates_to/{issue_id}");
    private static final PathTemplate LIST_SUGGESTIONS =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/suggestions");
    private static final PathTemplate APPROVE_SUGGESTION =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/suggestions/{suggestion_id}/approve");
    private static final PathTemplate DISMISS_SUGGESTION =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/suggestions/{suggestion_id}/dismiss");
    private static final PathTemplate LIST_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/issues");
    private static final JsonType<List<GitHubIssue>> ISSUE_LIST_TYPE = JsonTypes.listOf(GitHubIssue.class);
    private static final JsonType<List<GitHubIssueSuggestion>> ISSUE_SUGGESTION_LIST_TYPE =
            JsonTypes.listOf(GitHubIssueSuggestion.class);
    private static final GitHubListSpec<GitHubIssue> ISSUE_SPEC = GitHubListSpec.pages(ISSUE_LIST_TYPE);
    private static final GitHubListSpec<GitHubIssueSuggestion> ISSUE_SUGGESTION_SPEC =
            GitHubListSpec.pages(ISSUE_SUGGESTION_LIST_TYPE);

    public GitHubIssueApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /issues}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> list() throws IOException {
        return list(GitHubListIssuesFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List ({@code GET /issues}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> list(final GitHubPageRequest request) throws IOException {
        return list(GitHubListIssuesFilter.empty(), request);
    }

    /**
     * List ({@code GET /issues}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> list(final GitHubListIssuesFilter filter) throws IOException {
        return list(filter, GitHubPageRequest.byPage());
    }

    /**
     * List ({@code GET /issues}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> list(final GitHubListIssuesFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST, filter.toQueryParameters(), request, ISSUE_SPEC);
    }

    /**
     * List for org ({@code GET /orgs/{org}/issues}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listForOrg(final String org) throws IOException {
        return listForOrg(org, GitHubListIssuesForOrgFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for org ({@code GET /orgs/{org}/issues}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listForOrg(final String org, final GitHubPageRequest request) throws IOException {
        return listForOrg(org, GitHubListIssuesForOrgFilter.empty(), request);
    }

    /**
     * List for org ({@code GET /orgs/{org}/issues}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listForOrg(final String org, final GitHubListIssuesForOrgFilter filter)
            throws IOException {
        return listForOrg(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List for org ({@code GET /orgs/{org}/issues}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listForOrg(
            final String org, final GitHubListIssuesForOrgFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, "org");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_FOR_ORG, filter.toQueryParameters(), request, ISSUE_SPEC, org);
    }

    /**
     * List for repo ({@code GET /repos/{owner}/{repo}/issues}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listForRepo(final String owner, final String repo) throws IOException {
        return listForRepo(owner, repo, GitHubListIssuesForRepoFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for repo ({@code GET /repos/{owner}/{repo}/issues}).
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
    public GitHubPage<GitHubIssue> listForRepo(final String owner, final String repo, final GitHubPageRequest request)
            throws IOException {
        return listForRepo(owner, repo, GitHubListIssuesForRepoFilter.empty(), request);
    }

    /**
     * List for repo ({@code GET /repos/{owner}/{repo}/issues}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listForRepo(
            final String owner, final String repo, final GitHubListIssuesForRepoFilter filter) throws IOException {
        return listForRepo(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List for repo ({@code GET /repos/{owner}/{repo}/issues}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listForRepo(
            final String owner,
            final String repo,
            final GitHubListIssuesForRepoFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_FOR_REPO, filter.toQueryParameters(), request, ISSUE_SPEC, owner, repo);
    }

    /**
     * Create ({@code POST /repos/{owner}/{repo}/issues}).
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
    public GitHubIssue create(final String owner, final String repo, final GitHubCreateIssuePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_FOR_REPO, owner, repo), payload), GitHubIssue.class);
    }

    /**
     * Get ({@code GET /repos/{owner}/{repo}/issues/{issue_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubIssue> get(final String owner, final String repo, final long issueNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET, owner, repo, issueNumber), GitHubIssue.class);
    }

    /**
     * Update ({@code PATCH /repos/{owner}/{repo}/issues/{issue_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubIssueUpdate update(
            final String owner, final String repo, final long issueNumber, final GitHubUpdateIssuePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET, owner, repo, issueNumber), payload), GitHubIssueUpdate.class);
    }

    /**
     * Update ({@code PATCH /repos/{owner}/{repo}/issues/{issue_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubIssueUpdate update(final String owner, final String repo, final long issueNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(patch(GET, owner, repo, issueNumber), GitHubIssueUpdate.class);
    }

    /**
     * Lock ({@code PUT /repos/{owner}/{repo}/issues/{issue_number}/lock}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void lock(
            final String owner, final String repo, final long issueNumber, final GitHubLockIssuePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LOCK, owner, repo, issueNumber), payload));
    }

    /**
     * Lock ({@code PUT /repos/{owner}/{repo}/issues/{issue_number}/lock}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void lock(final String owner, final String repo, final long issueNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(put(LOCK, owner, repo, issueNumber));
    }

    /**
     * Unlock ({@code DELETE /repos/{owner}/{repo}/issues/{issue_number}/lock}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void unlock(final String owner, final String repo, final long issueNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(LOCK, owner, repo, issueNumber));
    }

    /**
     * List relates to ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/relates_to}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubIssue> listRelatesTo(final String owner, final String repo, final long issueNumber)
            throws IOException {
        return listRelatesTo(owner, repo, issueNumber, GitHubPageRequest.byPage());
    }

    /**
     * List relates to ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/relates_to}).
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
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubIssue> listRelatesTo(
            final String owner, final String repo, final long issueNumber, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("issues/list-relates-to", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_RELATES_TO, Map.of(), request, ISSUE_SPEC, owner, repo, issueNumber);
    }

    /**
     * Add relates to ({@code POST /repos/{owner}/{repo}/issues/{issue_number}/relates_to}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubIssue addRelatesTo(
            final String owner, final String repo, final long issueNumber, final GitHubAddRelatesToPayload payload)
            throws IOException {
        requireFlavor("issues/add-relates-to", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_RELATES_TO, owner, repo, issueNumber), payload), GitHubIssue.class);
    }

    /**
     * Remove relates to ({@code DELETE /repos/{owner}/{repo}/issues/{issue_number}/relates_to/{issue_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param issueId the issue id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubIssue removeRelatesTo(
            final String owner, final String repo, final long issueNumber, final long issueId) throws IOException {
        requireFlavor("issues/remove-relates-to", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(delete(REMOVE_RELATES_TO, owner, repo, issueNumber, issueId), GitHubIssue.class);
    }

    /**
     * List suggestions ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/suggestions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubIssueSuggestion> listSuggestions(
            final String owner, final String repo, final long issueNumber) throws IOException {
        return listSuggestions(
                owner, repo, issueNumber, GitHubListSuggestionsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List suggestions ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/suggestions}).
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
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubIssueSuggestion> listSuggestions(
            final String owner, final String repo, final long issueNumber, final GitHubPageRequest request)
            throws IOException {
        return listSuggestions(owner, repo, issueNumber, GitHubListSuggestionsFilter.empty(), request);
    }

    /**
     * List suggestions ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/suggestions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubIssueSuggestion> listSuggestions(
            final String owner, final String repo, final long issueNumber, final GitHubListSuggestionsFilter filter)
            throws IOException {
        return listSuggestions(owner, repo, issueNumber, filter, GitHubPageRequest.byPage());
    }

    /**
     * List suggestions ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/suggestions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubIssueSuggestion> listSuggestions(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubListSuggestionsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("issues/list-suggestions", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SUGGESTIONS, filter.toQueryParameters(), request, ISSUE_SUGGESTION_SPEC, owner, repo, issueNumber);
    }

    /**
     * Approve suggestion ({@code POST
     * /repos/{owner}/{repo}/issues/{issue_number}/suggestions/{suggestion_id}/approve}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param suggestionId the suggestion id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubIssueSuggestion approveSuggestion(
            final String owner, final String repo, final long issueNumber, final long suggestionId) throws IOException {
        requireFlavor("issues/approve-suggestion", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                post(APPROVE_SUGGESTION, owner, repo, issueNumber, suggestionId), GitHubIssueSuggestion.class);
    }

    /**
     * Dismiss suggestion ({@code POST
     * /repos/{owner}/{repo}/issues/{issue_number}/suggestions/{suggestion_id}/dismiss}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param suggestionId the suggestion id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubIssueSuggestion dismissSuggestion(
            final String owner, final String repo, final long issueNumber, final long suggestionId) throws IOException {
        requireFlavor("issues/dismiss-suggestion", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                post(DISMISS_SUGGESTION, owner, repo, issueNumber, suggestionId), GitHubIssueSuggestion.class);
    }

    /**
     * List for authenticated user ({@code GET /user/issues}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listForAuthenticatedUser() throws IOException {
        return listForAuthenticatedUser(GitHubListIssuesForAuthenticatedUserFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for authenticated user ({@code GET /user/issues}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listForAuthenticatedUser(final GitHubPageRequest request) throws IOException {
        return listForAuthenticatedUser(GitHubListIssuesForAuthenticatedUserFilter.empty(), request);
    }

    /**
     * List for authenticated user ({@code GET /user/issues}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listForAuthenticatedUser(final GitHubListIssuesForAuthenticatedUserFilter filter)
            throws IOException {
        return listForAuthenticatedUser(filter, GitHubPageRequest.byPage());
    }

    /**
     * List for authenticated user ({@code GET /user/issues}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listForAuthenticatedUser(
            final GitHubListIssuesForAuthenticatedUserFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_FOR_AUTHENTICATED_USER, filter.toQueryParameters(), request, ISSUE_SPEC);
    }
}
