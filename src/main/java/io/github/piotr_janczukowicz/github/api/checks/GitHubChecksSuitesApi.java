package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubChecksSuitesApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate CREATE_SUITE = PathTemplate.of("/repos/{owner}/{repo}/check-suites");
    private static final PathTemplate SET_SUITES_PREFERENCES =
            PathTemplate.of("/repos/{owner}/{repo}/check-suites/preferences");
    private static final PathTemplate GET_SUITE =
            PathTemplate.of("/repos/{owner}/{repo}/check-suites/{check_suite_id}");
    private static final PathTemplate REREQUEST_SUITE =
            PathTemplate.of("/repos/{owner}/{repo}/check-suites/{check_suite_id}/rerequest");
    private static final PathTemplate LIST_SUITES_FOR_REF =
            PathTemplate.of("/repos/{owner}/{repo}/commits/{+ref}/check-suites");
    private static final GitHubListSpec<GitHubCheckSuite> CHECK_SUITES_PAGE_SPEC = GitHubListSpec.wrapped(
            GitHubPageRequestKindValidators.PAGE,
            GitHubCheckSuitesPage.class,
            GitHubCheckSuitesPage::checkSuites,
            GitHubCheckSuitesPage::totalCount);

    public GitHubChecksSuitesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create suite ({@code POST /repos/{owner}/{repo}/check-suites}).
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
    public GitHubCheckSuite createSuite(final String owner, final String repo, final GitHubCreateSuitePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(CREATE_SUITE, owner, repo), payload), GitHubCheckSuite.class);
    }

    /**
     * Set suites preferences ({@code PATCH /repos/{owner}/{repo}/check-suites/preferences}).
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
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubCheckSuitePreference setSuitesPreferences(
            final String owner, final String repo, final GitHubSetSuitesPreferencesPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(SET_SUITES_PREFERENCES, owner, repo), payload), GitHubCheckSuitePreference.class);
    }

    /**
     * Get suite ({@code GET /repos/{owner}/{repo}/check-suites/{check_suite_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param checkSuiteId the check_suite_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCheckSuite> getSuite(final String owner, final String repo, final long checkSuiteId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_SUITE, owner, repo, checkSuiteId), GitHubCheckSuite.class);
    }

    /**
     * Rerequest suite ({@code POST /repos/{owner}/{repo}/check-suites/{check_suite_id}/rerequest}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param checkSuiteId the check_suite_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void rerequestSuite(final String owner, final String repo, final long checkSuiteId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(post(REREQUEST_SUITE, owner, repo, checkSuiteId));
    }

    /**
     * List suites for ref ({@code GET /repos/{owner}/{repo}/commits/{ref}/check-suites}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCheckSuite> listSuitesForRef(final String owner, final String repo, final String ref)
            throws IOException {
        return listSuitesForRef(owner, repo, ref, GitHubListSuitesForRefFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List suites for ref ({@code GET /repos/{owner}/{repo}/commits/{ref}/check-suites}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCheckSuite> listSuitesForRef(
            final String owner, final String repo, final String ref, final GitHubPageRequest request)
            throws IOException {
        return listSuitesForRef(owner, repo, ref, GitHubListSuitesForRefFilter.empty(), request);
    }

    /**
     * List suites for ref ({@code GET /repos/{owner}/{repo}/commits/{ref}/check-suites}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCheckSuite> listSuitesForRef(
            final String owner, final String repo, final String ref, final GitHubListSuitesForRefFilter filter)
            throws IOException {
        return listSuitesForRef(owner, repo, ref, filter, GitHubPageRequest.byPage());
    }

    /**
     * List suites for ref ({@code GET /repos/{owner}/{repo}/commits/{ref}/check-suites}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCheckSuite> listSuitesForRef(
            final String owner,
            final String repo,
            final String ref,
            final GitHubListSuitesForRefFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, "ref");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(
                LIST_SUITES_FOR_REF, filter.toQueryParameters(), request, CHECK_SUITES_PAGE_SPEC, owner, repo, ref);
    }
}
