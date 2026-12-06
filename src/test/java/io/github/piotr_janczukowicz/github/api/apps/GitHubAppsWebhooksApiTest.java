package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubHookDelivery;
import io.github.piotr_janczukowicz.github.api.common.GitHubHookDeliveryItem;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfig;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubDeliveryCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAppsWebhooksApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubAppsWebhooksApi api() {
        return new GitHubAppsWebhooksApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubAppsWebhooksApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getWebhookConfigForApp_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final GitHubWebhookConfig result = api().getWebhookConfigForApp();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.webhookConfig());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/hook/config");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWebhookConfigForApp_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getWebhookConfigForApp());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateWebhookConfigForApp_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final GitHubWebhookConfig result =
                api().updateWebhookConfigForApp(AppsCatalogFixtures.updateWebhookConfigForAppPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.webhookConfig());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /app/hook/config");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWebhookConfigForApp_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateWebhookConfigForApp(AppsCatalogFixtures.updateWebhookConfigForAppPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateWebhookConfigForApp_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAppsWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateWebhookConfigForApp(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWebhookDeliveries_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]"));

        final GitHubPage<GitHubHookDeliveryItem> page = api().listWebhookDeliveries();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.hookDeliveryItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/hook/deliveries");
        });
    }

    @Test
    void listWebhookDeliveries_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]"));

        final GitHubPage<GitHubHookDeliveryItem> page =
                api().listWebhookDeliveries(AppsCatalogFixtures.listWebhookDeliveriesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.hookDeliveryItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/hook/deliveries");
            softly.assertThat(request.uri()).hasParameter("status", "success");
        });
    }

    @Test
    void listWebhookDeliveries_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]"));

        final GitHubPage<GitHubHookDeliveryItem> page =
                api().listWebhookDeliveries(GitHubDeliveryCursorRequest.of("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.hookDeliveryItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/hook/deliveries");
            softly.assertThat(request.uri()).hasParameter("cursor", "c");
        });
    }

    @Test
    void listWebhookDeliveries_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]"));

        final GitHubPage<GitHubHookDeliveryItem> page = api().listWebhookDeliveries(
                        AppsCatalogFixtures.listWebhookDeliveriesFilter(), GitHubDeliveryCursorRequest.of("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.hookDeliveryItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/hook/deliveries");
            softly.assertThat(request.uri()).hasParameter("cursor", "c");
            softly.assertThat(request.uri()).hasParameter("status", "success");
        });
    }

    @Test
    void listWebhookDeliveries_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAppsWebhooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listWebhookDeliveries((GitHubListWebhookDeliveriesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWebhookDeliveries_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAppsWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWebhookDeliveries((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWebhookDeliveries_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAppsWebhooksApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listWebhookDeliveries(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWebhookDelivery_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubHookDelivery.class, "hook-delivery.json")));

        final Optional<GitHubHookDelivery> result = api().getWebhookDelivery(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.hookDelivery());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/hook/deliveries/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWebhookDelivery_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubHookDelivery> result = api().getWebhookDelivery(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void redeliverWebhookDelivery_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().redeliverWebhookDelivery(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /app/hook/deliveries/3000000000/attempts");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void redeliverWebhookDelivery_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().redeliverWebhookDelivery(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }
}
