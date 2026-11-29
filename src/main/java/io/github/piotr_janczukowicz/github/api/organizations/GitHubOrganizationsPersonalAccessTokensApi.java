package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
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

public final class GitHubOrganizationsPersonalAccessTokensApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_PAT_GRANT_REQUESTS =
            PathTemplate.of("/orgs/{org}/personal-access-token-requests");
    private static final PathTemplate REVIEW_PAT_GRANT_REQUEST =
            PathTemplate.of("/orgs/{org}/personal-access-token-requests/{pat_request_id}");
    private static final PathTemplate LIST_PAT_GRANT_REQUEST_REPOSITORIES =
            PathTemplate.of("/orgs/{org}/personal-access-token-requests/{pat_request_id}/repositories");
    private static final PathTemplate LIST_PAT_GRANTS = PathTemplate.of("/orgs/{org}/personal-access-tokens");
    private static final PathTemplate UPDATE_PAT_ACCESS =
            PathTemplate.of("/orgs/{org}/personal-access-tokens/{pat_id}");
    private static final PathTemplate LIST_PAT_GRANT_REPOSITORIES =
            PathTemplate.of("/orgs/{org}/personal-access-tokens/{pat_id}/repositories");
    private static final JsonType<List<GitHubOrganizationPatGrantRequest>> ORGANIZATION_PAT_GRANT_REQUEST_LIST_TYPE =
            JsonTypes.listOf(GitHubOrganizationPatGrantRequest.class);
    private static final JsonType<List<GitHubMinimalRepository>> MINIMAL_REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitHubMinimalRepository.class);
    private static final JsonType<List<GitHubOrganizationPatGrant>> ORGANIZATION_PAT_GRANT_LIST_TYPE =
            JsonTypes.listOf(GitHubOrganizationPatGrant.class);
    private static final GitHubListSpec<GitHubOrganizationPatGrantRequest> ORGANIZATION_PAT_GRANT_REQUEST_SPEC =
            GitHubListSpec.pages(ORGANIZATION_PAT_GRANT_REQUEST_LIST_TYPE);
    private static final GitHubListSpec<GitHubMinimalRepository> MINIMAL_REPOSITORY_SPEC =
            GitHubListSpec.pages(MINIMAL_REPOSITORY_LIST_TYPE);
    private static final GitHubListSpec<GitHubOrganizationPatGrant> ORGANIZATION_PAT_GRANT_SPEC =
            GitHubListSpec.pages(ORGANIZATION_PAT_GRANT_LIST_TYPE);

    public GitHubOrganizationsPersonalAccessTokensApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List pat grant requests ({@code GET /orgs/{org}/personal-access-token-requests}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationPatGrantRequest> listPatGrantRequests(final String org) throws IOException {
        return listPatGrantRequests(
                org, GitHubOrganizationsPersonalAccessTokensFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List pat grant requests ({@code GET /orgs/{org}/personal-access-token-requests}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationPatGrantRequest> listPatGrantRequests(
            final String org, final GitHubPageRequest request) throws IOException {
        return listPatGrantRequests(org, GitHubOrganizationsPersonalAccessTokensFilter.empty(), request);
    }

    /**
     * List pat grant requests ({@code GET /orgs/{org}/personal-access-token-requests}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationPatGrantRequest> listPatGrantRequests(
            final String org, final GitHubOrganizationsPersonalAccessTokensFilter filter) throws IOException {
        return listPatGrantRequests(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List pat grant requests ({@code GET /orgs/{org}/personal-access-token-requests}).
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
    public GitHubPage<GitHubOrganizationPatGrantRequest> listPatGrantRequests(
            final String org,
            final GitHubOrganizationsPersonalAccessTokensFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return listValues(
                LIST_PAT_GRANT_REQUESTS, filter.toQueryValues(), request, ORGANIZATION_PAT_GRANT_REQUEST_SPEC, org);
    }

    /**
     * Review pat grant requests in bulk ({@code POST /orgs/{org}/personal-access-token-requests}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void reviewPatGrantRequestsInBulk(final String org, final GitHubReviewPatGrantRequestsInBulkPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(LIST_PAT_GRANT_REQUESTS, org), payload));
    }

    /**
     * Review pat grant request ({@code POST /orgs/{org}/personal-access-token-requests/{pat_request_id}}).
     *
     * @param org the org
     * @param patRequestId the pat_request_id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void reviewPatGrantRequest(
            final String org, final long patRequestId, final GitHubReviewPatGrantRequestPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(REVIEW_PAT_GRANT_REQUEST, org, patRequestId), payload));
    }

    /**
     * List pat grant request repositories ({@code GET
     * /orgs/{org}/personal-access-token-requests/{pat_request_id}/repositories}).
     *
     * @param org the org
     * @param patRequestId the pat_request_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listPatGrantRequestRepositories(
            final String org, final long patRequestId) throws IOException {
        return listPatGrantRequestRepositories(org, patRequestId, GitHubPageRequest.byPage());
    }

    /**
     * List pat grant request repositories ({@code GET
     * /orgs/{org}/personal-access-token-requests/{pat_request_id}/repositories}).
     *
     * @param org the org
     * @param patRequestId the pat_request_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listPatGrantRequestRepositories(
            final String org, final long patRequestId, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_PAT_GRANT_REQUEST_REPOSITORIES, Map.of(), request, MINIMAL_REPOSITORY_SPEC, org, patRequestId);
    }

    /**
     * List pat grants ({@code GET /orgs/{org}/personal-access-tokens}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationPatGrant> listPatGrants(final String org) throws IOException {
        return listPatGrants(org, GitHubOrganizationsPersonalAccessTokensFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List pat grants ({@code GET /orgs/{org}/personal-access-tokens}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationPatGrant> listPatGrants(final String org, final GitHubPageRequest request)
            throws IOException {
        return listPatGrants(org, GitHubOrganizationsPersonalAccessTokensFilter.empty(), request);
    }

    /**
     * List pat grants ({@code GET /orgs/{org}/personal-access-tokens}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationPatGrant> listPatGrants(
            final String org, final GitHubOrganizationsPersonalAccessTokensFilter filter) throws IOException {
        return listPatGrants(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List pat grants ({@code GET /orgs/{org}/personal-access-tokens}).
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
    public GitHubPage<GitHubOrganizationPatGrant> listPatGrants(
            final String org,
            final GitHubOrganizationsPersonalAccessTokensFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return listValues(LIST_PAT_GRANTS, filter.toQueryValues(), request, ORGANIZATION_PAT_GRANT_SPEC, org);
    }

    /**
     * Update pat accesses ({@code POST /orgs/{org}/personal-access-tokens}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void updatePatAccesses(final String org, final GitHubUpdatePatAccessesPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(LIST_PAT_GRANTS, org), payload));
    }

    /**
     * Update pat access ({@code POST /orgs/{org}/personal-access-tokens/{pat_id}}).
     *
     * @param org the org
     * @param patId the pat_id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void updatePatAccess(final String org, final long patId, final GitHubUpdatePatAccessPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(UPDATE_PAT_ACCESS, org, patId), payload));
    }

    /**
     * List pat grant repositories ({@code GET /orgs/{org}/personal-access-tokens/{pat_id}/repositories}).
     *
     * @param org the org
     * @param patId the pat_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listPatGrantRepositories(final String org, final long patId)
            throws IOException {
        return listPatGrantRepositories(org, patId, GitHubPageRequest.byPage());
    }

    /**
     * List pat grant repositories ({@code GET /orgs/{org}/personal-access-tokens/{pat_id}/repositories}).
     *
     * @param org the org
     * @param patId the pat_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listPatGrantRepositories(
            final String org, final long patId, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_PAT_GRANT_REPOSITORIES, Map.of(), request, MINIMAL_REPOSITORY_SPEC, org, patId);
    }
}
