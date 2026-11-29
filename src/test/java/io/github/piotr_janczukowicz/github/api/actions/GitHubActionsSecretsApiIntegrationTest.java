package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsPublicKey;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsSecret;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationActionsSecret;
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
class GitHubActionsSecretsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsSecretsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsSecretsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsSecretsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsSecretsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOrgSecrets_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/secrets",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubOrganizationActionsSecrets.class, "organization-actions-secrets.json"))
                        .header("Link", "<" + base + "/orgs/org/actions/secrets?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationActionsSecrets.class, "organization-actions-secrets.json")));

        final List<GitHubOrganizationActionsSecret> items =
                call(api -> api.listOrgSecrets("org").all());

        final List<GitHubOrganizationActionsSecret> once =
                ActionsCatalogFixtures.organizationActionsSecrets().secrets();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/secrets", 2);
    }

    @Test
    void getOrgPublicKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/secrets/public-key",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsPublicKey.class, "actions-public-key.json")));

        final GitHubActionsPublicKey result = call(api -> api.getOrgPublicKey("org"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.actionsPublicKey());
        HTTP.verifyRequested(GET, "/orgs/org/actions/secrets/public-key");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/secrets/public-key");
    }

    @Test
    void getOrgPublicKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/secrets/public-key", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSecretsApi, Object> request = api -> api.getOrgPublicKey("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/secrets/public-key");
    }

    @Test
    void getOrgSecret_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/secrets/secret_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationActionsSecret.class, "organization-actions-secret.json")));

        final Optional<GitHubOrganizationActionsSecret> result = call(api -> api.getOrgSecret("org", "secret_name"));

        assertThat(result).contains(CommonCatalogFixtures.organizationActionsSecret());
        HTTP.verifyRequested(GET, "/orgs/org/actions/secrets/secret_name");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/secrets/secret_name");
    }

    @Test
    void getOrgSecret_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/actions/secrets/secret_name", GitHubApiStubSupport.notFound());

        final Optional<GitHubOrganizationActionsSecret> result = call(api -> api.getOrgSecret("org", "secret_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/actions/secrets/secret_name");
    }

    @Test
    void createOrUpdateOrgSecret_shouldReturnCreated_whenResponseIsCreated() throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/secrets/secret_name", StubHttpServer.status(201));

        final HttpUpsertOutcome outcome = call(api -> api.createOrUpdateOrgSecret(
                "org", "secret_name", ActionsCatalogFixtures.createOrUpdateOrgSecretPayload()));

        assertThat(outcome).isEqualTo(HttpUpsertOutcome.CREATED);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/secrets/secret_name");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/secrets/secret_name",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createOrUpdateOrgSecretPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/actions/secrets/secret_name", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdateOrgSecret_shouldReturnUpdated_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/secrets/secret_name", GitHubApiStubSupport.noContent());

        final HttpUpsertOutcome outcome = call(api -> api.createOrUpdateOrgSecret(
                "org", "secret_name", ActionsCatalogFixtures.createOrUpdateOrgSecretPayload()));

        assertThat(outcome).isEqualTo(HttpUpsertOutcome.UPDATED);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/secrets/secret_name");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/secrets/secret_name",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createOrUpdateOrgSecretPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/actions/secrets/secret_name", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdateOrgSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/secrets/secret_name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSecretsApi, Object> request = api -> api.createOrUpdateOrgSecret(
                "org", "secret_name", ActionsCatalogFixtures.createOrUpdateOrgSecretPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/secrets/secret_name");
    }

    @Test
    void deleteOrgSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/actions/secrets/secret_name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteOrgSecret("org", "secret_name"));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/secrets/secret_name");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/secrets/secret_name");
    }

    @Test
    void deleteOrgSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/actions/secrets/secret_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSecretsApi> request = api -> api.deleteOrgSecret("org", "secret_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/secrets/secret_name");
    }

    @Test
    void listSelectedReposForOrgSecret_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/secrets/secret_name/repositories",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubSelectedRepositories.class, "selected-repositories.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/actions/secrets/secret_name/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubSelectedRepositories.class, "selected-repositories.json")));

        final List<GitHubMinimalRepository> items = call(
                api -> api.listSelectedReposForOrgSecret("org", "secret_name").all());

        final List<GitHubMinimalRepository> once =
                ActionsCatalogFixtures.selectedRepositories().repositories();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/secrets/secret_name/repositories", 2);
    }

    @Test
    void setSelectedReposForOrgSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/secrets/secret_name/repositories", GitHubApiStubSupport.noContent());

        run(api -> api.setSelectedReposForOrgSecret(
                "org", "secret_name", ActionsCatalogFixtures.setSelectedReposForOrgSecretPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/secrets/secret_name/repositories");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/secrets/secret_name/repositories",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setSelectedReposForOrgSecretPayload()));
        HTTP.verifyHeader(
                PUT, "/orgs/org/actions/secrets/secret_name/repositories", "Content-Type", "application/json");
    }

    @Test
    void setSelectedReposForOrgSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/secrets/secret_name/repositories", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSecretsApi> request = api -> api.setSelectedReposForOrgSecret(
                "org", "secret_name", ActionsCatalogFixtures.setSelectedReposForOrgSecretPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/secrets/secret_name/repositories");
    }

    @Test
    void addSelectedRepoToOrgSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT, "/orgs/org/actions/secrets/secret_name/repositories/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.addSelectedRepoToOrgSecret("org", "secret_name", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/secrets/secret_name/repositories/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/actions/secrets/secret_name/repositories/3000000000");
    }

    @Test
    void addSelectedRepoToOrgSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/orgs/org/actions/secrets/secret_name/repositories/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSecretsApi> request =
                api -> api.addSelectedRepoToOrgSecret("org", "secret_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/secrets/secret_name/repositories/3000000000");
    }

    @Test
    void removeSelectedRepoFromOrgSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/secrets/secret_name/repositories/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.removeSelectedRepoFromOrgSecret("org", "secret_name", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/secrets/secret_name/repositories/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/secrets/secret_name/repositories/3000000000");
    }

    @Test
    void removeSelectedRepoFromOrgSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/secrets/secret_name/repositories/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSecretsApi> request =
                api -> api.removeSelectedRepoFromOrgSecret("org", "secret_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/secrets/secret_name/repositories/3000000000");
    }

    @Test
    void listRepoOrganizationSecrets_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/organization-secrets",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsSecrets.class, "actions-secrets.json"))
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/actions/organization-secrets?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsSecrets.class, "actions-secrets.json")));

        final List<GitHubActionsSecret> items =
                call(api -> api.listRepoOrganizationSecrets("owner", "repo").all());

        final List<GitHubActionsSecret> once =
                ActionsCatalogFixtures.actionsSecrets().secrets();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/organization-secrets", 2);
    }

    @Test
    void listRepoSecrets_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/secrets",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsSecrets.class, "actions-secrets.json"))
                        .header("Link", "<" + base + "/repos/owner/repo/actions/secrets?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsSecrets.class, "actions-secrets.json")));

        final List<GitHubActionsSecret> items =
                call(api -> api.listRepoSecrets("owner", "repo").all());

        final List<GitHubActionsSecret> once =
                ActionsCatalogFixtures.actionsSecrets().secrets();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/secrets", 2);
    }

    @Test
    void getRepoPublicKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/secrets/public-key",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsPublicKey.class, "actions-public-key.json")));

        final GitHubActionsPublicKey result = call(api -> api.getRepoPublicKey("owner", "repo"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.actionsPublicKey());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/secrets/public-key");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/secrets/public-key");
    }

    @Test
    void getRepoPublicKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/actions/secrets/public-key", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSecretsApi, Object> request = api -> api.getRepoPublicKey("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/secrets/public-key");
    }

    @Test
    void getRepoSecret_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/secrets/secret_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsSecret.class, "actions-secret.json")));

        final Optional<GitHubActionsSecret> result = call(api -> api.getRepoSecret("owner", "repo", "secret_name"));

        assertThat(result).contains(CommonCatalogFixtures.actionsSecret());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/secrets/secret_name");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/secrets/secret_name");
    }

    @Test
    void getRepoSecret_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/actions/secrets/secret_name", GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsSecret> result = call(api -> api.getRepoSecret("owner", "repo", "secret_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/secrets/secret_name");
    }

    @Test
    void createOrUpdateRepoSecret_shouldReturnCreated_whenResponseIsCreated() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/actions/secrets/secret_name", StubHttpServer.status(201));

        final HttpUpsertOutcome outcome = call(api -> api.createOrUpdateRepoSecret(
                "owner", "repo", "secret_name", ActionsCatalogFixtures.createOrUpdateRepoSecretPayload()));

        assertThat(outcome).isEqualTo(HttpUpsertOutcome.CREATED);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/secrets/secret_name");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/secrets/secret_name",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createOrUpdateRepoSecretPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/actions/secrets/secret_name", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdateRepoSecret_shouldReturnUpdated_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/actions/secrets/secret_name", GitHubApiStubSupport.noContent());

        final HttpUpsertOutcome outcome = call(api -> api.createOrUpdateRepoSecret(
                "owner", "repo", "secret_name", ActionsCatalogFixtures.createOrUpdateRepoSecretPayload()));

        assertThat(outcome).isEqualTo(HttpUpsertOutcome.UPDATED);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/secrets/secret_name");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/secrets/secret_name",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createOrUpdateRepoSecretPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/actions/secrets/secret_name", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdateRepoSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/secrets/secret_name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSecretsApi, Object> request = api -> api.createOrUpdateRepoSecret(
                "owner", "repo", "secret_name", ActionsCatalogFixtures.createOrUpdateRepoSecretPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/secrets/secret_name");
    }

    @Test
    void deleteRepoSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/secrets/secret_name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteRepoSecret("owner", "repo", "secret_name"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/secrets/secret_name");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/actions/secrets/secret_name");
    }

    @Test
    void deleteRepoSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/secrets/secret_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSecretsApi> request = api -> api.deleteRepoSecret("owner", "repo", "secret_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/secrets/secret_name");
    }

    @Test
    void listEnvironmentSecrets_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/secrets",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsSecrets.class, "actions-secrets.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/environments/environment_name/secrets?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsSecrets.class, "actions-secrets.json")));

        final List<GitHubActionsSecret> items = call(api ->
                api.listEnvironmentSecrets("owner", "repo", "environment_name").all());

        final List<GitHubActionsSecret> once =
                ActionsCatalogFixtures.actionsSecrets().secrets();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name/secrets", 2);
    }

    @Test
    void getEnvironmentPublicKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/secrets/public-key",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsPublicKey.class, "actions-public-key.json")));

        final GitHubActionsPublicKey result =
                call(api -> api.getEnvironmentPublicKey("owner", "repo", "environment_name"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.actionsPublicKey());
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name/secrets/public-key");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/environments/environment_name/secrets/public-key");
    }

    @Test
    void getEnvironmentPublicKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/secrets/public-key",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSecretsApi, Object> request =
                api -> api.getEnvironmentPublicKey("owner", "repo", "environment_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name/secrets/public-key");
    }

    @Test
    void getEnvironmentSecret_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/secrets/secret_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsSecret.class, "actions-secret.json")));

        final Optional<GitHubActionsSecret> result =
                call(api -> api.getEnvironmentSecret("owner", "repo", "environment_name", "secret_name"));

        assertThat(result).contains(CommonCatalogFixtures.actionsSecret());
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name/secrets/secret_name");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/environments/environment_name/secrets/secret_name");
    }

    @Test
    void getEnvironmentSecret_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/secrets/secret_name",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsSecret> result =
                call(api -> api.getEnvironmentSecret("owner", "repo", "environment_name", "secret_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name/secrets/secret_name");
    }

    @Test
    void createOrUpdateEnvironmentSecret_shouldReturnCreated_whenResponseIsCreated() throws Exception {
        HTTP.stub(
                PUT, "/repos/owner/repo/environments/environment_name/secrets/secret_name", StubHttpServer.status(201));

        final HttpUpsertOutcome outcome = call(api -> api.createOrUpdateEnvironmentSecret(
                "owner",
                "repo",
                "environment_name",
                "secret_name",
                ActionsCatalogFixtures.createOrUpdateEnvironmentSecretPayload()));

        assertThat(outcome).isEqualTo(HttpUpsertOutcome.CREATED);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/environments/environment_name/secrets/secret_name");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/environments/environment_name/secrets/secret_name",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createOrUpdateEnvironmentSecretPayload()));
        HTTP.verifyHeader(
                PUT,
                "/repos/owner/repo/environments/environment_name/secrets/secret_name",
                "Content-Type",
                "application/json");
    }

    @Test
    void createOrUpdateEnvironmentSecret_shouldReturnUpdated_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/environments/environment_name/secrets/secret_name",
                GitHubApiStubSupport.noContent());

        final HttpUpsertOutcome outcome = call(api -> api.createOrUpdateEnvironmentSecret(
                "owner",
                "repo",
                "environment_name",
                "secret_name",
                ActionsCatalogFixtures.createOrUpdateEnvironmentSecretPayload()));

        assertThat(outcome).isEqualTo(HttpUpsertOutcome.UPDATED);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/environments/environment_name/secrets/secret_name");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/environments/environment_name/secrets/secret_name",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createOrUpdateEnvironmentSecretPayload()));
        HTTP.verifyHeader(
                PUT,
                "/repos/owner/repo/environments/environment_name/secrets/secret_name",
                "Content-Type",
                "application/json");
    }

    @Test
    void createOrUpdateEnvironmentSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/environments/environment_name/secrets/secret_name",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSecretsApi, Object> request = api -> api.createOrUpdateEnvironmentSecret(
                "owner",
                "repo",
                "environment_name",
                "secret_name",
                ActionsCatalogFixtures.createOrUpdateEnvironmentSecretPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/environments/environment_name/secrets/secret_name");
    }

    @Test
    void deleteEnvironmentSecret_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/environments/environment_name/secrets/secret_name",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteEnvironmentSecret("owner", "repo", "environment_name", "secret_name"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/environments/environment_name/secrets/secret_name");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/environments/environment_name/secrets/secret_name");
    }

    @Test
    void deleteEnvironmentSecret_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/environments/environment_name/secrets/secret_name",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSecretsApi> request =
                api -> api.deleteEnvironmentSecret("owner", "repo", "environment_name", "secret_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/environments/environment_name/secrets/secret_name");
    }
}
