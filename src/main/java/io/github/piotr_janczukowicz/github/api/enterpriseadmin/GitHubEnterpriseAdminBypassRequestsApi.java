package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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

public final class GitHubEnterpriseAdminBypassRequestsApi extends GitHubResourceApi {
    private static final PathTemplate LIST_PUSH_BYPASS_REQUESTS =
            PathTemplate.of("/enterprises/{enterprise}/bypass-requests/push-rules");
    private static final JsonType<List<GitHubPushRuleBypassRequest>> PUSH_RULE_BYPASS_REQUEST_LIST_TYPE =
            JsonTypes.listOf(GitHubPushRuleBypassRequest.class);
    private static final GitHubListSpec<GitHubPushRuleBypassRequest> PUSH_RULE_BYPASS_REQUEST_SPEC =
            GitHubListSpec.pages(PUSH_RULE_BYPASS_REQUEST_LIST_TYPE);

    public GitHubEnterpriseAdminBypassRequestsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List push bypass requests ({@code GET /enterprises/{enterprise}/bypass-requests/push-rules}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubPushRuleBypassRequest> listPushBypassRequests(final String enterprise) throws IOException {
        return listPushBypassRequests(
                enterprise, GitHubListPushBypassRequestsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List push bypass requests ({@code GET /enterprises/{enterprise}/bypass-requests/push-rules}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubPushRuleBypassRequest> listPushBypassRequests(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listPushBypassRequests(enterprise, GitHubListPushBypassRequestsFilter.empty(), request);
    }

    /**
     * List push bypass requests ({@code GET /enterprises/{enterprise}/bypass-requests/push-rules}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubPushRuleBypassRequest> listPushBypassRequests(
            final String enterprise, final GitHubListPushBypassRequestsFilter filter) throws IOException {
        return listPushBypassRequests(enterprise, filter, GitHubPageRequest.byPage());
    }

    /**
     * List push bypass requests ({@code GET /enterprises/{enterprise}/bypass-requests/push-rules}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubPushRuleBypassRequest> listPushBypassRequests(
            final String enterprise, final GitHubListPushBypassRequestsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-admin/list-push-bypass-requests", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, "enterprise");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_PUSH_BYPASS_REQUESTS,
                filter.toQueryParameters(),
                request,
                PUSH_RULE_BYPASS_REQUEST_SPEC,
                enterprise);
    }
}
