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

public final class GitHubEnterpriseAdminPreReceiveHooksApi extends GitHubResourceApi {
    private static final String PARAM_PRERECEIVEHOOKID = "preReceiveHookId";
    private static final PathTemplate LIST_PRE_RECEIVE_HOOKS = PathTemplate.of("/admin/pre-receive-hooks");
    private static final PathTemplate GET_PRE_RECEIVE_HOOK =
            PathTemplate.of("/admin/pre-receive-hooks/{pre_receive_hook_id}");
    private static final JsonType<List<GitHubPreReceiveHook>> PRE_RECEIVE_HOOK_LIST_TYPE =
            JsonTypes.listOf(GitHubPreReceiveHook.class);
    private static final GitHubListSpec<GitHubPreReceiveHook> PRE_RECEIVE_HOOK_SPEC =
            GitHubListSpec.pages(PRE_RECEIVE_HOOK_LIST_TYPE);

    public GitHubEnterpriseAdminPreReceiveHooksApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List pre receive hooks ({@code GET /admin/pre-receive-hooks}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubPreReceiveHook> listPreReceiveHooks() throws IOException {
        return listPreReceiveHooks(GitHubListPreReceiveHooksFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List pre receive hooks ({@code GET /admin/pre-receive-hooks}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubPreReceiveHook> listPreReceiveHooks(final GitHubPageRequest request) throws IOException {
        return listPreReceiveHooks(GitHubListPreReceiveHooksFilter.empty(), request);
    }

    /**
     * List pre receive hooks ({@code GET /admin/pre-receive-hooks}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubPreReceiveHook> listPreReceiveHooks(final GitHubListPreReceiveHooksFilter filter)
            throws IOException {
        return listPreReceiveHooks(filter, GitHubPageRequest.byPage());
    }

    /**
     * List pre receive hooks ({@code GET /admin/pre-receive-hooks}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubPreReceiveHook> listPreReceiveHooks(
            final GitHubListPreReceiveHooksFilter filter, final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-admin/list-pre-receive-hooks", GitHubFlavor.GHES);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_PRE_RECEIVE_HOOKS, filter.toQueryParameters(), request, PRE_RECEIVE_HOOK_SPEC);
    }

    /**
     * Create pre receive hook ({@code POST /admin/pre-receive-hooks}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPreReceiveHook createPreReceiveHook(final GitHubCreatePreReceiveHookPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/create-pre-receive-hook", GitHubFlavor.GHES);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_PRE_RECEIVE_HOOKS), payload), GitHubPreReceiveHook.class);
    }

    /**
     * Get pre receive hook ({@code GET /admin/pre-receive-hooks/{pre_receive_hook_id}}).
     *
     * @param preReceiveHookId the pre receive hook id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code preReceiveHookId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public Optional<GitHubPreReceiveHook> getPreReceiveHook(final String preReceiveHookId) throws IOException {
        requireFlavor("enterprise-admin/get-pre-receive-hook", GitHubFlavor.GHES);
        requireNotBlank(preReceiveHookId, PARAM_PRERECEIVEHOOKID);
        return caller.find(get(GET_PRE_RECEIVE_HOOK, preReceiveHookId), GitHubPreReceiveHook.class);
    }

    /**
     * Update pre receive hook ({@code PATCH /admin/pre-receive-hooks/{pre_receive_hook_id}}).
     *
     * @param preReceiveHookId the pre receive hook id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code preReceiveHookId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPreReceiveHook updatePreReceiveHook(
            final String preReceiveHookId, final GitHubUpdatePreReceiveHookPayload payload) throws IOException {
        requireFlavor("enterprise-admin/update-pre-receive-hook", GitHubFlavor.GHES);
        requireNotBlank(preReceiveHookId, PARAM_PRERECEIVEHOOKID);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_PRE_RECEIVE_HOOK, preReceiveHookId), payload), GitHubPreReceiveHook.class);
    }

    /**
     * Update pre receive hook ({@code PATCH /admin/pre-receive-hooks/{pre_receive_hook_id}}).
     *
     * @param preReceiveHookId the pre receive hook id
     * @return the resource
     * @throws IllegalArgumentException if {@code preReceiveHookId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPreReceiveHook updatePreReceiveHook(final String preReceiveHookId) throws IOException {
        requireFlavor("enterprise-admin/update-pre-receive-hook", GitHubFlavor.GHES);
        requireNotBlank(preReceiveHookId, PARAM_PRERECEIVEHOOKID);
        return caller.fetch(patch(GET_PRE_RECEIVE_HOOK, preReceiveHookId), GitHubPreReceiveHook.class);
    }

    /**
     * Delete pre receive hook ({@code DELETE /admin/pre-receive-hooks/{pre_receive_hook_id}}).
     *
     * @param preReceiveHookId the pre receive hook id
     * @throws IllegalArgumentException if {@code preReceiveHookId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void deletePreReceiveHook(final String preReceiveHookId) throws IOException {
        requireFlavor("enterprise-admin/delete-pre-receive-hook", GitHubFlavor.GHES);
        requireNotBlank(preReceiveHookId, PARAM_PRERECEIVEHOOKID);
        caller.send(delete(GET_PRE_RECEIVE_HOOK, preReceiveHookId));
    }
}
