package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubFullRepository;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class GitHubSecurityAdvisoriesRepositoryAdvisoriesApi extends GitHubResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_GHSAID = "ghsaId";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_ORG_REPOSITORY_ADVISORIES =
            PathTemplate.of("/orgs/{org}/security-advisories");
    private static final PathTemplate LIST_REPOSITORY_ADVISORIES =
            PathTemplate.of("/repos/{owner}/{repo}/security-advisories");
    private static final PathTemplate CREATE_PRIVATE_VULNERABILITY_REPORT =
            PathTemplate.of("/repos/{owner}/{repo}/security-advisories/reports");
    private static final PathTemplate GET_REPOSITORY_ADVISORY =
            PathTemplate.of("/repos/{owner}/{repo}/security-advisories/{ghsa_id}");
    private static final PathTemplate LIST_REPOSITORY_ADVISORY_COMMENTS =
            PathTemplate.of("/repos/{owner}/{repo}/security-advisories/{ghsa_id}/comments");
    private static final PathTemplate GET_REPOSITORY_ADVISORY_COMMENT =
            PathTemplate.of("/repos/{owner}/{repo}/security-advisories/{ghsa_id}/comments/{comment_id}");
    private static final PathTemplate CREATE_REPOSITORY_ADVISORY_CVE_REQUEST =
            PathTemplate.of("/repos/{owner}/{repo}/security-advisories/{ghsa_id}/cve");
    private static final PathTemplate CREATE_FORK =
            PathTemplate.of("/repos/{owner}/{repo}/security-advisories/{ghsa_id}/forks");
    private static final JsonType<List<GitHubRepositoryAdvisory>> REPOSITORY_ADVISORY_LIST_TYPE =
            JsonTypes.listOf(GitHubRepositoryAdvisory.class);
    private static final JsonType<List<GitHubRepositoryAdvisoryComment>> REPOSITORY_ADVISORY_COMMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubRepositoryAdvisoryComment.class);
    private static final GitHubListSpec<GitHubRepositoryAdvisory> REPOSITORY_ADVISORY_CURSOR_SPEC =
            GitHubListSpec.array(Set.of(GitHubPageRequestKind.CURSOR), REPOSITORY_ADVISORY_LIST_TYPE);
    private static final GitHubListSpec<GitHubRepositoryAdvisoryComment> REPOSITORY_ADVISORY_COMMENT_SPEC =
            GitHubListSpec.pages(REPOSITORY_ADVISORY_COMMENT_LIST_TYPE);

    public GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List org repository advisories ({@code GET /orgs/{org}/security-advisories}).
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
    public GitHubPage<GitHubRepositoryAdvisory> listOrgRepositoryAdvisories(final String org) throws IOException {
        return listOrgRepositoryAdvisories(
                org, GitHubListRepositoryAdvisoriesFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List org repository advisories ({@code GET /orgs/{org}/security-advisories}).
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
    public GitHubPage<GitHubRepositoryAdvisory> listOrgRepositoryAdvisories(
            final String org, final GitHubPageRequest request) throws IOException {
        return listOrgRepositoryAdvisories(org, GitHubListRepositoryAdvisoriesFilter.empty(), request);
    }

    /**
     * List org repository advisories ({@code GET /orgs/{org}/security-advisories}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubRepositoryAdvisory> listOrgRepositoryAdvisories(
            final String org, final GitHubListRepositoryAdvisoriesFilter filter) throws IOException {
        return listOrgRepositoryAdvisories(org, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List org repository advisories ({@code GET /orgs/{org}/security-advisories}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubRepositoryAdvisory> listOrgRepositoryAdvisories(
            final String org, final GitHubListRepositoryAdvisoriesFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("security-advisories/list-org-repository-advisories", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, "org");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ORG_REPOSITORY_ADVISORIES,
                filter.toQueryParameters(),
                request,
                REPOSITORY_ADVISORY_CURSOR_SPEC,
                org);
    }

    /**
     * List repository advisories ({@code GET /repos/{owner}/{repo}/security-advisories}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubRepositoryAdvisory> listRepositoryAdvisories(final String owner, final String repo)
            throws IOException {
        return listRepositoryAdvisories(
                owner, repo, GitHubListRepositoryAdvisoriesFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List repository advisories ({@code GET /repos/{owner}/{repo}/security-advisories}).
     *
     * @param owner the owner
     * @param repo the repo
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
    public GitHubPage<GitHubRepositoryAdvisory> listRepositoryAdvisories(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listRepositoryAdvisories(owner, repo, GitHubListRepositoryAdvisoriesFilter.empty(), request);
    }

    /**
     * List repository advisories ({@code GET /repos/{owner}/{repo}/security-advisories}).
     *
     * @param owner the owner
     * @param repo the repo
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
    public GitHubPage<GitHubRepositoryAdvisory> listRepositoryAdvisories(
            final String owner, final String repo, final GitHubListRepositoryAdvisoriesFilter filter)
            throws IOException {
        return listRepositoryAdvisories(owner, repo, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List repository advisories ({@code GET /repos/{owner}/{repo}/security-advisories}).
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
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubRepositoryAdvisory> listRepositoryAdvisories(
            final String owner,
            final String repo,
            final GitHubListRepositoryAdvisoriesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("security-advisories/list-repository-advisories", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_ADVISORIES,
                filter.toQueryParameters(),
                request,
                REPOSITORY_ADVISORY_CURSOR_SPEC,
                owner,
                repo);
    }

    /**
     * Create repository advisory ({@code POST /repos/{owner}/{repo}/security-advisories}).
     *
     * @param owner the owner
     * @param repo the repo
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
    public GitHubRepositoryAdvisory createRepositoryAdvisory(
            final String owner, final String repo, final GitHubCreateRepositoryAdvisoryPayload payload)
            throws IOException {
        requireFlavor("security-advisories/create-repository-advisory", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPOSITORY_ADVISORIES, owner, repo), payload), GitHubRepositoryAdvisory.class);
    }

    /**
     * Create private vulnerability report ({@code POST /repos/{owner}/{repo}/security-advisories/reports}).
     *
     * @param owner the owner
     * @param repo the repo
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
    public GitHubRepositoryAdvisory createPrivateVulnerabilityReport(
            final String owner, final String repo, final GitHubCreatePrivateVulnerabilityReportPayload payload)
            throws IOException {
        requireFlavor("security-advisories/create-private-vulnerability-report", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_PRIVATE_VULNERABILITY_REPORT, owner, repo), payload),
                GitHubRepositoryAdvisory.class);
    }

    /**
     * Get repository advisory ({@code GET /repos/{owner}/{repo}/security-advisories/{ghsa_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ghsaId the ghsa id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ghsaId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubRepositoryAdvisory> getRepositoryAdvisory(
            final String owner, final String repo, final String ghsaId) throws IOException {
        requireFlavor("security-advisories/get-repository-advisory", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ghsaId, PARAM_GHSAID);
        return caller.find(get(GET_REPOSITORY_ADVISORY, owner, repo, ghsaId), GitHubRepositoryAdvisory.class);
    }

    /**
     * Update repository advisory ({@code PATCH /repos/{owner}/{repo}/security-advisories/{ghsa_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ghsaId the ghsa id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ghsaId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubRepositoryAdvisory updateRepositoryAdvisory(
            final String owner,
            final String repo,
            final String ghsaId,
            final GitHubUpdateRepositoryAdvisoryPayload payload)
            throws IOException {
        requireFlavor("security-advisories/update-repository-advisory", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ghsaId, PARAM_GHSAID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_REPOSITORY_ADVISORY, owner, repo, ghsaId), payload),
                GitHubRepositoryAdvisory.class);
    }

    /**
     * List repository advisory comments ({@code GET /repos/{owner}/{repo}/security-advisories/{ghsa_id}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ghsaId the ghsa id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ghsaId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubRepositoryAdvisoryComment> listRepositoryAdvisoryComments(
            final String owner, final String repo, final String ghsaId) throws IOException {
        return listRepositoryAdvisoryComments(
                owner, repo, ghsaId, GitHubListRepositoryAdvisoryCommentsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List repository advisory comments ({@code GET /repos/{owner}/{repo}/security-advisories/{ghsa_id}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ghsaId the ghsa id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ghsaId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubRepositoryAdvisoryComment> listRepositoryAdvisoryComments(
            final String owner, final String repo, final String ghsaId, final GitHubPageRequest request)
            throws IOException {
        return listRepositoryAdvisoryComments(
                owner, repo, ghsaId, GitHubListRepositoryAdvisoryCommentsFilter.empty(), request);
    }

    /**
     * List repository advisory comments ({@code GET /repos/{owner}/{repo}/security-advisories/{ghsa_id}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ghsaId the ghsa id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ghsaId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubRepositoryAdvisoryComment> listRepositoryAdvisoryComments(
            final String owner,
            final String repo,
            final String ghsaId,
            final GitHubListRepositoryAdvisoryCommentsFilter filter)
            throws IOException {
        return listRepositoryAdvisoryComments(owner, repo, ghsaId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List repository advisory comments ({@code GET /repos/{owner}/{repo}/security-advisories/{ghsa_id}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ghsaId the ghsa id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ghsaId} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubRepositoryAdvisoryComment> listRepositoryAdvisoryComments(
            final String owner,
            final String repo,
            final String ghsaId,
            final GitHubListRepositoryAdvisoryCommentsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("security-advisories/list-repository-advisory-comments", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ghsaId, PARAM_GHSAID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_ADVISORY_COMMENTS,
                filter.toQueryParameters(),
                request,
                REPOSITORY_ADVISORY_COMMENT_SPEC,
                owner,
                repo,
                ghsaId);
    }

    /**
     * Create repository advisory comment ({@code POST /repos/{owner}/{repo}/security-advisories/{ghsa_id}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ghsaId the ghsa id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ghsaId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubRepositoryAdvisoryComment createRepositoryAdvisoryComment(
            final String owner,
            final String repo,
            final String ghsaId,
            final GitHubCreateRepositoryAdvisoryCommentPayload payload)
            throws IOException {
        requireFlavor("security-advisories/create-repository-advisory-comment", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ghsaId, PARAM_GHSAID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPOSITORY_ADVISORY_COMMENTS, owner, repo, ghsaId), payload),
                GitHubRepositoryAdvisoryComment.class);
    }

    /**
     * Get repository advisory comment ({@code GET
     * /repos/{owner}/{repo}/security-advisories/{ghsa_id}/comments/{comment_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ghsaId the ghsa id
     * @param commentId the comment id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ghsaId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubRepositoryAdvisoryComment> getRepositoryAdvisoryComment(
            final String owner, final String repo, final String ghsaId, final long commentId) throws IOException {
        requireFlavor("security-advisories/get-repository-advisory-comment", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ghsaId, PARAM_GHSAID);
        return caller.find(
                get(GET_REPOSITORY_ADVISORY_COMMENT, owner, repo, ghsaId, commentId),
                GitHubRepositoryAdvisoryComment.class);
    }

    /**
     * Update repository advisory comment ({@code PATCH
     * /repos/{owner}/{repo}/security-advisories/{ghsa_id}/comments/{comment_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ghsaId the ghsa id
     * @param commentId the comment id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ghsaId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubRepositoryAdvisoryComment updateRepositoryAdvisoryComment(
            final String owner,
            final String repo,
            final String ghsaId,
            final long commentId,
            final GitHubUpdateRepositoryAdvisoryCommentPayload payload)
            throws IOException {
        requireFlavor("security-advisories/update-repository-advisory-comment", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ghsaId, PARAM_GHSAID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_REPOSITORY_ADVISORY_COMMENT, owner, repo, ghsaId, commentId), payload),
                GitHubRepositoryAdvisoryComment.class);
    }

    /**
     * Create repository advisory cve request ({@code POST /repos/{owner}/{repo}/security-advisories/{ghsa_id}/cve}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ghsaId the ghsa id
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ghsaId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void createRepositoryAdvisoryCveRequest(final String owner, final String repo, final String ghsaId)
            throws IOException {
        requireFlavor(
                "security-advisories/create-repository-advisory-cve-request", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ghsaId, PARAM_GHSAID);
        caller.send(post(CREATE_REPOSITORY_ADVISORY_CVE_REQUEST, owner, repo, ghsaId));
    }

    /**
     * Create fork ({@code POST /repos/{owner}/{repo}/security-advisories/{ghsa_id}/forks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ghsaId the ghsa id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ghsaId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubFullRepository createFork(final String owner, final String repo, final String ghsaId)
            throws IOException {
        requireFlavor("security-advisories/create-fork", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ghsaId, PARAM_GHSAID);
        return caller.fetch(post(CREATE_FORK, owner, repo, ghsaId), GitHubFullRepository.class);
    }
}
