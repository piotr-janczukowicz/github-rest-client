package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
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
import java.util.Optional;

public final class GitHubEnterpriseAdminOrgPreReceiveHooksApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PRERECEIVEHOOKID = "preReceiveHookId";
    private static final PathTemplate LIST_PRE_RECEIVE_HOOKS_FOR_ORG = PathTemplate.of("/orgs/{org}/pre-receive-hooks");
    private static final PathTemplate GET_PRE_RECEIVE_HOOK_FOR_ORG =
            PathTemplate.of("/orgs/{org}/pre-receive-hooks/{pre_receive_hook_id}");
    private static final JsonType<List<GitHubOrgPreReceiveHook>> ORG_PRE_RECEIVE_HOOK_LIST_TYPE =
            JsonTypes.listOf(GitHubOrgPreReceiveHook.class);
    private static final GitHubListSpec<GitHubOrgPreReceiveHook> ORG_PRE_RECEIVE_HOOK_SPEC =
            GitHubListSpec.pages(ORG_PRE_RECEIVE_HOOK_LIST_TYPE);

    public GitHubEnterpriseAdminOrgPreReceiveHooksApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List pre receive hooks for org ({@code GET /orgs/{org}/pre-receive-hooks}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubOrgPreReceiveHook> listPreReceiveHooksForOrg(final String org) throws IOException {
        return listPreReceiveHooksForOrg(
                org, GitHubListPreReceiveHooksForOrgFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List pre receive hooks for org ({@code GET /orgs/{org}/pre-receive-hooks}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubOrgPreReceiveHook> listPreReceiveHooksForOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        return listPreReceiveHooksForOrg(org, GitHubListPreReceiveHooksForOrgFilter.empty(), request);
    }

    /**
     * List pre receive hooks for org ({@code GET /orgs/{org}/pre-receive-hooks}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubOrgPreReceiveHook> listPreReceiveHooksForOrg(
            final String org, final GitHubListPreReceiveHooksForOrgFilter filter) throws IOException {
        return listPreReceiveHooksForOrg(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List pre receive hooks for org ({@code GET /orgs/{org}/pre-receive-hooks}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubOrgPreReceiveHook> listPreReceiveHooksForOrg(
            final String org, final GitHubListPreReceiveHooksForOrgFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-admin/list-pre-receive-hooks-for-org", GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_PRE_RECEIVE_HOOKS_FOR_ORG, filter.toQueryParameters(), request, ORG_PRE_RECEIVE_HOOK_SPEC, org);
    }

    /**
     * Get pre receive hook for org ({@code GET /orgs/{org}/pre-receive-hooks/{pre_receive_hook_id}}).
     *
     * @param org the org
     * @param preReceiveHookId the pre receive hook id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code preReceiveHookId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public Optional<GitHubOrgPreReceiveHook> getPreReceiveHookForOrg(final String org, final String preReceiveHookId)
            throws IOException {
        requireFlavor("enterprise-admin/get-pre-receive-hook-for-org", GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(preReceiveHookId, PARAM_PRERECEIVEHOOKID);
        return caller.find(get(GET_PRE_RECEIVE_HOOK_FOR_ORG, org, preReceiveHookId), GitHubOrgPreReceiveHook.class);
    }

    /**
     * Update pre receive hook enforcement for org ({@code PATCH /orgs/{org}/pre-receive-hooks/{pre_receive_hook_id}}).
     *
     * @param org the org
     * @param preReceiveHookId the pre receive hook id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code preReceiveHookId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubOrgPreReceiveHook updatePreReceiveHookEnforcementForOrg(
            final String org,
            final String preReceiveHookId,
            final GitHubUpdatePreReceiveHookEnforcementForOrgPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/update-pre-receive-hook-enforcement-for-org", GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(preReceiveHookId, PARAM_PRERECEIVEHOOKID);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_PRE_RECEIVE_HOOK_FOR_ORG, org, preReceiveHookId), payload),
                GitHubOrgPreReceiveHook.class);
    }

    /**
     * Update pre receive hook enforcement for org ({@code PATCH /orgs/{org}/pre-receive-hooks/{pre_receive_hook_id}}).
     *
     * @param org the org
     * @param preReceiveHookId the pre receive hook id
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code preReceiveHookId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubOrgPreReceiveHook updatePreReceiveHookEnforcementForOrg(
            final String org, final String preReceiveHookId) throws IOException {
        requireFlavor("enterprise-admin/update-pre-receive-hook-enforcement-for-org", GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(preReceiveHookId, PARAM_PRERECEIVEHOOKID);
        return caller.fetch(patch(GET_PRE_RECEIVE_HOOK_FOR_ORG, org, preReceiveHookId), GitHubOrgPreReceiveHook.class);
    }

    /**
     * Remove pre receive hook enforcement for org ({@code DELETE /orgs/{org}/pre-receive-hooks/{pre_receive_hook_id}}).
     *
     * @param org the org
     * @param preReceiveHookId the pre receive hook id
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code preReceiveHookId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubOrgPreReceiveHook removePreReceiveHookEnforcementForOrg(
            final String org, final String preReceiveHookId) throws IOException {
        requireFlavor("enterprise-admin/remove-pre-receive-hook-enforcement-for-org", GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(preReceiveHookId, PARAM_PRERECEIVEHOOKID);
        return caller.fetch(delete(GET_PRE_RECEIVE_HOOK_FOR_ORG, org, preReceiveHookId), GitHubOrgPreReceiveHook.class);
    }
}
