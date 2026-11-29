package io.github.piotr_janczukowicz.github.api.organizations;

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
class GitHubOrganizationsWebhooksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsWebhooksApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsWebhooksApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsWebhooksApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsWebhooksApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listWebhooks_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/hooks",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubOrgHook.class, "org-hook.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/hooks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubOrgHook.class, "org-hook.json") + "]"));

        final List<GitHubOrgHook> items = call(api -> api.listWebhooks("org").all());

        assertThat(items)
                .containsExactly(OrganizationsCatalogFixtures.orgHook(), OrganizationsCatalogFixtures.orgHook());
        HTTP.verifyRequested(GET, "/orgs/org/hooks", 2);
    }

    @Test
    void createWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/hooks",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubOrgHook.class, "org-hook.json")));

        final GitHubOrgHook result =
                call(api -> api.createWebhook("org", OrganizationsCatalogFixtures.createOrgWebhookPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.orgHook());
        HTTP.verifyRequested(POST, "/orgs/org/hooks");
        HTTP.verifyBody(
                POST,
                "/orgs/org/hooks",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createOrgWebhookPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/hooks", "Content-Type", "application/json");
    }

    @Test
    void createWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/hooks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsWebhooksApi, Object> request =
                api -> api.createWebhook("org", OrganizationsCatalogFixtures.createOrgWebhookPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/hooks");
    }

    @Test
    void getWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/hooks/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubOrgHook.class, "org-hook.json")));

        final Optional<GitHubOrgHook> result = call(api -> api.getWebhook("org", 3_000_000_000L));

        assertThat(result).contains(OrganizationsCatalogFixtures.orgHook());
        HTTP.verifyRequested(GET, "/orgs/org/hooks/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/hooks/3000000000");
    }

    @Test
    void getWebhook_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/hooks/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubOrgHook> result = call(api -> api.getWebhook("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/hooks/3000000000");
    }

    @Test
    void updateWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/hooks/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubOrgHook.class, "org-hook.json")));

        final GitHubOrgHook result = call(api ->
                api.updateWebhook("org", 3_000_000_000L, OrganizationsCatalogFixtures.updateOrgWebhookPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.orgHook());
        HTTP.verifyRequested(PATCH, "/orgs/org/hooks/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/hooks/3000000000",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.updateOrgWebhookPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/hooks/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/hooks/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsWebhooksApi, Object> request =
                api -> api.updateWebhook("org", 3_000_000_000L, OrganizationsCatalogFixtures.updateOrgWebhookPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/hooks/3000000000");
    }

    @Test
    void updateWebhookWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/hooks/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubOrgHook.class, "org-hook.json")));

        final GitHubOrgHook result = call(api -> api.updateWebhook("org", 3_000_000_000L));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.orgHook());
        HTTP.verifyRequested(PATCH, "/orgs/org/hooks/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/orgs/org/hooks/3000000000");
    }

    @Test
    void updateWebhookWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/hooks/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsWebhooksApi, Object> request =
                api -> api.updateWebhook("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/hooks/3000000000");
    }

    @Test
    void deleteWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/hooks/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteWebhook("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/hooks/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/hooks/3000000000");
    }

    @Test
    void deleteWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/hooks/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsWebhooksApi> request = api -> api.deleteWebhook("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/hooks/3000000000");
    }

    @Test
    void getWebhookConfigForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/hooks/3000000000/config",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final Optional<GitHubWebhookConfig> result = call(api -> api.getWebhookConfigForOrg("org", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.webhookConfig());
        HTTP.verifyRequested(GET, "/orgs/org/hooks/3000000000/config");
        HTTP.verifyAbsentBody(GET, "/orgs/org/hooks/3000000000/config");
    }

    @Test
    void getWebhookConfigForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/hooks/3000000000/config", GitHubApiStubSupport.notFound());

        final Optional<GitHubWebhookConfig> result = call(api -> api.getWebhookConfigForOrg("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/hooks/3000000000/config");
    }

    @Test
    void updateWebhookConfigForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/hooks/3000000000/config",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final GitHubWebhookConfig result = call(api -> api.updateWebhookConfigForOrg(
                "org", 3_000_000_000L, CommonCatalogFixtures.updateWebhookConfigForRepoPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.webhookConfig());
        HTTP.verifyRequested(PATCH, "/orgs/org/hooks/3000000000/config");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/hooks/3000000000/config",
                GitHubApiStubSupport.json(CommonCatalogFixtures.updateWebhookConfigForRepoPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/hooks/3000000000/config", "Content-Type", "application/json");
    }

    @Test
    void updateWebhookConfigForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/hooks/3000000000/config", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsWebhooksApi, Object> request = api -> api.updateWebhookConfigForOrg(
                "org", 3_000_000_000L, CommonCatalogFixtures.updateWebhookConfigForRepoPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/hooks/3000000000/config");
    }

    @Test
    void updateWebhookConfigForOrgWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/hooks/3000000000/config",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final GitHubWebhookConfig result = call(api -> api.updateWebhookConfigForOrg("org", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.webhookConfig());
        HTTP.verifyRequested(PATCH, "/orgs/org/hooks/3000000000/config");
        HTTP.verifyAbsentBody(PATCH, "/orgs/org/hooks/3000000000/config");
    }

    @Test
    void updateWebhookConfigForOrgWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/hooks/3000000000/config", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsWebhooksApi, Object> request =
                api -> api.updateWebhookConfigForOrg("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/hooks/3000000000/config");
    }

    @Test
    void listWebhookDeliveries_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/hooks/3000000000/deliveries",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/hooks/3000000000/deliveries?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]"));

        final List<GitHubHookDeliveryItem> items =
                call(api -> api.listWebhookDeliveries("org", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.hookDeliveryItem(), CommonCatalogFixtures.hookDeliveryItem());
        HTTP.verifyRequested(GET, "/orgs/org/hooks/3000000000/deliveries", 2);
    }

    @Test
    void getWebhookDelivery_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/hooks/3000000000/deliveries/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubHookDelivery.class, "hook-delivery.json")));

        final Optional<GitHubHookDelivery> result =
                call(api -> api.getWebhookDelivery("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.hookDelivery());
        HTTP.verifyRequested(GET, "/orgs/org/hooks/3000000000/deliveries/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/hooks/3000000000/deliveries/3000000000");
    }

    @Test
    void getWebhookDelivery_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/hooks/3000000000/deliveries/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubHookDelivery> result =
                call(api -> api.getWebhookDelivery("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/hooks/3000000000/deliveries/3000000000");
    }

    @Test
    void redeliverWebhookDelivery_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/hooks/3000000000/deliveries/3000000000/attempts", GitHubApiStubSupport.noContent());

        run(api -> api.redeliverWebhookDelivery("org", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(POST, "/orgs/org/hooks/3000000000/deliveries/3000000000/attempts");
        HTTP.verifyAbsentBody(POST, "/orgs/org/hooks/3000000000/deliveries/3000000000/attempts");
    }

    @Test
    void redeliverWebhookDelivery_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/hooks/3000000000/deliveries/3000000000/attempts", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsWebhooksApi> request =
                api -> api.redeliverWebhookDelivery("org", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/hooks/3000000000/deliveries/3000000000/attempts");
    }

    @Test
    void pingWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/hooks/3000000000/pings", GitHubApiStubSupport.noContent());

        run(api -> api.pingWebhook("org", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/orgs/org/hooks/3000000000/pings");
        HTTP.verifyAbsentBody(POST, "/orgs/org/hooks/3000000000/pings");
    }

    @Test
    void pingWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/hooks/3000000000/pings", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsWebhooksApi> request = api -> api.pingWebhook("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/hooks/3000000000/pings");
    }
}
