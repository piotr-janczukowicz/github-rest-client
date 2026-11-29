package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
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
class GitHubCodespacesOrganizationSecretsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCodespacesOrganizationSecretsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCodespacesOrganizationSecretsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCodespacesOrganizationSecretsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCodespacesOrganizationSecretsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOrgSecrets_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/codespaces/secrets",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubOrgCodespacesSecretsPage.class, "org-codespaces-secrets-page.json"))
                        .header("Link", "<" + base + "/orgs/org/codespaces/secrets?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrgCodespacesSecretsPage.class, "org-codespaces-secrets-page.json")));

        final List<GitHubCodespacesOrgSecret> items =
                call(api -> api.listOrgSecrets("org").all());

        final List<GitHubCodespacesOrgSecret> once =
                CodespacesCatalogFixtures.orgCodespacesSecretsPage().secrets();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/codespaces/secrets", 2);
    }

    @Test
    void getOrgPublicKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/codespaces/secrets/public-key",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodespacesPublicKey.class, "codespaces-public-key.json")));

        final GitHubCodespacesPublicKey result = call(api -> api.getOrgPublicKey("org"));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespacesPublicKey());
        HTTP.verifyRequested(GET, "/orgs/org/codespaces/secrets/public-key");
        HTTP.verifyAbsentBody(GET, "/orgs/org/codespaces/secrets/public-key");
    }

    @Test
    void getOrgPublicKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/codespaces/secrets/public-key", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespacesOrganizationSecretsApi, Object> request = api -> api.getOrgPublicKey("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/codespaces/secrets/public-key");
    }

    @Test
    void getOrgSecret_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/codespaces/secrets/secret_name",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodespacesOrgSecret.class, "codespaces-org-secret.json")));

        final Optional<GitHubCodespacesOrgSecret> result = call(api -> api.getOrgSecret("org", "secret_name"));

        assertThat(result).contains(CodespacesCatalogFixtures.codespacesOrgSecret());
        HTTP.verifyRequested(GET, "/orgs/org/codespaces/secrets/secret_name");
        HTTP.verifyAbsentBody(GET, "/orgs/org/codespaces/secrets/secret_name");
    }

    @Test
    void getOrgSecret_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/codespaces/secrets/secret_name", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodespacesOrgSecret> result = call(api -> api.getOrgSecret("org", "secret_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/codespaces/secrets/secret_name");
    }

    @Test
    void createOrUpdateOrgSecret_shouldReturnCreated_whenResponseIsCreated() throws Exception {
        HTTP.stub(PUT, "/orgs/org/codespaces/secrets/secret_name", StubHttpServer.status(201));

        final HttpUpsertOutcome outcome = call(api -> api.createOrUpdateOrgSecret(
                "org", "secret_name", CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload()));

        assertThat(outcome).isEqualTo(HttpUpsertOutcome.CREATED);
        HTTP.verifyRequested(PUT, "/orgs/org/codespaces/secrets/secret_name");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/codespaces/secrets/secret_name",
                GitHubApiStubSupport.json(CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/codespaces/secrets/secret_name", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdateOrgSecret_shouldReturnUpdated_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/codespaces/secrets/secret_name", GitHubApiStubSupport.noContent());

        final HttpUpsertOutcome outcome = call(api -> api.createOrUpdateOrgSecret(
                "org", "secret_name", CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload()));

        assertThat(outcome).isEqualTo(HttpUpsertOutcome.UPDATED);
        HTTP.verifyRequested(PUT, "/orgs/org/codespaces/secrets/secret_name");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/codespaces/secrets/secret_name",
                GitHubApiStubSupport.json(CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/codespaces/secrets/secret_name", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdateOrgSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/codespaces/secrets/secret_name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespacesOrganizationSecretsApi, Object> request = api -> api.createOrUpdateOrgSecret(
                "org", "secret_name", CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/codespaces/secrets/secret_name");
    }

    @Test
    void deleteOrgSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/codespaces/secrets/secret_name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteOrgSecret("org", "secret_name"));

        HTTP.verifyRequested(DELETE, "/orgs/org/codespaces/secrets/secret_name");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/codespaces/secrets/secret_name");
    }

    @Test
    void deleteOrgSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/codespaces/secrets/secret_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespacesOrganizationSecretsApi> request =
                api -> api.deleteOrgSecret("org", "secret_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/codespaces/secrets/secret_name");
    }

    @Test
    void listSelectedReposForOrgSecret_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/codespaces/secrets/secret_name/repositories",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubCodespacesSelectedRepositoriesPage.class,
                                "codespaces-selected-repositories-page.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/codespaces/secrets/secret_name/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodespacesSelectedRepositoriesPage.class, "codespaces-selected-repositories-page.json")));

        final List<GitHubMinimalRepository> items = call(
                api -> api.listSelectedReposForOrgSecret("org", "secret_name").all());

        final List<GitHubMinimalRepository> once =
                CodespacesCatalogFixtures.codespacesSelectedRepositoriesPage().repositories();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/codespaces/secrets/secret_name/repositories", 2);
    }

    @Test
    void setSelectedReposForOrgSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/codespaces/secrets/secret_name/repositories", GitHubApiStubSupport.noContent());

        run(api -> api.setSelectedReposForOrgSecret(
                "org", "secret_name", CodespacesCatalogFixtures.setSelectedReposForOrgSecretPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/codespaces/secrets/secret_name/repositories");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/codespaces/secrets/secret_name/repositories",
                GitHubApiStubSupport.json(CodespacesCatalogFixtures.setSelectedReposForOrgSecretPayload()));
        HTTP.verifyHeader(
                PUT, "/orgs/org/codespaces/secrets/secret_name/repositories", "Content-Type", "application/json");
    }

    @Test
    void setSelectedReposForOrgSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/codespaces/secrets/secret_name/repositories", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespacesOrganizationSecretsApi> request = api -> api.setSelectedReposForOrgSecret(
                "org", "secret_name", CodespacesCatalogFixtures.setSelectedReposForOrgSecretPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/codespaces/secrets/secret_name/repositories");
    }

    @Test
    void addSelectedRepoToOrgSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/codespaces/secrets/secret_name/repositories/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.addSelectedRepoToOrgSecret("org", "secret_name", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/orgs/org/codespaces/secrets/secret_name/repositories/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/codespaces/secrets/secret_name/repositories/3000000000");
    }

    @Test
    void addSelectedRepoToOrgSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/orgs/org/codespaces/secrets/secret_name/repositories/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespacesOrganizationSecretsApi> request =
                api -> api.addSelectedRepoToOrgSecret("org", "secret_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/codespaces/secrets/secret_name/repositories/3000000000");
    }

    @Test
    void removeSelectedRepoFromOrgSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/codespaces/secrets/secret_name/repositories/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.removeSelectedRepoFromOrgSecret("org", "secret_name", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/codespaces/secrets/secret_name/repositories/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/codespaces/secrets/secret_name/repositories/3000000000");
    }

    @Test
    void removeSelectedRepoFromOrgSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/orgs/org/codespaces/secrets/secret_name/repositories/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespacesOrganizationSecretsApi> request =
                api -> api.removeSelectedRepoFromOrgSecret("org", "secret_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/codespaces/secrets/secret_name/repositories/3000000000");
    }
}
