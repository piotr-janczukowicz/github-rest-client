package io.github.piotr_janczukowicz.github.api.privateregistries;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubPrivateRegistriesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubPrivateRegistriesApi api() {
        return new GitHubPrivateRegistriesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubPrivateRegistriesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listOrgPrivateRegistries_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrgPrivateRegistryConfigurationsPage.class,
                                "org-private-registry-configurations-page.json")));

        final GitHubPage<GitHubOrgPrivateRegistryConfiguration> page = api().listOrgPrivateRegistries("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfigurationsPage()
                            .configurations());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/private-registries");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listOrgPrivateRegistries_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrgPrivateRegistryConfigurationsPage.class,
                                "org-private-registry-configurations-page.json")));

        final GitHubPage<GitHubOrgPrivateRegistryConfiguration> page =
                api().listOrgPrivateRegistries("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfigurationsPage()
                            .configurations());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/private-registries");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listOrgPrivateRegistries_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPrivateRegistriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgPrivateRegistries("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgPrivateRegistries_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPrivateRegistriesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listOrgPrivateRegistries("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgPrivateRegistries_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPrivateRegistriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgPrivateRegistries(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrgPrivateRegistry_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories.class,
                                "org-private-registry-configuration-with-selected-repositories.json")));

        final GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories result = api().createOrgPrivateRegistry(
                        "org", PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(
                            PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfigurationWithSelectedRepositories());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/private-registries");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"registry_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrgPrivateRegistry_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOrgPrivateRegistry(
                        "org", PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrgPrivateRegistry_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPrivateRegistriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createOrgPrivateRegistry("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrgPrivateRegistry_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPrivateRegistriesApi api = api();
        final GitHubCreateOrgPrivateRegistryPayload payload =
                PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload();

        final Throwable thrown = catchThrowable(() -> api.createOrgPrivateRegistry(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgPublicKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPrivateRegistriesPublicKey.class, "private-registries-public-key.json")));

        final GitHubPrivateRegistriesPublicKey result = api().getOrgPublicKey("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PrivateRegistriesCatalogFixtures.privateRegistriesPublicKey());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/private-registries/public-key");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrgPublicKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getOrgPublicKey("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrgPublicKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPrivateRegistriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgPublicKey(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgPrivateRegistry_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrgPrivateRegistryConfiguration.class,
                                "org-private-registry-configuration.json")));

        final Optional<GitHubOrgPrivateRegistryConfiguration> result =
                api().getOrgPrivateRegistry("org", "secret_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PrivateRegistriesCatalogFixtures.orgPrivateRegistryConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/private-registries/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrgPrivateRegistry_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubOrgPrivateRegistryConfiguration> result =
                api().getOrgPrivateRegistry("org", "secret_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrgPrivateRegistry_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPrivateRegistriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgPrivateRegistry(value, "secret_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateOrgPrivateRegistry_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateOrgPrivateRegistry(
                        "org", "secret_name", PrivateRegistriesCatalogFixtures.updateOrgPrivateRegistryPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/private-registries/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"registry_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateOrgPrivateRegistry_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateOrgPrivateRegistry(
                        "org", "secret_name", PrivateRegistriesCatalogFixtures.updateOrgPrivateRegistryPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateOrgPrivateRegistry_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPrivateRegistriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateOrgPrivateRegistry("org", "secret_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateOrgPrivateRegistry_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPrivateRegistriesApi api = api();
        final GitHubUpdateOrgPrivateRegistryPayload payload =
                PrivateRegistriesCatalogFixtures.updateOrgPrivateRegistryPayload();

        final Throwable thrown = catchThrowable(() -> api.updateOrgPrivateRegistry(value, "secret_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteOrgPrivateRegistry_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteOrgPrivateRegistry("org", "secret_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/private-registries/secret_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteOrgPrivateRegistry_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteOrgPrivateRegistry("org", "secret_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteOrgPrivateRegistry_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPrivateRegistriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteOrgPrivateRegistry(value, "secret_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
