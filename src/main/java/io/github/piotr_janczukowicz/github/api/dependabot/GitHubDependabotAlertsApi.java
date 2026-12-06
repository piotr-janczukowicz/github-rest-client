package io.github.piotr_janczukowicz.github.api.dependabot;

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
import java.util.Optional;
import java.util.Set;

public final class GitHubDependabotAlertsApi extends GitHubResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_ALERTS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/dependabot/alerts");
    private static final PathTemplate LIST_ALERTS_FOR_ORG = PathTemplate.of("/orgs/{org}/dependabot/alerts");
    private static final PathTemplate LIST_ALERTS_FOR_REPO = PathTemplate.of("/repos/{owner}/{repo}/dependabot/alerts");
    private static final PathTemplate GET_ALERT =
            PathTemplate.of("/repos/{owner}/{repo}/dependabot/alerts/{alert_number}");
    private static final JsonType<List<GitHubDependabotAlertWithRepository>>
            DEPENDABOT_ALERT_WITH_REPOSITORY_LIST_TYPE = JsonTypes.listOf(GitHubDependabotAlertWithRepository.class);
    private static final JsonType<List<GitHubDependabotAlert>> DEPENDABOT_ALERT_LIST_TYPE =
            JsonTypes.listOf(GitHubDependabotAlert.class);
    private static final GitHubListSpec<GitHubDependabotAlertWithRepository>
            DEPENDABOT_ALERT_WITH_REPOSITORY_CURSOR_SPEC = GitHubListSpec.array(
                    Set.of(GitHubPageRequestKind.CURSOR), DEPENDABOT_ALERT_WITH_REPOSITORY_LIST_TYPE);
    private static final GitHubListSpec<GitHubDependabotAlert> DEPENDABOT_ALERT_CURSOR_SPEC =
            GitHubListSpec.array(Set.of(GitHubPageRequestKind.CURSOR), DEPENDABOT_ALERT_LIST_TYPE);

    public GitHubDependabotAlertsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List alerts for enterprise ({@code GET /enterprises/{enterprise}/dependabot/alerts}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDependabotAlertWithRepository> listAlertsForEnterprise(final String enterprise)
            throws IOException {
        return listAlertsForEnterprise(
                enterprise, GitHubListAlertsForEnterpriseFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for enterprise ({@code GET /enterprises/{enterprise}/dependabot/alerts}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDependabotAlertWithRepository> listAlertsForEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listAlertsForEnterprise(enterprise, GitHubListAlertsForEnterpriseFilter.empty(), request);
    }

    /**
     * List alerts for enterprise ({@code GET /enterprises/{enterprise}/dependabot/alerts}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDependabotAlertWithRepository> listAlertsForEnterprise(
            final String enterprise, final GitHubListAlertsForEnterpriseFilter filter) throws IOException {
        return listAlertsForEnterprise(enterprise, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for enterprise ({@code GET /enterprises/{enterprise}/dependabot/alerts}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDependabotAlertWithRepository> listAlertsForEnterprise(
            final String enterprise, final GitHubListAlertsForEnterpriseFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(enterprise, "enterprise");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ALERTS_FOR_ENTERPRISE,
                filter.toQueryParameters(),
                request,
                DEPENDABOT_ALERT_WITH_REPOSITORY_CURSOR_SPEC,
                enterprise);
    }

    /**
     * List alerts for org ({@code GET /orgs/{org}/dependabot/alerts}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDependabotAlertWithRepository> listAlertsForOrg(final String org) throws IOException {
        return listAlertsForOrg(org, GitHubListAlertsForOrgFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for org ({@code GET /orgs/{org}/dependabot/alerts}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDependabotAlertWithRepository> listAlertsForOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        return listAlertsForOrg(org, GitHubListAlertsForOrgFilter.empty(), request);
    }

    /**
     * List alerts for org ({@code GET /orgs/{org}/dependabot/alerts}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDependabotAlertWithRepository> listAlertsForOrg(
            final String org, final GitHubListAlertsForOrgFilter filter) throws IOException {
        return listAlertsForOrg(org, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for org ({@code GET /orgs/{org}/dependabot/alerts}).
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
    public GitHubPage<GitHubDependabotAlertWithRepository> listAlertsForOrg(
            final String org, final GitHubListAlertsForOrgFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, "org");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ALERTS_FOR_ORG,
                filter.toQueryParameters(),
                request,
                DEPENDABOT_ALERT_WITH_REPOSITORY_CURSOR_SPEC,
                org);
    }

    /**
     * List alerts for repo ({@code GET /repos/{owner}/{repo}/dependabot/alerts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDependabotAlert> listAlertsForRepo(final String owner, final String repo)
            throws IOException {
        return listAlertsForRepo(
                owner, repo, GitHubListDependabotAlertsForRepoFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for repo ({@code GET /repos/{owner}/{repo}/dependabot/alerts}).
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
    public GitHubPage<GitHubDependabotAlert> listAlertsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listAlertsForRepo(owner, repo, GitHubListDependabotAlertsForRepoFilter.empty(), request);
    }

    /**
     * List alerts for repo ({@code GET /repos/{owner}/{repo}/dependabot/alerts}).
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
    public GitHubPage<GitHubDependabotAlert> listAlertsForRepo(
            final String owner, final String repo, final GitHubListDependabotAlertsForRepoFilter filter)
            throws IOException {
        return listAlertsForRepo(owner, repo, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for repo ({@code GET /repos/{owner}/{repo}/dependabot/alerts}).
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
    public GitHubPage<GitHubDependabotAlert> listAlertsForRepo(
            final String owner,
            final String repo,
            final GitHubListDependabotAlertsForRepoFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ALERTS_FOR_REPO, filter.toQueryParameters(), request, DEPENDABOT_ALERT_CURSOR_SPEC, owner, repo);
    }

    /**
     * Get alert ({@code GET /repos/{owner}/{repo}/dependabot/alerts/{alert_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubDependabotAlert> getAlert(final String owner, final String repo, final long alertNumber)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_ALERT, owner, repo, alertNumber), GitHubDependabotAlert.class);
    }

    /**
     * Update alert ({@code PATCH /repos/{owner}/{repo}/dependabot/alerts/{alert_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubDependabotAlert updateAlert(
            final String owner, final String repo, final long alertNumber, final GitHubUpdateAlertPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_ALERT, owner, repo, alertNumber), payload), GitHubDependabotAlert.class);
    }
}
