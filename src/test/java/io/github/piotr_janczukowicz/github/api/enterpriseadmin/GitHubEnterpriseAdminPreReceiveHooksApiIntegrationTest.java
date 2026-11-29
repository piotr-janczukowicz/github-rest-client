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
class GitHubEnterpriseAdminPreReceiveHooksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminPreReceiveHooksApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminPreReceiveHooksApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminPreReceiveHooksApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listPreReceiveHooks_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/admin/pre-receive-hooks",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json") + "]")
                        .header("Link", "<" + base + "/admin/pre-receive-hooks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json") + "]"));

        final List<GitHubPreReceiveHook> items =
                call(api -> api.listPreReceiveHooks().all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.preReceiveHook(),
                        EnterpriseAdminCatalogFixtures.preReceiveHook());
        HTTP.verifyRequested(GET, "/admin/pre-receive-hooks", 2);
    }

    @Test
    void createPreReceiveHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/admin/pre-receive-hooks",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json")));

        final GitHubPreReceiveHook result =
                call(api -> api.createPreReceiveHook(EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveHook());
        HTTP.verifyRequested(POST, "/admin/pre-receive-hooks");
        HTTP.verifyBody(
                POST,
                "/admin/pre-receive-hooks",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload()));
        HTTP.verifyHeader(POST, "/admin/pre-receive-hooks", "Content-Type", "application/json");
    }

    @Test
    void createPreReceiveHook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/admin/pre-receive-hooks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminPreReceiveHooksApi, Object> request =
                api -> api.createPreReceiveHook(EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/admin/pre-receive-hooks");
    }

    @Test
    void getPreReceiveHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/admin/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json")));

        final Optional<GitHubPreReceiveHook> result = call(api -> api.getPreReceiveHook("pre_receive_hook_id"));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.preReceiveHook());
        HTTP.verifyRequested(GET, "/admin/pre-receive-hooks/pre_receive_hook_id");
        HTTP.verifyAbsentBody(GET, "/admin/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void getPreReceiveHook_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/admin/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubPreReceiveHook> result = call(api -> api.getPreReceiveHook("pre_receive_hook_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/admin/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void updatePreReceiveHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/admin/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json")));

        final GitHubPreReceiveHook result = call(api -> api.updatePreReceiveHook(
                "pre_receive_hook_id", EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveHook());
        HTTP.verifyRequested(PATCH, "/admin/pre-receive-hooks/pre_receive_hook_id");
        HTTP.verifyBody(
                PATCH,
                "/admin/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload()));
        HTTP.verifyHeader(PATCH, "/admin/pre-receive-hooks/pre_receive_hook_id", "Content-Type", "application/json");
    }

    @Test
    void updatePreReceiveHook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/admin/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminPreReceiveHooksApi, Object> request = api -> api.updatePreReceiveHook(
                "pre_receive_hook_id", EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/admin/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void updatePreReceiveHookWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/admin/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPreReceiveHook.class, "pre-receive-hook.json")));

        final GitHubPreReceiveHook result = call(api -> api.updatePreReceiveHook("pre_receive_hook_id"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveHook());
        HTTP.verifyRequested(PATCH, "/admin/pre-receive-hooks/pre_receive_hook_id");
        HTTP.verifyAbsentBody(PATCH, "/admin/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void updatePreReceiveHookWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/admin/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminPreReceiveHooksApi, Object> request =
                api -> api.updatePreReceiveHook("pre_receive_hook_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/admin/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void deletePreReceiveHook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/admin/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.noContent());

        run(api -> api.deletePreReceiveHook("pre_receive_hook_id"));

        HTTP.verifyRequested(DELETE, "/admin/pre-receive-hooks/pre_receive_hook_id");
        HTTP.verifyAbsentBody(DELETE, "/admin/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void deletePreReceiveHook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/admin/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminPreReceiveHooksApi> request =
                api -> api.deletePreReceiveHook("pre_receive_hook_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/admin/pre-receive-hooks/pre_receive_hook_id");
    }
}
