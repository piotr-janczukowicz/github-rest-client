package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubPushRuleBypassRequest;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubOrganizationsBypassRequestsApi extends GitHubResourceApi {
    private static final PathTemplate LIST_PUSH_BYPASS_REQUESTS =
            PathTemplate.of("/orgs/{org}/bypass-requests/push-rules");
    private static final JsonType<List<GitHubPushRuleBypassRequest>> PUSH_RULE_BYPASS_REQUEST_LIST_TYPE =
            JsonTypes.listOf(GitHubPushRuleBypassRequest.class);
    private static final GitHubListSpec<GitHubPushRuleBypassRequest> PUSH_RULE_BYPASS_REQUEST_SPEC =
            GitHubListSpec.pages(PUSH_RULE_BYPASS_REQUEST_LIST_TYPE);

    public GitHubOrganizationsBypassRequestsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List push bypass requests ({@code GET /orgs/{org}/bypass-requests/push-rules}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubPushRuleBypassRequest> listPushBypassRequests(final String org) throws IOException {
        return listPushBypassRequests(org, GitHubListPushBypassRequestsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List push bypass requests ({@code GET /orgs/{org}/bypass-requests/push-rules}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubPushRuleBypassRequest> listPushBypassRequests(
            final String org, final GitHubPageRequest request) throws IOException {
        return listPushBypassRequests(org, GitHubListPushBypassRequestsFilter.empty(), request);
    }

    /**
     * List push bypass requests ({@code GET /orgs/{org}/bypass-requests/push-rules}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubPushRuleBypassRequest> listPushBypassRequests(
            final String org, final GitHubListPushBypassRequestsFilter filter) throws IOException {
        return listPushBypassRequests(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List push bypass requests ({@code GET /orgs/{org}/bypass-requests/push-rules}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubPushRuleBypassRequest> listPushBypassRequests(
            final String org, final GitHubListPushBypassRequestsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("orgs/list-push-bypass-requests", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, "org");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_PUSH_BYPASS_REQUESTS, filter.toQueryParameters(), request, PUSH_RULE_BYPASS_REQUEST_SPEC, org);
    }
}
