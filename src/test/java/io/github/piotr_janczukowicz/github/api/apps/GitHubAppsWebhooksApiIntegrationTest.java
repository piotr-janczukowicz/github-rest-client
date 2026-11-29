package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubHookDelivery;
import io.github.piotr_janczukowicz.github.api.common.GitHubHookDeliveryItem;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfig;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubAppsWebhooksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubAppsWebhooksApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubAppsWebhooksApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubAppsWebhooksApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubAppsWebhooksApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getWebhookConfigForApp_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/app/hook/config",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final GitHubWebhookConfig result = call(GitHubAppsWebhooksApi::getWebhookConfigForApp);

        assertThat(result).isEqualTo(CommonCatalogFixtures.webhookConfig());
        HTTP.verifyRequested(GET, "/app/hook/config");
        HTTP.verifyAbsentBody(GET, "/app/hook/config");
    }

    @Test
    void getWebhookConfigForApp_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/app/hook/config", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAppsWebhooksApi, Object> request = GitHubAppsWebhooksApi::getWebhookConfigForApp;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/app/hook/config");
    }

    @Test
    void updateWebhookConfigForApp_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/app/hook/config",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final GitHubWebhookConfig result =
                call(api -> api.updateWebhookConfigForApp(AppsCatalogFixtures.updateWebhookConfigForAppPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.webhookConfig());
        HTTP.verifyRequested(PATCH, "/app/hook/config");
        HTTP.verifyBody(
                PATCH,
                "/app/hook/config",
                GitHubApiStubSupport.json(AppsCatalogFixtures.updateWebhookConfigForAppPayload()));
        HTTP.verifyHeader(PATCH, "/app/hook/config", "Content-Type", "application/json");
    }

    @Test
    void updateWebhookConfigForApp_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/app/hook/config", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAppsWebhooksApi, Object> request =
                api -> api.updateWebhookConfigForApp(AppsCatalogFixtures.updateWebhookConfigForAppPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/app/hook/config");
    }

    @Test
    void listWebhookDeliveries_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/app/hook/deliveries",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]")
                        .header("Link", "<" + base + "/app/hook/deliveries?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]"));

        final List<GitHubHookDeliveryItem> items =
                call(api -> api.listWebhookDeliveries().all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.hookDeliveryItem(), CommonCatalogFixtures.hookDeliveryItem());
        HTTP.verifyRequested(GET, "/app/hook/deliveries", 2);
    }

    @Test
    void getWebhookDelivery_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/app/hook/deliveries/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubHookDelivery.class, "hook-delivery.json")));

        final Optional<GitHubHookDelivery> result = call(api -> api.getWebhookDelivery(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.hookDelivery());
        HTTP.verifyRequested(GET, "/app/hook/deliveries/3000000000");
        HTTP.verifyAbsentBody(GET, "/app/hook/deliveries/3000000000");
    }

    @Test
    void getWebhookDelivery_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/app/hook/deliveries/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubHookDelivery> result = call(api -> api.getWebhookDelivery(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/app/hook/deliveries/3000000000");
    }

    @Test
    void redeliverWebhookDelivery_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/app/hook/deliveries/3000000000/attempts", GitHubApiStubSupport.noContent());

        run(api -> api.redeliverWebhookDelivery(3_000_000_000L));

        HTTP.verifyRequested(POST, "/app/hook/deliveries/3000000000/attempts");
        HTTP.verifyAbsentBody(POST, "/app/hook/deliveries/3000000000/attempts");
    }

    @Test
    void redeliverWebhookDelivery_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/app/hook/deliveries/3000000000/attempts", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAppsWebhooksApi> request = api -> api.redeliverWebhookDelivery(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/app/hook/deliveries/3000000000/attempts");
    }
}
