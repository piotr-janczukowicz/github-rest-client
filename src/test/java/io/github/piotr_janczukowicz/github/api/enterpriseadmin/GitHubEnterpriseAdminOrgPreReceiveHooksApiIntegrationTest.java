package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminOrgPreReceiveHooksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminOrgPreReceiveHooksApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminOrgPreReceiveHooksApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listPreReceiveHooksForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/pre-receive-hooks",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json")
                                        + "]")
                        .header("Link", "<" + base + "/orgs/org/pre-receive-hooks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json") + "]"));

        final List<GitHubOrgPreReceiveHook> items =
                call(api -> api.listPreReceiveHooksForOrg("org").all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.orgPreReceiveHook(),
                        EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
        HTTP.verifyRequested(GET, "/orgs/org/pre-receive-hooks", 2);
    }

    @Test
    void getPreReceiveHookForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json")));

        final Optional<GitHubOrgPreReceiveHook> result =
                call(api -> api.getPreReceiveHookForOrg("org", "pre_receive_hook_id"));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
        HTTP.verifyRequested(GET, "/orgs/org/pre-receive-hooks/pre_receive_hook_id");
        HTTP.verifyAbsentBody(GET, "/orgs/org/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void getPreReceiveHookForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubOrgPreReceiveHook> result =
                call(api -> api.getPreReceiveHookForOrg("org", "pre_receive_hook_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void updatePreReceiveHookEnforcementForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json")));

        final GitHubOrgPreReceiveHook result = call(api -> api.updatePreReceiveHookEnforcementForOrg(
                "org",
                "pre_receive_hook_id",
                EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForOrgPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
        HTTP.verifyRequested(PATCH, "/orgs/org/pre-receive-hooks/pre_receive_hook_id");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.json(
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForOrgPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/pre-receive-hooks/pre_receive_hook_id", "Content-Type", "application/json");
    }

    @Test
    void updatePreReceiveHookEnforcementForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminOrgPreReceiveHooksApi, Object> request =
                api -> api.updatePreReceiveHookEnforcementForOrg(
                        "org",
                        "pre_receive_hook_id",
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void updatePreReceiveHookEnforcementForOrgWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json")));

        final GitHubOrgPreReceiveHook result =
                call(api -> api.updatePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
        HTTP.verifyRequested(PATCH, "/orgs/org/pre-receive-hooks/pre_receive_hook_id");
        HTTP.verifyAbsentBody(PATCH, "/orgs/org/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void updatePreReceiveHookEnforcementForOrgWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminOrgPreReceiveHooksApi, Object> request =
                api -> api.updatePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void removePreReceiveHookEnforcementForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrgPreReceiveHook.class, "org-pre-receive-hook.json")));

        final GitHubOrgPreReceiveHook result =
                call(api -> api.removePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.orgPreReceiveHook());
        HTTP.verifyRequested(DELETE, "/orgs/org/pre-receive-hooks/pre_receive_hook_id");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void removePreReceiveHookEnforcementForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminOrgPreReceiveHooksApi, Object> request =
                api -> api.removePreReceiveHookEnforcementForOrg("org", "pre_receive_hook_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/pre-receive-hooks/pre_receive_hook_id");
    }
}
