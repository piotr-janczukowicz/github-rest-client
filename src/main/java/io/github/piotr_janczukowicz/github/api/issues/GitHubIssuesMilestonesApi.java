package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubMilestone;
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

public final class GitHubIssuesMilestonesApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_MILESTONES = PathTemplate.of("/repos/{owner}/{repo}/milestones");
    private static final PathTemplate GET_MILESTONE =
            PathTemplate.of("/repos/{owner}/{repo}/milestones/{milestone_number}");
    private static final JsonType<List<GitHubMilestone>> MILESTONE_LIST_TYPE = JsonTypes.listOf(GitHubMilestone.class);
    private static final GitHubListSpec<GitHubMilestone> MILESTONE_SPEC = GitHubListSpec.pages(MILESTONE_LIST_TYPE);

    public GitHubIssuesMilestonesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List milestones ({@code GET /repos/{owner}/{repo}/milestones}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMilestone> listMilestones(final String owner, final String repo) throws IOException {
        return listMilestones(owner, repo, GitHubListMilestonesFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List milestones ({@code GET /repos/{owner}/{repo}/milestones}).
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
    public GitHubPage<GitHubMilestone> listMilestones(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listMilestones(owner, repo, GitHubListMilestonesFilter.empty(), request);
    }

    /**
     * List milestones ({@code GET /repos/{owner}/{repo}/milestones}).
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
    public GitHubPage<GitHubMilestone> listMilestones(
            final String owner, final String repo, final GitHubListMilestonesFilter filter) throws IOException {
        return listMilestones(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List milestones ({@code GET /repos/{owner}/{repo}/milestones}).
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
    public GitHubPage<GitHubMilestone> listMilestones(
            final String owner,
            final String repo,
            final GitHubListMilestonesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(LIST_MILESTONES, filter.toQueryParameters(), request, MILESTONE_SPEC, owner, repo);
    }

    /**
     * Create milestone ({@code POST /repos/{owner}/{repo}/milestones}).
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
    public GitHubMilestone createMilestone(
            final String owner, final String repo, final GitHubCreateMilestonePayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_MILESTONES, owner, repo), payload), GitHubMilestone.class);
    }

    /**
     * Get milestone ({@code GET /repos/{owner}/{repo}/milestones/{milestone_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param milestoneNumber the milestone_number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubMilestone> getMilestone(final String owner, final String repo, final long milestoneNumber)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_MILESTONE, owner, repo, milestoneNumber), GitHubMilestone.class);
    }

    /**
     * Update milestone ({@code PATCH /repos/{owner}/{repo}/milestones/{milestone_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param milestoneNumber the milestone_number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubMilestone updateMilestone(
            final String owner,
            final String repo,
            final long milestoneNumber,
            final GitHubUpdateMilestonePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_MILESTONE, owner, repo, milestoneNumber), payload), GitHubMilestone.class);
    }

    /**
     * Update milestone ({@code PATCH /repos/{owner}/{repo}/milestones/{milestone_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param milestoneNumber the milestone_number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubMilestone updateMilestone(final String owner, final String repo, final long milestoneNumber)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(patch(GET_MILESTONE, owner, repo, milestoneNumber), GitHubMilestone.class);
    }

    /**
     * Delete milestone ({@code DELETE /repos/{owner}/{repo}/milestones/{milestone_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param milestoneNumber the milestone_number
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteMilestone(final String owner, final String repo, final long milestoneNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_MILESTONE, owner, repo, milestoneNumber));
    }
}
