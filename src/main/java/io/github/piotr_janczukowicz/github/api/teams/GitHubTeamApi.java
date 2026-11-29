package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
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

public final class GitHubTeamApi extends GitHubResourceApi {
    private static final String SINCE_2020_01_21 = "2020-01-21";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_TEAMSLUG = "teamSlug";
    private static final PathTemplate LIST = PathTemplate.of("/orgs/{org}/teams");
    private static final PathTemplate GET_BY_NAME = PathTemplate.of("/orgs/{org}/teams/{team_slug}");
    private static final PathTemplate LIST_REPOS_IN_ORG = PathTemplate.of("/orgs/{org}/teams/{team_slug}/repos");
    private static final PathTemplate CHECK_PERMISSIONS_FOR_REPO_IN_ORG =
            PathTemplate.of("/orgs/{org}/teams/{team_slug}/repos/{owner}/{repo}");
    private static final PathTemplate LIST_CHILD_IN_ORG = PathTemplate.of("/orgs/{org}/teams/{team_slug}/teams");
    private static final PathTemplate GET_LEGACY = PathTemplate.of("/teams/{team_id}");
    private static final PathTemplate LIST_REPOS_LEGACY = PathTemplate.of("/teams/{team_id}/repos");
    private static final PathTemplate CHECK_PERMISSIONS_FOR_REPO_LEGACY =
            PathTemplate.of("/teams/{team_id}/repos/{owner}/{repo}");
    private static final PathTemplate LIST_CHILD_LEGACY = PathTemplate.of("/teams/{team_id}/teams");
    private static final PathTemplate LIST_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/teams");
    private static final JsonType<List<GitHubTeam>> TEAM_LIST_TYPE = JsonTypes.listOf(GitHubTeam.class);
    private static final JsonType<List<GitHubMinimalRepository>> MINIMAL_REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitHubMinimalRepository.class);
    private static final JsonType<List<GitHubTeamFull>> TEAM_FULL_LIST_TYPE = JsonTypes.listOf(GitHubTeamFull.class);
    private static final GitHubListSpec<GitHubTeam> TEAM_SPEC = GitHubListSpec.pages(TEAM_LIST_TYPE);
    private static final GitHubListSpec<GitHubMinimalRepository> MINIMAL_REPOSITORY_SPEC =
            GitHubListSpec.pages(MINIMAL_REPOSITORY_LIST_TYPE);
    private static final GitHubListSpec<GitHubTeamFull> TEAM_FULL_SPEC = GitHubListSpec.pages(TEAM_FULL_LIST_TYPE);

    public GitHubTeamApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /orgs/{org}/teams}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeam> list(final String org) throws IOException {
        return list(org, GitHubListTeamsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List ({@code GET /orgs/{org}/teams}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeam> list(final String org, final GitHubPageRequest request) throws IOException {
        return list(org, GitHubListTeamsFilter.empty(), request);
    }

    /**
     * List ({@code GET /orgs/{org}/teams}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeam> list(final String org, final GitHubListTeamsFilter filter) throws IOException {
        return list(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List ({@code GET /orgs/{org}/teams}).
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
    public GitHubPage<GitHubTeam> list(
            final String org, final GitHubListTeamsFilter filter, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST, filter.toQueryParameters(), request, TEAM_SPEC, org);
    }

    /**
     * Create ({@code POST /orgs/{org}/teams}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubTeamFull create(final String org, final GitHubCreateTeamPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST, org), payload), GitHubTeamFull.class);
    }

    /**
     * Get by name ({@code GET /orgs/{org}/teams/{team_slug}}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubTeamFull> getByName(final String org, final String teamSlug) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        return caller.find(get(GET_BY_NAME, org, teamSlug), GitHubTeamFull.class);
    }

    /**
     * Update in org ({@code PATCH /orgs/{org}/teams/{team_slug}}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubTeamFull updateInOrg(final String org, final String teamSlug, final GitHubUpdateTeamPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_BY_NAME, org, teamSlug), payload), GitHubTeamFull.class);
    }

    /**
     * Update in org ({@code PATCH /orgs/{org}/teams/{team_slug}}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubTeamFull updateInOrg(final String org, final String teamSlug) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        return caller.fetch(patch(GET_BY_NAME, org, teamSlug), GitHubTeamFull.class);
    }

    /**
     * Delete in org ({@code DELETE /orgs/{org}/teams/{team_slug}}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteInOrg(final String org, final String teamSlug) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        caller.send(delete(GET_BY_NAME, org, teamSlug));
    }

    /**
     * List repos in org ({@code GET /orgs/{org}/teams/{team_slug}/repos}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listReposInOrg(final String org, final String teamSlug)
            throws IOException {
        return listReposInOrg(org, teamSlug, GitHubPageRequest.byPage());
    }

    /**
     * List repos in org ({@code GET /orgs/{org}/teams/{team_slug}/repos}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listReposInOrg(
            final String org, final String teamSlug, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_REPOS_IN_ORG, Map.of(), request, MINIMAL_REPOSITORY_SPEC, org, teamSlug);
    }

    /**
     * Check permissions for repo in org ({@code GET /orgs/{org}/teams/{team_slug}/repos/{owner}/{repo}}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @param owner the owner
     * @param repo the repo
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code org}, {@code teamSlug}, {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public boolean checkPermissionsForRepoInOrg(
            final String org, final String teamSlug, final String owner, final String repo) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.exists(get(CHECK_PERMISSIONS_FOR_REPO_IN_ORG, org, teamSlug, owner, repo));
    }

    /**
     * Check permissions for repo in org repository ({@code GET /orgs/{org}/teams/{team_slug}/repos/{owner}/{repo}}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers 404 or with no body
     * @throws IllegalArgumentException if {@code org}, {@code teamSlug}, {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubTeamRepository> checkPermissionsForRepoInOrgRepository(
            final String org, final String teamSlug, final String owner, final String repo) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.findOptional(
                get(CHECK_PERMISSIONS_FOR_REPO_IN_ORG, org, teamSlug, owner, repo)
                        .withHeader("Accept", "application/vnd.github.v3.repository+json"),
                GitHubTeamRepository.class);
    }

    /**
     * Add or update repo permissions in org ({@code PUT /orgs/{org}/teams/{team_slug}/repos/{owner}/{repo}}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org}, {@code teamSlug}, {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void addOrUpdateRepoPermissionsInOrg(
            final String org,
            final String teamSlug,
            final String owner,
            final String repo,
            final GitHubUpsertTeamRepositoryPermissionPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(CHECK_PERMISSIONS_FOR_REPO_IN_ORG, org, teamSlug, owner, repo), payload));
    }

    /**
     * Add or update repo permissions in org ({@code PUT /orgs/{org}/teams/{team_slug}/repos/{owner}/{repo}}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code org}, {@code teamSlug}, {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void addOrUpdateRepoPermissionsInOrg(
            final String org, final String teamSlug, final String owner, final String repo) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(put(CHECK_PERMISSIONS_FOR_REPO_IN_ORG, org, teamSlug, owner, repo));
    }

    /**
     * Remove repo in org ({@code DELETE /orgs/{org}/teams/{team_slug}/repos/{owner}/{repo}}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code org}, {@code teamSlug}, {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeRepoInOrg(final String org, final String teamSlug, final String owner, final String repo)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(CHECK_PERMISSIONS_FOR_REPO_IN_ORG, org, teamSlug, owner, repo));
    }

    /**
     * List child in org ({@code GET /orgs/{org}/teams/{team_slug}/teams}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeam> listChildInOrg(final String org, final String teamSlug) throws IOException {
        return listChildInOrg(org, teamSlug, GitHubPageRequest.byPage());
    }

    /**
     * List child in org ({@code GET /orgs/{org}/teams/{team_slug}/teams}).
     *
     * @param org the org
     * @param teamSlug the team_slug
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeam> listChildInOrg(
            final String org, final String teamSlug, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_CHILD_IN_ORG, Map.of(), request, TEAM_SPEC, org, teamSlug);
    }

    /**
     * Get legacy ({@code GET /teams/{team_id}}).
     *
     * @param teamId the team_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public Optional<GitHubTeamFull> getLegacy(final long teamId) throws IOException {
        return caller.find(get(GET_LEGACY, teamId), GitHubTeamFull.class);
    }

    /**
     * Update legacy ({@code PATCH /teams/{team_id}}).
     *
     * @param teamId the team_id
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubTeamFull updateLegacy(final long teamId, final GitHubUpdateTeamLegacyPayload payload)
            throws IOException {
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_LEGACY, teamId), payload), GitHubTeamFull.class);
    }

    /**
     * Delete legacy ({@code DELETE /teams/{team_id}}).
     *
     * @param teamId the team_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public void deleteLegacy(final long teamId) throws IOException {
        caller.send(delete(GET_LEGACY, teamId));
    }

    /**
     * List repos legacy ({@code GET /teams/{team_id}/repos}).
     *
     * @param teamId the team_id
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubPage<GitHubMinimalRepository> listReposLegacy(final long teamId) throws IOException {
        return listReposLegacy(teamId, GitHubPageRequest.byPage());
    }

    /**
     * List repos legacy ({@code GET /teams/{team_id}/repos}).
     *
     * @param teamId the team_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubPage<GitHubMinimalRepository> listReposLegacy(final long teamId, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_REPOS_LEGACY, Map.of(), request, MINIMAL_REPOSITORY_SPEC, teamId);
    }

    /**
     * Check permissions for repo legacy ({@code GET /teams/{team_id}/repos/{owner}/{repo}}).
     *
     * @param teamId the team_id
     * @param owner the owner
     * @param repo the repo
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public boolean checkPermissionsForRepoLegacy(final long teamId, final String owner, final String repo)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.exists(get(CHECK_PERMISSIONS_FOR_REPO_LEGACY, teamId, owner, repo));
    }

    /**
     * Check permissions for repo legacy repository ({@code GET /teams/{team_id}/repos/{owner}/{repo}}).
     *
     * @param teamId the team_id
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers 404 or with no body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public Optional<GitHubTeamRepository> checkPermissionsForRepoLegacyRepository(
            final long teamId, final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.findOptional(
                get(CHECK_PERMISSIONS_FOR_REPO_LEGACY, teamId, owner, repo)
                        .withHeader("Accept", "application/vnd.github.v3.repository+json"),
                GitHubTeamRepository.class);
    }

    /**
     * Add or update repo permissions legacy ({@code PUT /teams/{team_id}/repos/{owner}/{repo}}).
     *
     * @param teamId the team_id
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public void addOrUpdateRepoPermissionsLegacy(
            final long teamId,
            final String owner,
            final String repo,
            final GitHubUpsertTeamRepositoryPermissionLegacyPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(CHECK_PERMISSIONS_FOR_REPO_LEGACY, teamId, owner, repo), payload));
    }

    /**
     * Add or update repo permissions legacy ({@code PUT /teams/{team_id}/repos/{owner}/{repo}}).
     *
     * @param teamId the team_id
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public void addOrUpdateRepoPermissionsLegacy(final long teamId, final String owner, final String repo)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(put(CHECK_PERMISSIONS_FOR_REPO_LEGACY, teamId, owner, repo));
    }

    /**
     * Remove repo legacy ({@code DELETE /teams/{team_id}/repos/{owner}/{repo}}).
     *
     * @param teamId the team_id
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public void removeRepoLegacy(final long teamId, final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(CHECK_PERMISSIONS_FOR_REPO_LEGACY, teamId, owner, repo));
    }

    /**
     * List child legacy ({@code GET /teams/{team_id}/teams}).
     *
     * @param teamId the team_id
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubPage<GitHubTeam> listChildLegacy(final long teamId) throws IOException {
        return listChildLegacy(teamId, GitHubPageRequest.byPage());
    }

    /**
     * List child legacy ({@code GET /teams/{team_id}/teams}).
     *
     * @param teamId the team_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubPage<GitHubTeam> listChildLegacy(final long teamId, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_CHILD_LEGACY, Map.of(), request, TEAM_SPEC, teamId);
    }

    /**
     * List for authenticated user ({@code GET /user/teams}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeamFull> listForAuthenticatedUser() throws IOException {
        return listForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List for authenticated user ({@code GET /user/teams}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeamFull> listForAuthenticatedUser(final GitHubPageRequest request) throws IOException {
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_FOR_AUTHENTICATED_USER, Map.of(), request, TEAM_FULL_SPEC);
    }
}
