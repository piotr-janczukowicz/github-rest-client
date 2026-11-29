package io.github.piotr_janczukowicz.github.api.privateregistries;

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
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubPrivateRegistriesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubPrivateRegistriesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubPrivateRegistriesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubPrivateRegistriesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubPrivateRegistriesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOrgPrivateRegistries_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/private-registries",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubOrgPrivateRegistryConfigurationsPage.class,
                                "org-private-registry-configurations-page.json"))
                        .header("Link", "<" + base + "/orgs/org/private-registries?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrgPrivateRegistryConfigurationsPage.class,
                        "org-private-registry-configurations-page.json")));

        final List<GitHubOrgPrivateRegistryConfiguration> items =
                call(api -> api.listOrgPrivateRegistries("org").all());

        final List<GitHubOrgPrivateRegistryConfiguration> once =
                PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfigurationsPage()
                        .configurations();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/private-registries", 2);
    }

    @Test
    void createOrgPrivateRegistry_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/private-registries",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories.class,
                        "org-private-registry-configuration-with-selected-repositories.json")));

        final GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories result =
                call(api -> api.createOrgPrivateRegistry(
                        "org", PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload()));

        assertThat(result)
                .isEqualTo(PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfigurationWithSelectedRepositories());
        HTTP.verifyRequested(POST, "/orgs/org/private-registries");
        HTTP.verifyBody(
                POST,
                "/orgs/org/private-registries",
                GitHubApiStubSupport.json(PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/private-registries", "Content-Type", "application/json");
    }

    @Test
    void createOrgPrivateRegistry_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/private-registries", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPrivateRegistriesApi, Object> request = api ->
                api.createOrgPrivateRegistry("org", PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/private-registries");
    }

    @Test
    void getOrgPublicKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/private-registries/public-key",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPrivateRegistriesPublicKey.class, "private-registries-public-key.json")));

        final GitHubPrivateRegistriesPublicKey result = call(api -> api.getOrgPublicKey("org"));

        assertThat(result).isEqualTo(PrivateRegistriesCatalogFixtures.privateRegistriesPublicKey());
        HTTP.verifyRequested(GET, "/orgs/org/private-registries/public-key");
        HTTP.verifyAbsentBody(GET, "/orgs/org/private-registries/public-key");
    }

    @Test
    void getOrgPublicKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/private-registries/public-key", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPrivateRegistriesApi, Object> request = api -> api.getOrgPublicKey("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/private-registries/public-key");
    }

    @Test
    void getOrgPrivateRegistry_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/private-registries/secret_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrgPrivateRegistryConfiguration.class, "org-private-registry-configuration.json")));

        final Optional<GitHubOrgPrivateRegistryConfiguration> result =
                call(api -> api.getOrgPrivateRegistry("org", "secret_name"));

        assertThat(result).contains(PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfiguration());
        HTTP.verifyRequested(GET, "/orgs/org/private-registries/secret_name");
        HTTP.verifyAbsentBody(GET, "/orgs/org/private-registries/secret_name");
    }

    @Test
    void getOrgPrivateRegistry_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/private-registries/secret_name", GitHubApiStubSupport.notFound());

        final Optional<GitHubOrgPrivateRegistryConfiguration> result =
                call(api -> api.getOrgPrivateRegistry("org", "secret_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/private-registries/secret_name");
    }

    @Test
    void updateOrgPrivateRegistry_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/orgs/org/private-registries/secret_name", GitHubApiStubSupport.noContent());

        run(api -> api.updateOrgPrivateRegistry(
                "org", "secret_name", PrivateRegistriesCatalogFixtures.updateOrgPrivateRegistryPayload()));

        HTTP.verifyRequested(PATCH, "/orgs/org/private-registries/secret_name");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/private-registries/secret_name",
                GitHubApiStubSupport.json(PrivateRegistriesCatalogFixtures.updateOrgPrivateRegistryPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/private-registries/secret_name", "Content-Type", "application/json");
    }

    @Test
    void updateOrgPrivateRegistry_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/private-registries/secret_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPrivateRegistriesApi> request = api -> api.updateOrgPrivateRegistry(
                "org", "secret_name", PrivateRegistriesCatalogFixtures.updateOrgPrivateRegistryPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/private-registries/secret_name");
    }

    @Test
    void deleteOrgPrivateRegistry_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/private-registries/secret_name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteOrgPrivateRegistry("org", "secret_name"));

        HTTP.verifyRequested(DELETE, "/orgs/org/private-registries/secret_name");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/private-registries/secret_name");
    }

    @Test
    void deleteOrgPrivateRegistry_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/private-registries/secret_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPrivateRegistriesApi> request =
                api -> api.deleteOrgPrivateRegistry("org", "secret_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/private-registries/secret_name");
    }
}
