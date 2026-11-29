package io.github.piotr_janczukowicz.github.api.licenses;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubLicenseSimple;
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
import java.util.Optional;

public final class GitHubLicensesApi extends GitHubResourceApi {
    private static final PathTemplate GET_ALL_COMMONLY_USED = PathTemplate.of("/licenses");
    private static final PathTemplate GET = PathTemplate.of("/licenses/{license}");
    private static final PathTemplate GET_FOR_REPO = PathTemplate.of("/repos/{owner}/{repo}/license");
    private static final JsonType<List<GitHubLicenseSimple>> LICENSE_SIMPLE_LIST_TYPE =
            JsonTypes.listOf(GitHubLicenseSimple.class);
    private static final GitHubListSpec<GitHubLicenseSimple> LICENSE_SIMPLE_SPEC =
            GitHubListSpec.pages(LICENSE_SIMPLE_LIST_TYPE);

    public GitHubLicensesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get all commonly used ({@code GET /licenses}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLicenseSimple> getAllCommonlyUsed() throws IOException {
        return getAllCommonlyUsed(GitHubGetAllCommonlyUsedFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * Get all commonly used ({@code GET /licenses}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLicenseSimple> getAllCommonlyUsed(final GitHubPageRequest request) throws IOException {
        return getAllCommonlyUsed(GitHubGetAllCommonlyUsedFilter.empty(), request);
    }

    /**
     * Get all commonly used ({@code GET /licenses}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLicenseSimple> getAllCommonlyUsed(final GitHubGetAllCommonlyUsedFilter filter)
            throws IOException {
        return getAllCommonlyUsed(filter, GitHubPageRequest.byPage());
    }

    /**
     * Get all commonly used ({@code GET /licenses}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLicenseSimple> getAllCommonlyUsed(
            final GitHubGetAllCommonlyUsedFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(GET_ALL_COMMONLY_USED, filter.toQueryParameters(), request, LICENSE_SIMPLE_SPEC);
    }

    /**
     * Get ({@code GET /licenses/{license}}).
     *
     * @param license the license
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code license} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubLicense> get(final String license) throws IOException {
        requireNotBlank(license, "license");
        return caller.find(get(GET, license), GitHubLicense.class);
    }

    /**
     * Get for repo ({@code GET /repos/{owner}/{repo}/license}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubLicenseContent> getForRepo(final String owner, final String repo) throws IOException {
        return getForRepo(owner, repo, GitHubGetForRepoFilter.empty());
    }

    /**
     * Get for repo ({@code GET /repos/{owner}/{repo}/license}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubLicenseContent> getForRepo(
            final String owner, final String repo, final GitHubGetForRepoFilter filter) throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(filter, "filter");
        return caller.find(
                get(GET_FOR_REPO, owner, repo).withQuery(filter.toQueryParameters()), GitHubLicenseContent.class);
    }
}
