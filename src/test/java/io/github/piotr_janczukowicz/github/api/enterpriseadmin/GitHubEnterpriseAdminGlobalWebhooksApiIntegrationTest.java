package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
class GitHubEnterpriseAdminGlobalWebhooksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminGlobalWebhooksApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminGlobalWebhooksApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminGlobalWebhooksApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listGlobalWebhooks_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/admin/hooks",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubGlobalHook.class, "global-hook.json") + "]")
                        .header("Link", "<" + base + "/admin/hooks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubGlobalHook.class, "global-hook.json") + "]"));

        final List<GitHubGlobalHook> items =
                call(api -> api.listGlobalWebhooks().all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.globalHook(), EnterpriseAdminCatalogFixtures.globalHook());
        HTTP.verifyRequested(GET, "/admin/hooks", 2);
    }

    @Test
    void createGlobalWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/admin/hooks",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGlobalHook.class, "global-hook.json")));

        final GitHubGlobalHook result =
                call(api -> api.createGlobalWebhook(EnterpriseAdminCatalogFixtures.createGlobalWebhookPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.globalHook());
        HTTP.verifyRequested(POST, "/admin/hooks");
        HTTP.verifyBody(
                POST,
                "/admin/hooks",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.createGlobalWebhookPayload()));
        HTTP.verifyHeader(POST, "/admin/hooks", "Content-Type", "application/json");
    }

    @Test
    void createGlobalWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/admin/hooks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminGlobalWebhooksApi, Object> request =
                api -> api.createGlobalWebhook(EnterpriseAdminCatalogFixtures.createGlobalWebhookPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/admin/hooks");
    }

    @Test
    void getGlobalWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/admin/hooks/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGlobalHook.class, "global-hook.json")));

        final Optional<GitHubGlobalHook> result = call(api -> api.getGlobalWebhook(3_000_000_000L));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.globalHook());
        HTTP.verifyRequested(GET, "/admin/hooks/3000000000");
        HTTP.verifyAbsentBody(GET, "/admin/hooks/3000000000");
    }

    @Test
    void getGlobalWebhook_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/admin/hooks/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubGlobalHook> result = call(api -> api.getGlobalWebhook(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/admin/hooks/3000000000");
    }

    @Test
    void updateGlobalWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/admin/hooks/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubGlobalHookWithoutSecret.class, "global-hook-without-secret.json")));

        final GitHubGlobalHookWithoutSecret result = call(api ->
                api.updateGlobalWebhook(3_000_000_000L, EnterpriseAdminCatalogFixtures.updateGlobalWebhookPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.globalHookWithoutSecret());
        HTTP.verifyRequested(PATCH, "/admin/hooks/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/admin/hooks/3000000000",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateGlobalWebhookPayload()));
        HTTP.verifyHeader(PATCH, "/admin/hooks/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateGlobalWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/admin/hooks/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminGlobalWebhooksApi, Object> request = api ->
                api.updateGlobalWebhook(3_000_000_000L, EnterpriseAdminCatalogFixtures.updateGlobalWebhookPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/admin/hooks/3000000000");
    }

    @Test
    void deleteGlobalWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/admin/hooks/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteGlobalWebhook(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/admin/hooks/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/admin/hooks/3000000000");
    }

    @Test
    void deleteGlobalWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/admin/hooks/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminGlobalWebhooksApi> request =
                api -> api.deleteGlobalWebhook(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/admin/hooks/3000000000");
    }

    @Test
    void pingGlobalWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/admin/hooks/3000000000/pings", GitHubApiStubSupport.noContent());

        run(api -> api.pingGlobalWebhook(3_000_000_000L));

        HTTP.verifyRequested(POST, "/admin/hooks/3000000000/pings");
        HTTP.verifyAbsentBody(POST, "/admin/hooks/3000000000/pings");
    }

    @Test
    void pingGlobalWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/admin/hooks/3000000000/pings", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminGlobalWebhooksApi> request = api -> api.pingGlobalWebhook(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/admin/hooks/3000000000/pings");
    }
}
