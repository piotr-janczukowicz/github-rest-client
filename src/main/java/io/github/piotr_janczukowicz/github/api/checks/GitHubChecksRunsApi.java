package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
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
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubChecksRunsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate CREATE = PathTemplate.of("/repos/{owner}/{repo}/check-runs");
    private static final PathTemplate GET = PathTemplate.of("/repos/{owner}/{repo}/check-runs/{check_run_id}");
    private static final PathTemplate LIST_ANNOTATIONS =
            PathTemplate.of("/repos/{owner}/{repo}/check-runs/{check_run_id}/annotations");
    private static final PathTemplate REREQUEST_RUN =
            PathTemplate.of("/repos/{owner}/{repo}/check-runs/{check_run_id}/rerequest");
    private static final PathTemplate LIST_FOR_SUITE =
            PathTemplate.of("/repos/{owner}/{repo}/check-suites/{check_suite_id}/check-runs");
    private static final PathTemplate LIST_FOR_REF = PathTemplate.of("/repos/{owner}/{repo}/commits/{+ref}/check-runs");
    private static final JsonType<List<GitHubCheckAnnotation>> CHECK_ANNOTATION_LIST_TYPE =
            JsonTypes.listOf(GitHubCheckAnnotation.class);
    private static final GitHubListSpec<GitHubCheckAnnotation> CHECK_ANNOTATION_SPEC =
            GitHubListSpec.pages(CHECK_ANNOTATION_LIST_TYPE);
    private static final GitHubListSpec<GitHubCheckRun> CHECK_RUNS_PAGE_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubCheckRunsPage.class,
            GitHubCheckRunsPage::checkRuns,
            GitHubCheckRunsPage::totalCount);

    public GitHubChecksRunsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create ({@code POST /repos/{owner}/{repo}/check-runs}).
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
    public GitHubCheckRun create(final String owner, final String repo, final GitHubCreateCheckRunPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(CREATE, owner, repo), payload), GitHubCheckRun.class);
    }

    /**
     * Get ({@code GET /repos/{owner}/{repo}/check-runs/{check_run_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param checkRunId the check run id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCheckRun> get(final String owner, final String repo, final long checkRunId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET, owner, repo, checkRunId), GitHubCheckRun.class);
    }

    /**
     * Update ({@code PATCH /repos/{owner}/{repo}/check-runs/{check_run_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param checkRunId the check run id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubCheckRun update(
            final String owner, final String repo, final long checkRunId, final GitHubUpdateCheckRunPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(GET, owner, repo, checkRunId), payload), GitHubCheckRun.class);
    }

    /**
     * List annotations ({@code GET /repos/{owner}/{repo}/check-runs/{check_run_id}/annotations}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param checkRunId the check run id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCheckAnnotation> listAnnotations(
            final String owner, final String repo, final long checkRunId) throws IOException {
        return listAnnotations(owner, repo, checkRunId, GitHubPageRequest.byPage());
    }

    /**
     * List annotations ({@code GET /repos/{owner}/{repo}/check-runs/{check_run_id}/annotations}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param checkRunId the check run id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCheckAnnotation> listAnnotations(
            final String owner, final String repo, final long checkRunId, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_ANNOTATIONS, Map.of(), request, CHECK_ANNOTATION_SPEC, owner, repo, checkRunId);
    }

    /**
     * Rerequest run ({@code POST /repos/{owner}/{repo}/check-runs/{check_run_id}/rerequest}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param checkRunId the check run id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void rerequestRun(final String owner, final String repo, final long checkRunId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(post(REREQUEST_RUN, owner, repo, checkRunId));
    }

    /**
     * List for suite ({@code GET /repos/{owner}/{repo}/check-suites/{check_suite_id}/check-runs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param checkSuiteId the check suite id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCheckRun> listForSuite(final String owner, final String repo, final long checkSuiteId)
            throws IOException {
        return listForSuite(
                owner, repo, checkSuiteId, GitHubListCheckRunsForSuiteFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for suite ({@code GET /repos/{owner}/{repo}/check-suites/{check_suite_id}/check-runs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param checkSuiteId the check suite id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCheckRun> listForSuite(
            final String owner, final String repo, final long checkSuiteId, final GitHubPageRequest request)
            throws IOException {
        return listForSuite(owner, repo, checkSuiteId, GitHubListCheckRunsForSuiteFilter.empty(), request);
    }

    /**
     * List for suite ({@code GET /repos/{owner}/{repo}/check-suites/{check_suite_id}/check-runs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param checkSuiteId the check suite id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCheckRun> listForSuite(
            final String owner,
            final String repo,
            final long checkSuiteId,
            final GitHubListCheckRunsForSuiteFilter filter)
            throws IOException {
        return listForSuite(owner, repo, checkSuiteId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List for suite ({@code GET /repos/{owner}/{repo}/check-suites/{check_suite_id}/check-runs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param checkSuiteId the check suite id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCheckRun> listForSuite(
            final String owner,
            final String repo,
            final long checkSuiteId,
            final GitHubListCheckRunsForSuiteFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_FOR_SUITE, filter.toQueryParameters(), request, CHECK_RUNS_PAGE_SPEC, owner, repo, checkSuiteId);
    }

    /**
     * List for ref ({@code GET /repos/{owner}/{repo}/commits/{ref}/check-runs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCheckRun> listForRef(final String owner, final String repo, final String ref)
            throws IOException {
        return listForRef(owner, repo, ref, GitHubListCheckRunsForRefFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for ref ({@code GET /repos/{owner}/{repo}/commits/{ref}/check-runs}).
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
    public GitHubPage<GitHubCheckRun> listForRef(
            final String owner, final String repo, final String ref, final GitHubPageRequest request)
            throws IOException {
        return listForRef(owner, repo, ref, GitHubListCheckRunsForRefFilter.empty(), request);
    }

    /**
     * List for ref ({@code GET /repos/{owner}/{repo}/commits/{ref}/check-runs}).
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
    public GitHubPage<GitHubCheckRun> listForRef(
            final String owner, final String repo, final String ref, final GitHubListCheckRunsForRefFilter filter)
            throws IOException {
        return listForRef(owner, repo, ref, filter, GitHubPageRequest.byPage());
    }

    /**
     * List for ref ({@code GET /repos/{owner}/{repo}/commits/{ref}/check-runs}).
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
    public GitHubPage<GitHubCheckRun> listForRef(
            final String owner,
            final String repo,
            final String ref,
            final GitHubListCheckRunsForRefFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, "ref");
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_FOR_REF, filter.toQueryParameters(), request, CHECK_RUNS_PAGE_SPEC, owner, repo, ref);
    }
}
