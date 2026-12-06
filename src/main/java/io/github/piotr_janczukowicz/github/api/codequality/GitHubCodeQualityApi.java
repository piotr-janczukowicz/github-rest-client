package io.github.piotr_janczukowicz.github.api.codequality;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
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

public final class GitHubCodeQualityApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_FINDINGS_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/code-quality/findings");
    private static final PathTemplate GET_FINDING =
            PathTemplate.of("/repos/{owner}/{repo}/code-quality/findings/{finding_number}");
    private static final PathTemplate GET_SETUP = PathTemplate.of("/repos/{owner}/{repo}/code-quality/setup");
    private static final JsonType<List<GitHubCodeQualityFinding>> CODE_QUALITY_FINDING_LIST_TYPE =
            JsonTypes.listOf(GitHubCodeQualityFinding.class);
    private static final GitHubListSpec<GitHubCodeQualityFinding> CODE_QUALITY_FINDING_CURSOR_SPEC =
            GitHubListSpec.array(Set.of(GitHubPageRequestKind.CURSOR), CODE_QUALITY_FINDING_LIST_TYPE);

    public GitHubCodeQualityApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List findings for repo ({@code GET /repos/{owner}/{repo}/code-quality/findings}).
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
    public GitHubPage<GitHubCodeQualityFinding> listFindingsForRepo(final String owner, final String repo)
            throws IOException {
        return listFindingsForRepo(owner, repo, GitHubListFindingsForRepoFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List findings for repo ({@code GET /repos/{owner}/{repo}/code-quality/findings}).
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
    public GitHubPage<GitHubCodeQualityFinding> listFindingsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listFindingsForRepo(owner, repo, GitHubListFindingsForRepoFilter.empty(), request);
    }

    /**
     * List findings for repo ({@code GET /repos/{owner}/{repo}/code-quality/findings}).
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
    public GitHubPage<GitHubCodeQualityFinding> listFindingsForRepo(
            final String owner, final String repo, final GitHubListFindingsForRepoFilter filter) throws IOException {
        return listFindingsForRepo(owner, repo, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List findings for repo ({@code GET /repos/{owner}/{repo}/code-quality/findings}).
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
    public GitHubPage<GitHubCodeQualityFinding> listFindingsForRepo(
            final String owner,
            final String repo,
            final GitHubListFindingsForRepoFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("code-quality/list-findings-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_FINDINGS_FOR_REPO,
                filter.toQueryParameters(),
                request,
                CODE_QUALITY_FINDING_CURSOR_SPEC,
                owner,
                repo);
    }

    /**
     * Get finding ({@code GET /repos/{owner}/{repo}/code-quality/findings/{finding_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param findingNumber the finding number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCodeQualityFinding> getFinding(
            final String owner, final String repo, final long findingNumber) throws IOException {
        requireFlavor("code-quality/get-finding", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_FINDING, owner, repo, findingNumber), GitHubCodeQualityFinding.class);
    }

    /**
     * Get setup ({@code GET /repos/{owner}/{repo}/code-quality/setup}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodeQualitySetup getSetup(final String owner, final String repo) throws IOException {
        requireFlavor("code-quality/get-setup", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_SETUP, owner, repo), GitHubCodeQualitySetup.class);
    }

    /**
     * Update setup ({@code PATCH /repos/{owner}/{repo}/code-quality/setup}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCodeQualitySetupUpdateResponse> updateSetup(
            final String owner, final String repo, final GitHubCodeQualitySetupUpdate payload) throws IOException {
        requireFlavor("code-quality/update-setup", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetchOptional(
                caller.json(patch(GET_SETUP, owner, repo), payload), GitHubCodeQualitySetupUpdateResponse.class);
    }
}
