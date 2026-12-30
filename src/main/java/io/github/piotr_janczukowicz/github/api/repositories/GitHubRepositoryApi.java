package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubFullRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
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
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubRepositoryApi extends GitHubResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_FOR_ORG = PathTemplate.of("/orgs/{org}/repos");
    private static final PathTemplate GET = PathTemplate.of("/repos/{owner}/{repo}");
    private static final PathTemplate LIST_ACTIVITIES = PathTemplate.of("/repos/{owner}/{repo}/activity");
    private static final PathTemplate CHECK_AUTOMATED_SECURITY_FIXES =
            PathTemplate.of("/repos/{owner}/{repo}/automated-security-fixes");
    private static final PathTemplate CODEOWNERS_ERRORS = PathTemplate.of("/repos/{owner}/{repo}/codeowners/errors");
    private static final PathTemplate LIST_CONTRIBUTORS = PathTemplate.of("/repos/{owner}/{repo}/contributors");
    private static final PathTemplate CREATE_DISPATCH_EVENT = PathTemplate.of("/repos/{owner}/{repo}/dispatches");
    private static final PathTemplate GET_HASH_ALGORITHM = PathTemplate.of("/repos/{owner}/{repo}/hash-algorithm");
    private static final PathTemplate CHECK_IMMUTABLE_RELEASES =
            PathTemplate.of("/repos/{owner}/{repo}/immutable-releases");
    private static final PathTemplate LIST_LANGUAGES = PathTemplate.of("/repos/{owner}/{repo}/languages");
    private static final PathTemplate CHECK_PRIVATE_VULNERABILITY_REPORTING =
            PathTemplate.of("/repos/{owner}/{repo}/private-vulnerability-reporting");
    private static final PathTemplate LIST_TAGS = PathTemplate.of("/repos/{owner}/{repo}/tags");
    private static final PathTemplate LIST_TEAMS = PathTemplate.of("/repos/{owner}/{repo}/teams");
    private static final PathTemplate GET_ALL_TOPICS = PathTemplate.of("/repos/{owner}/{repo}/topics");
    private static final PathTemplate TRANSFER = PathTemplate.of("/repos/{owner}/{repo}/transfer");
    private static final PathTemplate CHECK_VULNERABILITY_ALERTS =
            PathTemplate.of("/repos/{owner}/{repo}/vulnerability-alerts");
    private static final PathTemplate CREATE_USING_TEMPLATE =
            PathTemplate.of("/repos/{template_owner}/{template_repo}/generate");
    private static final PathTemplate LIST_PUBLIC = PathTemplate.of("/repositories");
    private static final PathTemplate LIST_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/repos");
    private static final PathTemplate LIST_FOR_USER = PathTemplate.of("/users/{username}/repos");
    private static final PathTemplate LIST_CACHE_INFO = PathTemplate.of("/repos/{owner}/{repo}/replicas/caches");
    private static final JsonType<List<GitHubMinimalRepository>> MINIMAL_REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitHubMinimalRepository.class);
    private static final JsonType<List<GitHubRepositoryActivity>> REPOSITORY_ACTIVITY_LIST_TYPE =
            JsonTypes.listOf(GitHubRepositoryActivity.class);
    private static final JsonType<List<GitHubContributor>> CONTRIBUTOR_LIST_TYPE =
            JsonTypes.listOf(GitHubContributor.class);
    private static final JsonType<Map<String, Integer>> INTEGER_MAP_TYPE = JsonTypes.mapOf(Integer.class);
    private static final JsonType<List<GitHubRepositoryTag>> REPOSITORY_TAG_LIST_TYPE =
            JsonTypes.listOf(GitHubRepositoryTag.class);
    private static final JsonType<List<GitHubTeam>> TEAM_LIST_TYPE = JsonTypes.listOf(GitHubTeam.class);
    private static final JsonType<List<GitHubRepository>> REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitHubRepository.class);
    private static final JsonType<List<GitHubListCacheInfoItem>> LIST_CACHE_INFO_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitHubListCacheInfoItem.class);
    private static final GitHubListSpec<GitHubMinimalRepository> MINIMAL_REPOSITORY_SPEC =
            GitHubListSpec.pages(MINIMAL_REPOSITORY_LIST_TYPE);
    private static final GitHubListSpec<GitHubRepositoryActivity> REPOSITORY_ACTIVITY_CURSOR_SPEC =
            GitHubListSpec.array(Set.of(GitHubPageRequestKind.CURSOR), REPOSITORY_ACTIVITY_LIST_TYPE);
    private static final GitHubListSpec<GitHubContributor> CONTRIBUTOR_SPEC =
            GitHubListSpec.pages(CONTRIBUTOR_LIST_TYPE);
    private static final GitHubListSpec<GitHubRepositoryTag> REPOSITORY_TAG_SPEC =
            GitHubListSpec.pages(REPOSITORY_TAG_LIST_TYPE);
    private static final GitHubListSpec<GitHubTeam> TEAM_SPEC = GitHubListSpec.pages(TEAM_LIST_TYPE);
    private static final GitHubListSpec<String> REPOSITORY_TOPICS_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE), GitHubRepositoryTopics.class, GitHubRepositoryTopics::names, null);
    private static final GitHubListSpec<GitHubMinimalRepository> MINIMAL_REPOSITORY_SINCE_UNSIZED_SPEC =
            GitHubListSpec.since(MINIMAL_REPOSITORY_LIST_TYPE).withoutPerPage();
    private static final GitHubListSpec<GitHubRepository> REPOSITORY_SPEC = GitHubListSpec.pages(REPOSITORY_LIST_TYPE);
    private static final GitHubListSpec<GitHubListCacheInfoItem> LIST_CACHE_INFO_ITEM_SPEC =
            GitHubListSpec.pages(LIST_CACHE_INFO_ITEM_LIST_TYPE);

    public GitHubRepositoryApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List for org ({@code GET /orgs/{org}/repos}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listForOrg(final String org) throws IOException {
        return listForOrg(org, GitHubListRepositoriesForOrgFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for org ({@code GET /orgs/{org}/repos}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listForOrg(final String org, final GitHubPageRequest request)
            throws IOException {
        return listForOrg(org, GitHubListRepositoriesForOrgFilter.empty(), request);
    }

    /**
     * List for org ({@code GET /orgs/{org}/repos}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listForOrg(
            final String org, final GitHubListRepositoriesForOrgFilter filter) throws IOException {
        return listForOrg(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List for org ({@code GET /orgs/{org}/repos}).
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
    public GitHubPage<GitHubMinimalRepository> listForOrg(
            final String org, final GitHubListRepositoriesForOrgFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, "org");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_FOR_ORG, filter.toQueryParameters(), request, MINIMAL_REPOSITORY_SPEC, org);
    }

    /**
     * Create in org ({@code POST /orgs/{org}/repos}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubFullRepository createInOrg(final String org, final GitHubCreateRepositoryInOrgPayload payload)
            throws IOException {
        requireNotBlank(org, "org");
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_FOR_ORG, org), payload), GitHubFullRepository.class);
    }

    /**
     * Get ({@code GET /repos/{owner}/{repo}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubFullRepository> get(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET, owner, repo), GitHubFullRepository.class);
    }

    /**
     * Update ({@code PATCH /repos/{owner}/{repo}}).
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
    public GitHubFullRepository update(
            final String owner, final String repo, final GitHubUpdateRepositoryPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET, owner, repo), payload), GitHubFullRepository.class);
    }

    /**
     * Update ({@code PATCH /repos/{owner}/{repo}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubFullRepository update(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(patch(GET, owner, repo), GitHubFullRepository.class);
    }

    /**
     * Delete ({@code DELETE /repos/{owner}/{repo}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void delete(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET, owner, repo));
    }

    /**
     * List activities ({@code GET /repos/{owner}/{repo}/activity}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepositoryActivity> listActivities(final String owner, final String repo)
            throws IOException {
        return listActivities(owner, repo, GitHubListActivitiesFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List activities ({@code GET /repos/{owner}/{repo}/activity}).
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
    public GitHubPage<GitHubRepositoryActivity> listActivities(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listActivities(owner, repo, GitHubListActivitiesFilter.empty(), request);
    }

    /**
     * List activities ({@code GET /repos/{owner}/{repo}/activity}).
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
    public GitHubPage<GitHubRepositoryActivity> listActivities(
            final String owner, final String repo, final GitHubListActivitiesFilter filter) throws IOException {
        return listActivities(owner, repo, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List activities ({@code GET /repos/{owner}/{repo}/activity}).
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
    public GitHubPage<GitHubRepositoryActivity> listActivities(
            final String owner,
            final String repo,
            final GitHubListActivitiesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_ACTIVITIES, filter.toQueryParameters(), request, REPOSITORY_ACTIVITY_CURSOR_SPEC, owner, repo);
    }

    /**
     * Check automated security fixes ({@code GET /repos/{owner}/{repo}/automated-security-fixes}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubAutomatedSecurityFixesStatus> checkAutomatedSecurityFixes(
            final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(CHECK_AUTOMATED_SECURITY_FIXES, owner, repo), GitHubAutomatedSecurityFixesStatus.class);
    }

    /**
     * Enable automated security fixes ({@code PUT /repos/{owner}/{repo}/automated-security-fixes}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void enableAutomatedSecurityFixes(final String owner, final String repo) throws IOException {
        requireFlavor("repos/enable-automated-security-fixes", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(put(CHECK_AUTOMATED_SECURITY_FIXES, owner, repo));
    }

    /**
     * Disable automated security fixes ({@code DELETE /repos/{owner}/{repo}/automated-security-fixes}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void disableAutomatedSecurityFixes(final String owner, final String repo) throws IOException {
        requireFlavor("repos/disable-automated-security-fixes", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(CHECK_AUTOMATED_SECURITY_FIXES, owner, repo));
    }

    /**
     * Codeowners errors ({@code GET /repos/{owner}/{repo}/codeowners/errors}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCodeownersErrors> codeownersErrors(final String owner, final String repo) throws IOException {
        return codeownersErrors(owner, repo, GitHubCodeownersErrorsFilter.empty());
    }

    /**
     * Codeowners errors ({@code GET /repos/{owner}/{repo}/codeowners/errors}).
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
    public Optional<GitHubCodeownersErrors> codeownersErrors(
            final String owner, final String repo, final GitHubCodeownersErrorsFilter filter) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(CODEOWNERS_ERRORS, owner, repo).withQuery(filter.toQueryParameters()),
                GitHubCodeownersErrors.class);
    }

    /**
     * List contributors ({@code GET /repos/{owner}/{repo}/contributors}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubContributor> listContributors(final String owner, final String repo) throws IOException {
        return listContributors(owner, repo, GitHubListContributorsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List contributors ({@code GET /repos/{owner}/{repo}/contributors}).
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
    public GitHubPage<GitHubContributor> listContributors(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listContributors(owner, repo, GitHubListContributorsFilter.empty(), request);
    }

    /**
     * List contributors ({@code GET /repos/{owner}/{repo}/contributors}).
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
    public GitHubPage<GitHubContributor> listContributors(
            final String owner, final String repo, final GitHubListContributorsFilter filter) throws IOException {
        return listContributors(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List contributors ({@code GET /repos/{owner}/{repo}/contributors}).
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
    public GitHubPage<GitHubContributor> listContributors(
            final String owner,
            final String repo,
            final GitHubListContributorsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_CONTRIBUTORS, filter.toQueryParameters(), request, CONTRIBUTOR_SPEC, owner, repo);
    }

    /**
     * Create dispatch event ({@code POST /repos/{owner}/{repo}/dispatches}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void createDispatchEvent(
            final String owner, final String repo, final GitHubCreateDispatchEventPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(CREATE_DISPATCH_EVENT, owner, repo), payload));
    }

    /**
     * Get hash algorithm ({@code GET /repos/{owner}/{repo}/hash-algorithm}).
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
    public GitHubRepositoryHashAlgorithmResponse getHashAlgorithm(final String owner, final String repo)
            throws IOException {
        requireFlavor("repos/get-hash-algorithm", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_HASH_ALGORITHM, owner, repo), GitHubRepositoryHashAlgorithmResponse.class);
    }

    /**
     * Check immutable releases ({@code GET /repos/{owner}/{repo}/immutable-releases}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubImmutableReleasesStatus> checkImmutableReleases(final String owner, final String repo)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(CHECK_IMMUTABLE_RELEASES, owner, repo), GitHubImmutableReleasesStatus.class);
    }

    /**
     * Enable immutable releases ({@code PUT /repos/{owner}/{repo}/immutable-releases}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void enableImmutableReleases(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(put(CHECK_IMMUTABLE_RELEASES, owner, repo));
    }

    /**
     * Disable immutable releases ({@code DELETE /repos/{owner}/{repo}/immutable-releases}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void disableImmutableReleases(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(CHECK_IMMUTABLE_RELEASES, owner, repo));
    }

    /**
     * List languages ({@code GET /repos/{owner}/{repo}/languages}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the values by name
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Map<String, Integer> listLanguages(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(LIST_LANGUAGES, owner, repo), INTEGER_MAP_TYPE);
    }

    /**
     * Check private vulnerability reporting ({@code GET /repos/{owner}/{repo}/private-vulnerability-reporting}).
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
    public GitHubPrivateVulnerabilityReportingStatus checkPrivateVulnerabilityReporting(
            final String owner, final String repo) throws IOException {
        requireFlavor("repos/check-private-vulnerability-reporting", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(CHECK_PRIVATE_VULNERABILITY_REPORTING, owner, repo),
                GitHubPrivateVulnerabilityReportingStatus.class);
    }

    /**
     * Enable private vulnerability reporting ({@code PUT /repos/{owner}/{repo}/private-vulnerability-reporting}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void enablePrivateVulnerabilityReporting(final String owner, final String repo) throws IOException {
        requireFlavor("repos/enable-private-vulnerability-reporting", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(put(CHECK_PRIVATE_VULNERABILITY_REPORTING, owner, repo));
    }

    /**
     * Disable private vulnerability reporting ({@code DELETE /repos/{owner}/{repo}/private-vulnerability-reporting}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void disablePrivateVulnerabilityReporting(final String owner, final String repo) throws IOException {
        requireFlavor("repos/disable-private-vulnerability-reporting", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(CHECK_PRIVATE_VULNERABILITY_REPORTING, owner, repo));
    }

    /**
     * List tags ({@code GET /repos/{owner}/{repo}/tags}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepositoryTag> listTags(final String owner, final String repo) throws IOException {
        return listTags(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List tags ({@code GET /repos/{owner}/{repo}/tags}).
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
    public GitHubPage<GitHubRepositoryTag> listTags(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_TAGS, Map.of(), request, REPOSITORY_TAG_SPEC, owner, repo);
    }

    /**
     * List teams ({@code GET /repos/{owner}/{repo}/teams}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeam> listTeams(final String owner, final String repo) throws IOException {
        return listTeams(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List teams ({@code GET /repos/{owner}/{repo}/teams}).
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
    public GitHubPage<GitHubTeam> listTeams(final String owner, final String repo, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_TEAMS, Map.of(), request, TEAM_SPEC, owner, repo);
    }

    /**
     * Get all topics ({@code GET /repos/{owner}/{repo}/topics}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<String> getAllTopics(final String owner, final String repo) throws IOException {
        return getAllTopics(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * Get all topics ({@code GET /repos/{owner}/{repo}/topics}).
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
    public GitHubPage<String> getAllTopics(final String owner, final String repo, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(GET_ALL_TOPICS, Map.of(), request, REPOSITORY_TOPICS_SPEC, owner, repo);
    }

    /**
     * Replace all topics ({@code PUT /repos/{owner}/{repo}/topics}).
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
    public GitHubRepositoryTopics replaceAllTopics(
            final String owner, final String repo, final GitHubReplaceAllTopicsPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GET_ALL_TOPICS, owner, repo), payload), GitHubRepositoryTopics.class);
    }

    /**
     * Transfer ({@code POST /repos/{owner}/{repo}/transfer}).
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
    public GitHubMinimalRepository transfer(
            final String owner, final String repo, final GitHubTransferRepositoryPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(TRANSFER, owner, repo), payload), GitHubMinimalRepository.class);
    }

    /**
     * Check vulnerability alerts ({@code GET /repos/{owner}/{repo}/vulnerability-alerts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public boolean checkVulnerabilityAlerts(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.exists(get(CHECK_VULNERABILITY_ALERTS, owner, repo));
    }

    /**
     * Enable vulnerability alerts ({@code PUT /repos/{owner}/{repo}/vulnerability-alerts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void enableVulnerabilityAlerts(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(put(CHECK_VULNERABILITY_ALERTS, owner, repo));
    }

    /**
     * Disable vulnerability alerts ({@code DELETE /repos/{owner}/{repo}/vulnerability-alerts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void disableVulnerabilityAlerts(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(CHECK_VULNERABILITY_ALERTS, owner, repo));
    }

    /**
     * Create using template ({@code POST /repos/{template_owner}/{template_repo}/generate}).
     *
     * @param templateOwner the template owner
     * @param templateRepo the template repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code templateOwner} or {@code templateRepo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubFullRepository createUsingTemplate(
            final String templateOwner,
            final String templateRepo,
            final GitHubCreateRepositoryUsingTemplatePayload payload)
            throws IOException {
        requireNotBlank(templateOwner, "templateOwner");
        requireNotBlank(templateRepo, "templateRepo");
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_USING_TEMPLATE, templateOwner, templateRepo), payload),
                GitHubFullRepository.class);
    }

    /**
     * List public ({@code GET /repositories}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listPublic() throws IOException {
        return listPublic(GitHubListPublicRepositoriesFilter.empty(), GitHubPageRequest.bySince());
    }

    /**
     * List public ({@code GET /repositories}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listPublic(final GitHubPageRequest request) throws IOException {
        return listPublic(GitHubListPublicRepositoriesFilter.empty(), request);
    }

    /**
     * List public ({@code GET /repositories}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listPublic(final GitHubListPublicRepositoriesFilter filter)
            throws IOException {
        return listPublic(filter, GitHubPageRequest.bySince());
    }

    /**
     * List public ({@code GET /repositories}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listPublic(
            final GitHubListPublicRepositoriesFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_PUBLIC, filter.toQueryParameters(), request, MINIMAL_REPOSITORY_SINCE_UNSIZED_SPEC);
    }

    /**
     * List for authenticated user ({@code GET /user/repos}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listForAuthenticatedUser() throws IOException {
        return listForAuthenticatedUser(
                GitHubListRepositoriesForAuthenticatedUserFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for authenticated user ({@code GET /user/repos}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listForAuthenticatedUser(final GitHubPageRequest request) throws IOException {
        return listForAuthenticatedUser(GitHubListRepositoriesForAuthenticatedUserFilter.empty(), request);
    }

    /**
     * List for authenticated user ({@code GET /user/repos}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listForAuthenticatedUser(
            final GitHubListRepositoriesForAuthenticatedUserFilter filter) throws IOException {
        return listForAuthenticatedUser(filter, GitHubPageRequest.byPage());
    }

    /**
     * List for authenticated user ({@code GET /user/repos}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listForAuthenticatedUser(
            final GitHubListRepositoriesForAuthenticatedUserFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_FOR_AUTHENTICATED_USER, filter.toQueryParameters(), request, REPOSITORY_SPEC);
    }

    /**
     * Create for authenticated user ({@code POST /user/repos}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubFullRepository createForAuthenticatedUser(
            final GitHubCreateRepositoryForAuthenticatedUserPayload payload) throws IOException {
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_FOR_AUTHENTICATED_USER), payload), GitHubFullRepository.class);
    }

    /**
     * List for user ({@code GET /users/{username}/repos}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listForUser(final String username) throws IOException {
        return listForUser(username, GitHubListRepositoriesForUserFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for user ({@code GET /users/{username}/repos}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listForUser(final String username, final GitHubPageRequest request)
            throws IOException {
        return listForUser(username, GitHubListRepositoriesForUserFilter.empty(), request);
    }

    /**
     * List for user ({@code GET /users/{username}/repos}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listForUser(
            final String username, final GitHubListRepositoriesForUserFilter filter) throws IOException {
        return listForUser(username, filter, GitHubPageRequest.byPage());
    }

    /**
     * List for user ({@code GET /users/{username}/repos}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listForUser(
            final String username, final GitHubListRepositoriesForUserFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, "username");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_FOR_USER, filter.toQueryParameters(), request, MINIMAL_REPOSITORY_SPEC, username);
    }

    /**
     * List cache info ({@code GET /repos/{owner}/{repo}/replicas/caches}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubListCacheInfoItem> listCacheInfo(final String owner, final String repo) throws IOException {
        return listCacheInfo(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List cache info ({@code GET /repos/{owner}/{repo}/replicas/caches}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubListCacheInfoItem> listCacheInfo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireFlavor("repos/list-cache-info", GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_CACHE_INFO, Map.of(), request, LIST_CACHE_INFO_ITEM_SPEC, owner, repo);
    }
}
