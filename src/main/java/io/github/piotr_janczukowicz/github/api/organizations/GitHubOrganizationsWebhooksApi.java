package io.github.piotr_janczukowicz.github.api.organizations;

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

public final class GitHubOrganizationsWebhooksApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate LIST_WEBHOOKS = PathTemplate.of("/orgs/{org}/hooks");
    private static final PathTemplate GET_WEBHOOK = PathTemplate.of("/orgs/{org}/hooks/{hook_id}");
    private static final PathTemplate GET_WEBHOOK_CONFIG_FOR_ORG =
            PathTemplate.of("/orgs/{org}/hooks/{hook_id}/config");
    private static final PathTemplate LIST_WEBHOOK_DELIVERIES =
            PathTemplate.of("/orgs/{org}/hooks/{hook_id}/deliveries");
    private static final PathTemplate GET_WEBHOOK_DELIVERY =
            PathTemplate.of("/orgs/{org}/hooks/{hook_id}/deliveries/{delivery_id}");
    private static final PathTemplate REDELIVER_WEBHOOK_DELIVERY =
            PathTemplate.of("/orgs/{org}/hooks/{hook_id}/deliveries/{delivery_id}/attempts");
    private static final PathTemplate PING_WEBHOOK = PathTemplate.of("/orgs/{org}/hooks/{hook_id}/pings");
    private static final JsonType<List<GitHubOrgHook>> ORG_HOOK_LIST_TYPE = JsonTypes.listOf(GitHubOrgHook.class);
    private static final JsonType<List<GitHubHookDeliveryItem>> HOOK_DELIVERY_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitHubHookDeliveryItem.class);
    private static final GitHubListSpec<GitHubOrgHook> ORG_HOOK_SPEC = GitHubListSpec.pages(ORG_HOOK_LIST_TYPE);
    private static final GitHubListSpec<GitHubHookDeliveryItem> HOOK_DELIVERY_ITEM_DELIVERY_CURSOR_SPEC =
            GitHubListSpec.array(GitHubPageRequestKindValidators.DELIVERY_CURSOR, HOOK_DELIVERY_ITEM_LIST_TYPE);

    public GitHubOrganizationsWebhooksApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List webhooks ({@code GET /orgs/{org}/hooks}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgHook> listWebhooks(final String org) throws IOException {
        return listWebhooks(org, GitHubPageRequest.byPage());
    }

    /**
     * List webhooks ({@code GET /orgs/{org}/hooks}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgHook> listWebhooks(final String org, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return pageList(LIST_WEBHOOKS, Map.of(), request, ORG_HOOK_SPEC, org);
    }

    /**
     * Create webhook ({@code POST /orgs/{org}/hooks}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubOrgHook createWebhook(final String org, final GitHubCreateOrgWebhookPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_WEBHOOKS, org), payload), GitHubOrgHook.class);
    }

    /**
     * Get webhook ({@code GET /orgs/{org}/hooks/{hook_id}}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubOrgHook> getWebhook(final String org, final long hookId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_WEBHOOK, org, hookId), GitHubOrgHook.class);
    }

    /**
     * Update webhook ({@code PATCH /orgs/{org}/hooks/{hook_id}}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubOrgHook updateWebhook(final String org, final long hookId, final GitHubUpdateOrgWebhookPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_WEBHOOK, org, hookId), payload), GitHubOrgHook.class);
    }

    /**
     * Update webhook ({@code PATCH /orgs/{org}/hooks/{hook_id}}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubOrgHook updateWebhook(final String org, final long hookId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(patch(GET_WEBHOOK, org, hookId), GitHubOrgHook.class);
    }

    /**
     * Delete webhook ({@code DELETE /orgs/{org}/hooks/{hook_id}}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteWebhook(final String org, final long hookId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_WEBHOOK, org, hookId));
    }

    /**
     * Get webhook config for org ({@code GET /orgs/{org}/hooks/{hook_id}/config}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubWebhookConfig> getWebhookConfigForOrg(final String org, final long hookId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_WEBHOOK_CONFIG_FOR_ORG, org, hookId), GitHubWebhookConfig.class);
    }

    /**
     * Update webhook config for org ({@code PATCH /orgs/{org}/hooks/{hook_id}/config}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubWebhookConfig updateWebhookConfigForOrg(
            final String org, final long hookId, final GitHubUpdateWebhookConfigForRepoPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_WEBHOOK_CONFIG_FOR_ORG, org, hookId), payload), GitHubWebhookConfig.class);
    }

    /**
     * Update webhook config for org ({@code PATCH /orgs/{org}/hooks/{hook_id}/config}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubWebhookConfig updateWebhookConfigForOrg(final String org, final long hookId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(patch(GET_WEBHOOK_CONFIG_FOR_ORG, org, hookId), GitHubWebhookConfig.class);
    }

    /**
     * List webhook deliveries ({@code GET /orgs/{org}/hooks/{hook_id}/deliveries}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHookDeliveryItem> listWebhookDeliveries(final String org, final long hookId)
            throws IOException {
        return listWebhookDeliveries(
                org, hookId, GitHubListWebhookDeliveriesFilter.empty(), GitHubPageRequest.byDeliveryCursor());
    }

    /**
     * List webhook deliveries ({@code GET /orgs/{org}/hooks/{hook_id}/deliveries}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHookDeliveryItem> listWebhookDeliveries(
            final String org, final long hookId, final GitHubPageRequest request) throws IOException {
        return listWebhookDeliveries(org, hookId, GitHubListWebhookDeliveriesFilter.empty(), request);
    }

    /**
     * List webhook deliveries ({@code GET /orgs/{org}/hooks/{hook_id}/deliveries}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHookDeliveryItem> listWebhookDeliveries(
            final String org, final long hookId, final GitHubListWebhookDeliveriesFilter filter) throws IOException {
        return listWebhookDeliveries(org, hookId, filter, GitHubPageRequest.byDeliveryCursor());
    }

    /**
     * List webhook deliveries ({@code GET /orgs/{org}/hooks/{hook_id}/deliveries}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHookDeliveryItem> listWebhookDeliveries(
            final String org,
            final long hookId,
            final GitHubListWebhookDeliveriesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(
                LIST_WEBHOOK_DELIVERIES,
                filter.toQueryParameters(),
                request,
                HOOK_DELIVERY_ITEM_DELIVERY_CURSOR_SPEC,
                org,
                hookId);
    }

    /**
     * Get webhook delivery ({@code GET /orgs/{org}/hooks/{hook_id}/deliveries/{delivery_id}}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @param deliveryId the delivery_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubHookDelivery> getWebhookDelivery(final String org, final long hookId, final long deliveryId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_WEBHOOK_DELIVERY, org, hookId, deliveryId), GitHubHookDelivery.class);
    }

    /**
     * Redeliver webhook delivery ({@code POST /orgs/{org}/hooks/{hook_id}/deliveries/{delivery_id}/attempts}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @param deliveryId the delivery_id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void redeliverWebhookDelivery(final String org, final long hookId, final long deliveryId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(post(REDELIVER_WEBHOOK_DELIVERY, org, hookId, deliveryId));
    }

    /**
     * Ping webhook ({@code POST /orgs/{org}/hooks/{hook_id}/pings}).
     *
     * @param org the org
     * @param hookId the hook_id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void pingWebhook(final String org, final long hookId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(post(PING_WEBHOOK, org, hookId));
    }
}
