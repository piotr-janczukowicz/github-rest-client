package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.common.GitHubHookDelivery;
import io.github.piotr_janczukowicz.github.api.common.GitHubHookDeliveryItem;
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
import java.util.Optional;

public final class GitHubAppsWebhooksApi extends GitHubResourceApi {
    private static final PathTemplate GET_WEBHOOK_CONFIG_FOR_APP = PathTemplate.of("/app/hook/config");
    private static final PathTemplate LIST_WEBHOOK_DELIVERIES = PathTemplate.of("/app/hook/deliveries");
    private static final PathTemplate GET_WEBHOOK_DELIVERY = PathTemplate.of("/app/hook/deliveries/{delivery_id}");
    private static final PathTemplate REDELIVER_WEBHOOK_DELIVERY =
            PathTemplate.of("/app/hook/deliveries/{delivery_id}/attempts");
    private static final JsonType<List<GitHubHookDeliveryItem>> HOOK_DELIVERY_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitHubHookDeliveryItem.class);
    private static final GitHubListSpec<GitHubHookDeliveryItem> HOOK_DELIVERY_ITEM_DELIVERY_CURSOR_SPEC =
            GitHubListSpec.array(GitHubPageRequestKindValidators.DELIVERY_CURSOR, HOOK_DELIVERY_ITEM_LIST_TYPE);

    public GitHubAppsWebhooksApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get webhook config for app ({@code GET /app/hook/config}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubWebhookConfig getWebhookConfigForApp() throws IOException {
        return caller.fetch(get(GET_WEBHOOK_CONFIG_FOR_APP), GitHubWebhookConfig.class);
    }

    /**
     * Update webhook config for app ({@code PATCH /app/hook/config}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubWebhookConfig updateWebhookConfigForApp(final GitHubUpdateWebhookConfigForAppPayload payload)
            throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(GET_WEBHOOK_CONFIG_FOR_APP), payload), GitHubWebhookConfig.class);
    }

    /**
     * List webhook deliveries ({@code GET /app/hook/deliveries}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHookDeliveryItem> listWebhookDeliveries() throws IOException {
        return listWebhookDeliveries(GitHubListWebhookDeliveriesFilter.empty(), GitHubPageRequest.byDeliveryCursor());
    }

    /**
     * List webhook deliveries ({@code GET /app/hook/deliveries}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHookDeliveryItem> listWebhookDeliveries(final GitHubPageRequest request)
            throws IOException {
        return listWebhookDeliveries(GitHubListWebhookDeliveriesFilter.empty(), request);
    }

    /**
     * List webhook deliveries ({@code GET /app/hook/deliveries}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHookDeliveryItem> listWebhookDeliveries(final GitHubListWebhookDeliveriesFilter filter)
            throws IOException {
        return listWebhookDeliveries(filter, GitHubPageRequest.byDeliveryCursor());
    }

    /**
     * List webhook deliveries ({@code GET /app/hook/deliveries}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubHookDeliveryItem> listWebhookDeliveries(
            final GitHubListWebhookDeliveriesFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(
                LIST_WEBHOOK_DELIVERIES, filter.toQueryParameters(), request, HOOK_DELIVERY_ITEM_DELIVERY_CURSOR_SPEC);
    }

    /**
     * Get webhook delivery ({@code GET /app/hook/deliveries/{delivery_id}}).
     *
     * @param deliveryId the delivery_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubHookDelivery> getWebhookDelivery(final long deliveryId) throws IOException {
        return caller.find(get(GET_WEBHOOK_DELIVERY, deliveryId), GitHubHookDelivery.class);
    }

    /**
     * Redeliver webhook delivery ({@code POST /app/hook/deliveries/{delivery_id}/attempts}).
     *
     * @param deliveryId the delivery_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void redeliverWebhookDelivery(final long deliveryId) throws IOException {
        caller.send(post(REDELIVER_WEBHOOK_DELIVERY, deliveryId));
    }
}
