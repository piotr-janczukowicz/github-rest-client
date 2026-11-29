package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubHookDelivery;
import io.github.piotr_janczukowicz.github.api.common.GitHubHookDeliveryItem;
import io.github.piotr_janczukowicz.github.api.common.GitHubListWebhookDeliveriesFilter;
import io.github.piotr_janczukowicz.github.api.common.GitHubUpdateWebhookConfigForRepoPayload;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfig;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubRepositoriesWebhooksApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_WEBHOOKS = PathTemplate.of("/repos/{owner}/{repo}/hooks");
    private static final PathTemplate GET_WEBHOOK = PathTemplate.of("/repos/{owner}/{repo}/hooks/{hook_id}");
    private static final PathTemplate GET_WEBHOOK_CONFIG_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/hooks/{hook_id}/config");
    private static final PathTemplate LIST_WEBHOOK_DELIVERIES =
            PathTemplate.of("/repos/{owner}/{repo}/hooks/{hook_id}/deliveries");
    private static final PathTemplate GET_WEBHOOK_DELIVERY =
            PathTemplate.of("/repos/{owner}/{repo}/hooks/{hook_id}/deliveries/{delivery_id}");
    private static final PathTemplate REDELIVER_WEBHOOK_DELIVERY =
            PathTemplate.of("/repos/{owner}/{repo}/hooks/{hook_id}/deliveries/{delivery_id}/attempts");
    private static final PathTemplate PING_WEBHOOK = PathTemplate.of("/repos/{owner}/{repo}/hooks/{hook_id}/pings");
    private static final PathTemplate TEST_PUSH_WEBHOOK =
            PathTemplate.of("/repos/{owner}/{repo}/hooks/{hook_id}/tests");
    private static final JsonType<List<GitHubHook>> HOOK_LIST_TYPE = JsonTypes.listOf(GitHubHook.class);
    private static final JsonType<List<GitHubHookDeliveryItem>> HOOK_DELIVERY_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitHubHookDeliveryItem.class);
    private static final GitHubListSpec<GitHubHook> HOOK_SPEC = GitHubListSpec.pages(HOOK_LIST_TYPE);
    private static final GitHubListSpec<GitHubHookDeliveryItem> HOOK_DELIVERY_ITEM_DELIVERY_CURSOR_SPEC =
            GitHubListSpec.array(GitHubPageRequestKindValidators.DELIVERY_CURSOR, HOOK_DELIVERY_ITEM_LIST_TYPE);

    public GitHubRepositoriesWebhooksApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List webhooks ({@code GET /repos/{owner}/{repo}/hooks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHook> listWebhooks(final String owner, final String repo) throws IOException {
        return listWebhooks(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List webhooks ({@code GET /repos/{owner}/{repo}/hooks}).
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
    public GitHubPage<GitHubHook> listWebhooks(final String owner, final String repo, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(LIST_WEBHOOKS, Map.of(), request, HOOK_SPEC, owner, repo);
    }

    /**
     * Create webhook ({@code POST /repos/{owner}/{repo}/hooks}).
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
    public GitHubHook createWebhook(final String owner, final String repo, final GitHubCreateWebhookPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_WEBHOOKS, owner, repo), payload), GitHubHook.class);
    }

    /**
     * Create webhook ({@code POST /repos/{owner}/{repo}/hooks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubHook createWebhook(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(post(LIST_WEBHOOKS, owner, repo), GitHubHook.class);
    }

    /**
     * Get webhook ({@code GET /repos/{owner}/{repo}/hooks/{hook_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubHook> getWebhook(final String owner, final String repo, final long hookId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_WEBHOOK, owner, repo, hookId), GitHubHook.class);
    }

    /**
     * Update webhook ({@code PATCH /repos/{owner}/{repo}/hooks/{hook_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubHook updateWebhook(
            final String owner, final String repo, final long hookId, final GitHubUpdateWebhookPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_WEBHOOK, owner, repo, hookId), payload), GitHubHook.class);
    }

    /**
     * Delete webhook ({@code DELETE /repos/{owner}/{repo}/hooks/{hook_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteWebhook(final String owner, final String repo, final long hookId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_WEBHOOK, owner, repo, hookId));
    }

    /**
     * Get webhook config for repo ({@code GET /repos/{owner}/{repo}/hooks/{hook_id}/config}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubWebhookConfig> getWebhookConfigForRepo(
            final String owner, final String repo, final long hookId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_WEBHOOK_CONFIG_FOR_REPO, owner, repo, hookId), GitHubWebhookConfig.class);
    }

    /**
     * Update webhook config for repo ({@code PATCH /repos/{owner}/{repo}/hooks/{hook_id}/config}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubWebhookConfig updateWebhookConfigForRepo(
            final String owner,
            final String repo,
            final long hookId,
            final GitHubUpdateWebhookConfigForRepoPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_WEBHOOK_CONFIG_FOR_REPO, owner, repo, hookId), payload),
                GitHubWebhookConfig.class);
    }

    /**
     * Update webhook config for repo ({@code PATCH /repos/{owner}/{repo}/hooks/{hook_id}/config}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubWebhookConfig updateWebhookConfigForRepo(final String owner, final String repo, final long hookId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(patch(GET_WEBHOOK_CONFIG_FOR_REPO, owner, repo, hookId), GitHubWebhookConfig.class);
    }

    /**
     * List webhook deliveries ({@code GET /repos/{owner}/{repo}/hooks/{hook_id}/deliveries}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHookDeliveryItem> listWebhookDeliveries(
            final String owner, final String repo, final long hookId) throws IOException {
        return listWebhookDeliveries(
                owner, repo, hookId, GitHubListWebhookDeliveriesFilter.empty(), GitHubPageRequest.byDeliveryCursor());
    }

    /**
     * List webhook deliveries ({@code GET /repos/{owner}/{repo}/hooks/{hook_id}/deliveries}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHookDeliveryItem> listWebhookDeliveries(
            final String owner, final String repo, final long hookId, final GitHubPageRequest request)
            throws IOException {
        return listWebhookDeliveries(owner, repo, hookId, GitHubListWebhookDeliveriesFilter.empty(), request);
    }

    /**
     * List webhook deliveries ({@code GET /repos/{owner}/{repo}/hooks/{hook_id}/deliveries}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHookDeliveryItem> listWebhookDeliveries(
            final String owner, final String repo, final long hookId, final GitHubListWebhookDeliveriesFilter filter)
            throws IOException {
        return listWebhookDeliveries(owner, repo, hookId, filter, GitHubPageRequest.byDeliveryCursor());
    }

    /**
     * List webhook deliveries ({@code GET /repos/{owner}/{repo}/hooks/{hook_id}/deliveries}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHookDeliveryItem> listWebhookDeliveries(
            final String owner,
            final String repo,
            final long hookId,
            final GitHubListWebhookDeliveriesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(
                LIST_WEBHOOK_DELIVERIES,
                filter.toQueryParameters(),
                request,
                HOOK_DELIVERY_ITEM_DELIVERY_CURSOR_SPEC,
                owner,
                repo,
                hookId);
    }

    /**
     * Get webhook delivery ({@code GET /repos/{owner}/{repo}/hooks/{hook_id}/deliveries/{delivery_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @param deliveryId the delivery_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubHookDelivery> getWebhookDelivery(
            final String owner, final String repo, final long hookId, final long deliveryId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_WEBHOOK_DELIVERY, owner, repo, hookId, deliveryId), GitHubHookDelivery.class);
    }

    /**
     * Redeliver webhook delivery ({@code POST
     * /repos/{owner}/{repo}/hooks/{hook_id}/deliveries/{delivery_id}/attempts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @param deliveryId the delivery_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void redeliverWebhookDelivery(
            final String owner, final String repo, final long hookId, final long deliveryId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(post(REDELIVER_WEBHOOK_DELIVERY, owner, repo, hookId, deliveryId));
    }

    /**
     * Ping webhook ({@code POST /repos/{owner}/{repo}/hooks/{hook_id}/pings}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void pingWebhook(final String owner, final String repo, final long hookId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(post(PING_WEBHOOK, owner, repo, hookId));
    }

    /**
     * Test push webhook ({@code POST /repos/{owner}/{repo}/hooks/{hook_id}/tests}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param hookId the hook_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void testPushWebhook(final String owner, final String repo, final long hookId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(post(TEST_PUSH_WEBHOOK, owner, repo, hookId));
    }
}
