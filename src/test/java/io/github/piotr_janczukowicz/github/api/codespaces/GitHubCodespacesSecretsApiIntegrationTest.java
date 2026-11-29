package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.http.HttpUpsertOutcome;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCodespacesSecretsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCodespacesSecretsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCodespacesSecretsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCodespacesSecretsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCodespacesSecretsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listSecretsForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/codespaces/secrets",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubCodespacesSecretsPage.class, "codespaces-secrets-page.json"))
                        .header("Link", "<" + base + "/user/codespaces/secrets?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodespacesSecretsPage.class, "codespaces-secrets-page.json")));

        final List<GitHubCodespacesSecret> items =
                call(api -> api.listSecretsForAuthenticatedUser().all());

        final List<GitHubCodespacesSecret> once =
                CodespacesCatalogFixtures.codespacesSecretsPage().secrets();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/user/codespaces/secrets", 2);
    }

    @Test
    void getPublicKeyForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/codespaces/secrets/public-key",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodespacesUserPublicKey.class, "codespaces-user-public-key.json")));

        final GitHubCodespacesUserPublicKey result = call(GitHubCodespacesSecretsApi::getPublicKeyForAuthenticatedUser);

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespacesUserPublicKey());
        HTTP.verifyRequested(GET, "/user/codespaces/secrets/public-key");
        HTTP.verifyAbsentBody(GET, "/user/codespaces/secrets/public-key");
    }

    @Test
    void getPublicKeyForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/user/codespaces/secrets/public-key", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespacesSecretsApi, Object> request =
                GitHubCodespacesSecretsApi::getPublicKeyForAuthenticatedUser;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/user/codespaces/secrets/public-key");
    }

    @Test
    void getSecretForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/codespaces/secrets/secret_name",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodespacesSecret.class, "codespaces-secret.json")));

        final Optional<GitHubCodespacesSecret> result = call(api -> api.getSecretForAuthenticatedUser("secret_name"));

        assertThat(result).contains(CodespacesCatalogFixtures.codespacesSecret());
        HTTP.verifyRequested(GET, "/user/codespaces/secrets/secret_name");
        HTTP.verifyAbsentBody(GET, "/user/codespaces/secrets/secret_name");
    }

    @Test
    void getSecretForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/user/codespaces/secrets/secret_name", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodespacesSecret> result = call(api -> api.getSecretForAuthenticatedUser("secret_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/user/codespaces/secrets/secret_name");
    }

    @Test
    void createOrUpdateSecretForAuthenticatedUser_shouldReturnCreated_whenResponseIsCreated() throws Exception {
        HTTP.stub(PUT, "/user/codespaces/secrets/secret_name", StubHttpServer.status(201));

        final HttpUpsertOutcome outcome = call(api -> api.createOrUpdateSecretForAuthenticatedUser(
                "secret_name", CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload()));

        assertThat(outcome).isEqualTo(HttpUpsertOutcome.CREATED);
        HTTP.verifyRequested(PUT, "/user/codespaces/secrets/secret_name");
        HTTP.verifyBody(
                PUT,
                "/user/codespaces/secrets/secret_name",
                GitHubApiStubSupport.json(CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload()));
        HTTP.verifyHeader(PUT, "/user/codespaces/secrets/secret_name", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdateSecretForAuthenticatedUser_shouldReturnUpdated_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/user/codespaces/secrets/secret_name", GitHubApiStubSupport.noContent());

        final HttpUpsertOutcome outcome = call(api -> api.createOrUpdateSecretForAuthenticatedUser(
                "secret_name", CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload()));

        assertThat(outcome).isEqualTo(HttpUpsertOutcome.UPDATED);
        HTTP.verifyRequested(PUT, "/user/codespaces/secrets/secret_name");
        HTTP.verifyBody(
                PUT,
                "/user/codespaces/secrets/secret_name",
                GitHubApiStubSupport.json(CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload()));
        HTTP.verifyHeader(PUT, "/user/codespaces/secrets/secret_name", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdateSecretForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/user/codespaces/secrets/secret_name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespacesSecretsApi, Object> request =
                api -> api.createOrUpdateSecretForAuthenticatedUser(
                        "secret_name", CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/user/codespaces/secrets/secret_name");
    }

    @Test
    void deleteSecretForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/codespaces/secrets/secret_name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteSecretForAuthenticatedUser("secret_name"));

        HTTP.verifyRequested(DELETE, "/user/codespaces/secrets/secret_name");
        HTTP.verifyAbsentBody(DELETE, "/user/codespaces/secrets/secret_name");
    }

    @Test
    void deleteSecretForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/codespaces/secrets/secret_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespacesSecretsApi> request =
                api -> api.deleteSecretForAuthenticatedUser("secret_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/codespaces/secrets/secret_name");
    }

    @Test
    void listRepositoriesForSecretForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/codespaces/secrets/secret_name/repositories",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodespacesSelectedRepositoriesPage.class, "codespaces-selected-repositories-page.json")));

        final GitHubCodespacesSelectedRepositoriesPage result =
                call(api -> api.listRepositoriesForSecretForAuthenticatedUser("secret_name"));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespacesSelectedRepositoriesPage());
        HTTP.verifyRequested(GET, "/user/codespaces/secrets/secret_name/repositories");
        HTTP.verifyAbsentBody(GET, "/user/codespaces/secrets/secret_name/repositories");
    }

    @Test
    void listRepositoriesForSecretForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/user/codespaces/secrets/secret_name/repositories", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespacesSecretsApi, Object> request =
                api -> api.listRepositoriesForSecretForAuthenticatedUser("secret_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/user/codespaces/secrets/secret_name/repositories");
    }

    @Test
    void setRepositoriesForSecretForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/user/codespaces/secrets/secret_name/repositories", GitHubApiStubSupport.noContent());

        run(api -> api.setRepositoriesForSecretForAuthenticatedUser(
                "secret_name", CodespacesCatalogFixtures.setRepositoriesForSecretForAuthenticatedUserPayload()));

        HTTP.verifyRequested(PUT, "/user/codespaces/secrets/secret_name/repositories");
        HTTP.verifyBody(
                PUT,
                "/user/codespaces/secrets/secret_name/repositories",
                GitHubApiStubSupport.json(
                        CodespacesCatalogFixtures.setRepositoriesForSecretForAuthenticatedUserPayload()));
        HTTP.verifyHeader(PUT, "/user/codespaces/secrets/secret_name/repositories", "Content-Type", "application/json");
    }

    @Test
    void setRepositoriesForSecretForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/user/codespaces/secrets/secret_name/repositories", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespacesSecretsApi> request = api -> api.setRepositoriesForSecretForAuthenticatedUser(
                "secret_name", CodespacesCatalogFixtures.setRepositoriesForSecretForAuthenticatedUserPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/user/codespaces/secrets/secret_name/repositories");
    }

    @Test
    void addRepositoryForSecretForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT, "/user/codespaces/secrets/secret_name/repositories/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.addRepositoryForSecretForAuthenticatedUser("secret_name", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/user/codespaces/secrets/secret_name/repositories/3000000000");
        HTTP.verifyAbsentBody(PUT, "/user/codespaces/secrets/secret_name/repositories/3000000000");
    }

    @Test
    void addRepositoryForSecretForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/user/codespaces/secrets/secret_name/repositories/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespacesSecretsApi> request =
                api -> api.addRepositoryForSecretForAuthenticatedUser("secret_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/user/codespaces/secrets/secret_name/repositories/3000000000");
    }

    @Test
    void removeRepositoryForSecretForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/user/codespaces/secrets/secret_name/repositories/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.removeRepositoryForSecretForAuthenticatedUser("secret_name", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/user/codespaces/secrets/secret_name/repositories/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/user/codespaces/secrets/secret_name/repositories/3000000000");
    }

    @Test
    void removeRepositoryForSecretForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/user/codespaces/secrets/secret_name/repositories/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespacesSecretsApi> request =
                api -> api.removeRepositoryForSecretForAuthenticatedUser("secret_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/codespaces/secrets/secret_name/repositories/3000000000");
    }
}
