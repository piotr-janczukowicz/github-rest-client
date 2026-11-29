package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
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
class GitHubRepositoriesWebhooksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubRepositoriesWebhooksApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubRepositoriesWebhooksApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubRepositoriesWebhooksApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubRepositoriesWebhooksApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listWebhooks_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/hooks",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubHook.class, "hook.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/hooks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubHook.class, "hook.json") + "]"));

        final List<GitHubHook> items =
                call(api -> api.listWebhooks("owner", "repo").all());

        assertThat(items).containsExactly(RepositoriesCatalogFixtures.hook(), RepositoriesCatalogFixtures.hook());
        HTTP.verifyRequested(GET, "/repos/owner/repo/hooks", 2);
    }

    @Test
    void createWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/hooks",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubHook.class, "hook.json")));

        final GitHubHook result =
                call(api -> api.createWebhook("owner", "repo", RepositoriesCatalogFixtures.createWebhookPayload()));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.hook());
        HTTP.verifyRequested(POST, "/repos/owner/repo/hooks");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/hooks",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.createWebhookPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/hooks", "Content-Type", "application/json");
    }

    @Test
    void createWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/hooks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesWebhooksApi, Object> request =
                api -> api.createWebhook("owner", "repo", RepositoriesCatalogFixtures.createWebhookPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/hooks");
    }

    @Test
    void createWebhookWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/hooks",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubHook.class, "hook.json")));

        final GitHubHook result = call(api -> api.createWebhook("owner", "repo"));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.hook());
        HTTP.verifyRequested(POST, "/repos/owner/repo/hooks");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/hooks");
    }

    @Test
    void createWebhookWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/hooks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesWebhooksApi, Object> request = api -> api.createWebhook("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/hooks");
    }

    @Test
    void getWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/hooks/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubHook.class, "hook.json")));

        final Optional<GitHubHook> result = call(api -> api.getWebhook("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(RepositoriesCatalogFixtures.hook());
        HTTP.verifyRequested(GET, "/repos/owner/repo/hooks/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/hooks/3000000000");
    }

    @Test
    void getWebhook_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/hooks/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubHook> result = call(api -> api.getWebhook("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/hooks/3000000000");
    }

    @Test
    void updateWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/hooks/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubHook.class, "hook.json")));

        final GitHubHook result = call(api ->
                api.updateWebhook("owner", "repo", 3_000_000_000L, RepositoriesCatalogFixtures.updateWebhookPayload()));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.hook());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/hooks/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/hooks/3000000000",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.updateWebhookPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/hooks/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/hooks/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesWebhooksApi, Object> request = api ->
                api.updateWebhook("owner", "repo", 3_000_000_000L, RepositoriesCatalogFixtures.updateWebhookPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/hooks/3000000000");
    }

    @Test
    void deleteWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/hooks/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteWebhook("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/hooks/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/hooks/3000000000");
    }

    @Test
    void deleteWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/hooks/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoriesWebhooksApi> request =
                api -> api.deleteWebhook("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/hooks/3000000000");
    }

    @Test
    void getWebhookConfigForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/hooks/3000000000/config",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final Optional<GitHubWebhookConfig> result =
                call(api -> api.getWebhookConfigForRepo("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.webhookConfig());
        HTTP.verifyRequested(GET, "/repos/owner/repo/hooks/3000000000/config");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/hooks/3000000000/config");
    }

    @Test
    void getWebhookConfigForRepo_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/hooks/3000000000/config", GitHubApiStubSupport.notFound());

        final Optional<GitHubWebhookConfig> result =
                call(api -> api.getWebhookConfigForRepo("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/hooks/3000000000/config");
    }

    @Test
    void updateWebhookConfigForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/hooks/3000000000/config",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final GitHubWebhookConfig result = call(api -> api.updateWebhookConfigForRepo(
                "owner", "repo", 3_000_000_000L, CommonCatalogFixtures.updateWebhookConfigForRepoPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.webhookConfig());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/hooks/3000000000/config");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/hooks/3000000000/config",
                GitHubApiStubSupport.json(CommonCatalogFixtures.updateWebhookConfigForRepoPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/hooks/3000000000/config", "Content-Type", "application/json");
    }

    @Test
    void updateWebhookConfigForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/hooks/3000000000/config", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesWebhooksApi, Object> request = api -> api.updateWebhookConfigForRepo(
                "owner", "repo", 3_000_000_000L, CommonCatalogFixtures.updateWebhookConfigForRepoPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/hooks/3000000000/config");
    }

    @Test
    void updateWebhookConfigForRepoWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/hooks/3000000000/config",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final GitHubWebhookConfig result = call(api -> api.updateWebhookConfigForRepo("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.webhookConfig());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/hooks/3000000000/config");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/hooks/3000000000/config");
    }

    @Test
    void updateWebhookConfigForRepoWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/hooks/3000000000/config", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesWebhooksApi, Object> request =
                api -> api.updateWebhookConfigForRepo("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/hooks/3000000000/config");
    }

    @Test
    void listWebhookDeliveries_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/hooks/3000000000/deliveries",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/hooks/3000000000/deliveries?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]"));

        final List<GitHubHookDeliveryItem> items = call(api ->
                api.listWebhookDeliveries("owner", "repo", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.hookDeliveryItem(), CommonCatalogFixtures.hookDeliveryItem());
        HTTP.verifyRequested(GET, "/repos/owner/repo/hooks/3000000000/deliveries", 2);
    }

    @Test
    void getWebhookDelivery_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/hooks/3000000000/deliveries/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubHookDelivery.class, "hook-delivery.json")));

        final Optional<GitHubHookDelivery> result =
                call(api -> api.getWebhookDelivery("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.hookDelivery());
        HTTP.verifyRequested(GET, "/repos/owner/repo/hooks/3000000000/deliveries/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/hooks/3000000000/deliveries/3000000000");
    }

    @Test
    void getWebhookDelivery_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/hooks/3000000000/deliveries/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubHookDelivery> result =
                call(api -> api.getWebhookDelivery("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/hooks/3000000000/deliveries/3000000000");
    }

    @Test
    void redeliverWebhookDelivery_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/hooks/3000000000/deliveries/3000000000/attempts",
                GitHubApiStubSupport.noContent());

        run(api -> api.redeliverWebhookDelivery("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(POST, "/repos/owner/repo/hooks/3000000000/deliveries/3000000000/attempts");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/hooks/3000000000/deliveries/3000000000/attempts");
    }

    @Test
    void redeliverWebhookDelivery_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/hooks/3000000000/deliveries/3000000000/attempts",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoriesWebhooksApi> request =
                api -> api.redeliverWebhookDelivery("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/hooks/3000000000/deliveries/3000000000/attempts");
    }

    @Test
    void pingWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/hooks/3000000000/pings", GitHubApiStubSupport.noContent());

        run(api -> api.pingWebhook("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/repos/owner/repo/hooks/3000000000/pings");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/hooks/3000000000/pings");
    }

    @Test
    void pingWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/hooks/3000000000/pings", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoriesWebhooksApi> request =
                api -> api.pingWebhook("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/hooks/3000000000/pings");
    }

    @Test
    void testPushWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/hooks/3000000000/tests", GitHubApiStubSupport.noContent());

        run(api -> api.testPushWebhook("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/repos/owner/repo/hooks/3000000000/tests");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/hooks/3000000000/tests");
    }

    @Test
    void testPushWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/hooks/3000000000/tests", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoriesWebhooksApi> request =
                api -> api.testPushWebhook("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/hooks/3000000000/tests");
    }
}
