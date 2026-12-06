package io.github.piotr_janczukowicz.github.api.credentials;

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
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCredentialsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitHubCredentialsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCredentialsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void revoke_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/credentials/revoke", GitHubApiStubSupport.noContent());

        run(api -> api.revoke(CredentialsCatalogFixtures.revokeCredentialsPayload()));

        HTTP.verifyRequested(POST, "/credentials/revoke");
        HTTP.verifyBody(
                POST,
                "/credentials/revoke",
                GitHubApiStubSupport.json(CredentialsCatalogFixtures.revokeCredentialsPayload()));
        HTTP.verifyHeader(POST, "/credentials/revoke", "Content-Type", "application/json");
    }

    @Test
    void revoke_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/credentials/revoke", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCredentialsApi> request =
                api -> api.revoke(CredentialsCatalogFixtures.revokeCredentialsPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/credentials/revoke");
    }
}
