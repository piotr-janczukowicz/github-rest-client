package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubRepositoriesLfsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitHubRepositoriesLfsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubRepositoriesLfsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void enableLfsForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/lfs", GitHubApiStubSupport.noContent());

        run(api -> api.enableLfsForRepo("owner", "repo"));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/lfs");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/lfs");
    }

    @Test
    void enableLfsForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/lfs", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoriesLfsApi> request = api -> api.enableLfsForRepo("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/lfs");
    }

    @Test
    void disableLfsForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/lfs", GitHubApiStubSupport.noContent());

        run(api -> api.disableLfsForRepo("owner", "repo"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/lfs");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/lfs");
    }

    @Test
    void disableLfsForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/lfs", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoriesLfsApi> request = api -> api.disableLfsForRepo("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/lfs");
    }
}
