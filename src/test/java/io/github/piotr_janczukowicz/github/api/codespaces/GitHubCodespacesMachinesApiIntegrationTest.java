package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCodespacesMachinesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCodespacesMachinesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCodespacesMachinesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void repoMachinesForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/codespaces/machines",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodespaceMachinesPage.class, "codespace-machines-page.json")));

        final GitHubCodespaceMachinesPage result = call(api -> api.repoMachinesForAuthenticatedUser("owner", "repo"));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespaceMachinesPage());
        HTTP.verifyRequested(GET, "/repos/owner/repo/codespaces/machines");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/codespaces/machines", "location");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/codespaces/machines", "client_ip");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/codespaces/machines", "ref");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/codespaces/machines");
    }

    @Test
    void repoMachinesForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/codespaces/machines", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespacesMachinesApi, Object> request =
                api -> api.repoMachinesForAuthenticatedUser("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/codespaces/machines");
    }

    @Test
    void codespaceMachinesForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/codespaces/codespace_name/machines",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodespaceMachinesPage.class, "codespace-machines-page.json")));

        final GitHubCodespaceMachinesPage result =
                call(api -> api.codespaceMachinesForAuthenticatedUser("codespace_name"));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespaceMachinesPage());
        HTTP.verifyRequested(GET, "/user/codespaces/codespace_name/machines");
        HTTP.verifyAbsentBody(GET, "/user/codespaces/codespace_name/machines");
    }

    @Test
    void codespaceMachinesForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/user/codespaces/codespace_name/machines", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespacesMachinesApi, Object> request =
                api -> api.codespaceMachinesForAuthenticatedUser("codespace_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/user/codespaces/codespace_name/machines");
    }
}
