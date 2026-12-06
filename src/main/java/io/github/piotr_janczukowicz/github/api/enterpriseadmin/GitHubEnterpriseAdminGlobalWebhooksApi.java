package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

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
import java.util.Map;
import java.util.Optional;

public final class GitHubEnterpriseAdminGlobalWebhooksApi extends GitHubResourceApi {
    private static final PathTemplate LIST_GLOBAL_WEBHOOKS = PathTemplate.of("/admin/hooks");
    private static final PathTemplate GET_GLOBAL_WEBHOOK = PathTemplate.of("/admin/hooks/{hook_id}");
    private static final PathTemplate PING_GLOBAL_WEBHOOK = PathTemplate.of("/admin/hooks/{hook_id}/pings");
    private static final JsonType<List<GitHubGlobalHook>> GLOBAL_HOOK_LIST_TYPE =
            JsonTypes.listOf(GitHubGlobalHook.class);
    private static final GitHubListSpec<GitHubGlobalHook> GLOBAL_HOOK_SPEC =
            GitHubListSpec.pages(GLOBAL_HOOK_LIST_TYPE);

    public GitHubEnterpriseAdminGlobalWebhooksApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List global webhooks ({@code GET /admin/hooks}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubGlobalHook> listGlobalWebhooks() throws IOException {
        return listGlobalWebhooks(GitHubPageRequest.byPage());
    }

    /**
     * List global webhooks ({@code GET /admin/hooks}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubGlobalHook> listGlobalWebhooks(final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-admin/list-global-webhooks", GitHubFlavor.GHES);
        requireNonNull(request, "request");
        return list(LIST_GLOBAL_WEBHOOKS, Map.of(), request, GLOBAL_HOOK_SPEC);
    }

    /**
     * Create global webhook ({@code POST /admin/hooks}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubGlobalHook createGlobalWebhook(final GitHubCreateGlobalWebhookPayload payload) throws IOException {
        requireFlavor("enterprise-admin/create-global-webhook", GitHubFlavor.GHES);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_GLOBAL_WEBHOOKS), payload), GitHubGlobalHook.class);
    }

    /**
     * Get global webhook ({@code GET /admin/hooks/{hook_id}}).
     *
     * @param hookId the hook id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public Optional<GitHubGlobalHook> getGlobalWebhook(final long hookId) throws IOException {
        requireFlavor("enterprise-admin/get-global-webhook", GitHubFlavor.GHES);
        return caller.find(get(GET_GLOBAL_WEBHOOK, hookId), GitHubGlobalHook.class);
    }

    /**
     * Update global webhook ({@code PATCH /admin/hooks/{hook_id}}).
     *
     * @param hookId the hook id
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubGlobalHookWithoutSecret updateGlobalWebhook(
            final long hookId, final GitHubUpdateGlobalWebhookPayload payload) throws IOException {
        requireFlavor("enterprise-admin/update-global-webhook", GitHubFlavor.GHES);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_GLOBAL_WEBHOOK, hookId), payload), GitHubGlobalHookWithoutSecret.class);
    }

    /**
     * Delete global webhook ({@code DELETE /admin/hooks/{hook_id}}).
     *
     * @param hookId the hook id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void deleteGlobalWebhook(final long hookId) throws IOException {
        requireFlavor("enterprise-admin/delete-global-webhook", GitHubFlavor.GHES);
        caller.send(delete(GET_GLOBAL_WEBHOOK, hookId));
    }

    /**
     * Ping global webhook ({@code POST /admin/hooks/{hook_id}/pings}).
     *
     * @param hookId the hook id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void pingGlobalWebhook(final long hookId) throws IOException {
        requireFlavor("enterprise-admin/ping-global-webhook", GitHubFlavor.GHES);
        caller.send(post(PING_GLOBAL_WEBHOOK, hookId));
    }
}
