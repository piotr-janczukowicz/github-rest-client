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
class GitHubEnterpriseAdminRepoPreReceiveHooksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminRepoPreReceiveHooksApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminRepoPreReceiveHooksApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listPreReceiveHooksForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/pre-receive-hooks",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")
                                + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/pre-receive-hooks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")
                        + "]"));

        final List<GitHubRepositoryPreReceiveHook> items =
                call(api -> api.listPreReceiveHooksForRepo("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook(),
                        EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pre-receive-hooks", 2);
    }

    @Test
    void getPreReceiveHookForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")));

        final Optional<GitHubRepositoryPreReceiveHook> result =
                call(api -> api.getPreReceiveHookForRepo("owner", "repo", "pre_receive_hook_id"));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void getPreReceiveHookForRepo_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubRepositoryPreReceiveHook> result =
                call(api -> api.getPreReceiveHookForRepo("owner", "repo", "pre_receive_hook_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void updatePreReceiveHookEnforcementForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")));

        final GitHubRepositoryPreReceiveHook result = call(api -> api.updatePreReceiveHookEnforcementForRepo(
                "owner",
                "repo",
                "pre_receive_hook_id",
                EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForRepoPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.json(
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForRepoPayload()));
        HTTP.verifyHeader(
                PATCH, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id", "Content-Type", "application/json");
    }

    @Test
    void updatePreReceiveHookEnforcementForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminRepoPreReceiveHooksApi, Object> request =
                api -> api.updatePreReceiveHookEnforcementForRepo(
                        "owner",
                        "repo",
                        "pre_receive_hook_id",
                        EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForRepoPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void updatePreReceiveHookEnforcementForRepoWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")));

        final GitHubRepositoryPreReceiveHook result =
                call(api -> api.updatePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void updatePreReceiveHookEnforcementForRepoWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminRepoPreReceiveHooksApi, Object> request =
                api -> api.updatePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void removePreReceiveHookEnforcementForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRepositoryPreReceiveHook.class, "repository-pre-receive-hook.json")));

        final GitHubRepositoryPreReceiveHook result =
                call(api -> api.removePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
    }

    @Test
    void removePreReceiveHookEnforcementForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminRepoPreReceiveHooksApi, Object> request =
                api -> api.removePreReceiveHookEnforcementForRepo("owner", "repo", "pre_receive_hook_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pre-receive-hooks/pre_receive_hook_id");
    }
}
