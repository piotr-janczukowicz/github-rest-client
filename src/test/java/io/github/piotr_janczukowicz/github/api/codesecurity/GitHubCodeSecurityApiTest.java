package io.github.piotr_janczukowicz.github.api.codesecurity;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubCodeSecurityApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCodeSecurityApi api() {
        return new GitHubCodeSecurityApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCodeSecurityApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getConfigurationsForEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfiguration> page = api().getConfigurationsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code-security/configurations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getConfigurationsForEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfiguration> page =
                api().getConfigurationsForEnterprise("enterprise", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code-security/configurations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void getConfigurationsForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getConfigurationsForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getConfigurationsForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.getConfigurationsForEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getConfigurationsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getConfigurationsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createConfigurationForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")));

        final GitHubCodeSecurityConfiguration result = api().createConfigurationForEnterprise(
                        "enterprise", CodeSecurityCatalogFixtures.createConfigurationForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/code-security/configurations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createConfigurationForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createConfigurationForEnterprise(
                        "enterprise", CodeSecurityCatalogFixtures.createConfigurationForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createConfigurationForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createConfigurationForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createConfigurationForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubCreateConfigurationForEnterprisePayload payload =
                CodeSecurityCatalogFixtures.createConfigurationForEnterprisePayload();

        final Throwable thrown = catchThrowable(() -> api.createConfigurationForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDefaultConfigurationsForEnterprise_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityDefaultConfiguration.class,
                                        "code-security-default-configuration.json")
                                + "]"));

        final List<GitHubCodeSecurityDefaultConfiguration> result =
                api().getDefaultConfigurationsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CodeSecurityCatalogFixtures.codeSecurityDefaultConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code-security/configurations/defaults");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDefaultConfigurationsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getDefaultConfigurationsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSingleConfigurationForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")));

        final Optional<GitHubCodeSecurityConfiguration> result =
                api().getSingleConfigurationForEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code-security/configurations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSingleConfigurationForEnterprise_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeSecurityConfiguration> result =
                api().getSingleConfigurationForEnterprise("enterprise", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSingleConfigurationForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSingleConfigurationForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEnterpriseConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")));

        final GitHubCodeSecurityConfiguration result = api().updateEnterpriseConfiguration(
                        "enterprise",
                        3_000_000_000L,
                        CodeSecurityCatalogFixtures.updateEnterpriseConfigurationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/code-security/configurations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateEnterpriseConfiguration_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateEnterpriseConfiguration(
                        "enterprise",
                        3_000_000_000L,
                        CodeSecurityCatalogFixtures.updateEnterpriseConfigurationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateEnterpriseConfiguration_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateEnterpriseConfiguration("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEnterpriseConfiguration_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubUpdateEnterpriseConfigurationPayload payload =
                CodeSecurityCatalogFixtures.updateEnterpriseConfigurationPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateEnterpriseConfiguration(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteConfigurationForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteConfigurationForEnterprise("enterprise", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/code-security/configurations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteConfigurationForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteConfigurationForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteConfigurationForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteConfigurationForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void attachEnterpriseConfiguration_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().attachEnterpriseConfiguration(
                        "enterprise",
                        3_000_000_000L,
                        CodeSecurityCatalogFixtures.attachEnterpriseConfigurationPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/code-security/configurations/3000000000/attach");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"scope\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void attachEnterpriseConfiguration_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().attachEnterpriseConfiguration(
                        "enterprise",
                        3_000_000_000L,
                        CodeSecurityCatalogFixtures.attachEnterpriseConfigurationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void attachEnterpriseConfiguration_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.attachEnterpriseConfiguration("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void attachEnterpriseConfiguration_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubAttachEnterpriseConfigurationPayload payload =
                CodeSecurityCatalogFixtures.attachEnterpriseConfigurationPayload();

        final Throwable thrown =
                catchThrowable(() -> api.attachEnterpriseConfiguration(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setConfigurationAsDefaultForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSetConfigurationAsDefaultForEnterpriseResponse.class,
                                "set-configuration-as-default-for-enterprise-response.json")));

        final GitHubSetConfigurationAsDefaultForEnterpriseResponse result =
                api().setConfigurationAsDefaultForEnterprise(
                                "enterprise",
                                3_000_000_000L,
                                CodeSecurityCatalogFixtures.setConfigurationAsDefaultForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(CodeSecurityCatalogFixtures.setConfigurationAsDefaultForEnterpriseResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/code-security/configurations/3000000000/defaults");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"default_for_new_repos\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setConfigurationAsDefaultForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setConfigurationAsDefaultForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        CodeSecurityCatalogFixtures.setConfigurationAsDefaultForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setConfigurationAsDefaultForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setConfigurationAsDefaultForEnterprise("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setConfigurationAsDefaultForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubSetConfigurationAsDefaultForEnterprisePayload payload =
                CodeSecurityCatalogFixtures.setConfigurationAsDefaultForEnterprisePayload();

        final Throwable thrown =
                catchThrowable(() -> api.setConfigurationAsDefaultForEnterprise(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoriesForEnterpriseConfiguration_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfigurationRepositories.class,
                                        "code-security-configuration-repositories.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfigurationRepositories> page =
                api().getRepositoriesForEnterpriseConfiguration("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code-security/configurations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getRepositoriesForEnterpriseConfiguration_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfigurationRepositories.class,
                                        "code-security-configuration-repositories.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfigurationRepositories> page =
                api().getRepositoriesForEnterpriseConfiguration(
                                "enterprise",
                                3_000_000_000L,
                                CodeSecurityCatalogFixtures.getRepositoriesForEnterpriseConfigurationFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code-security/configurations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("status", "status");
        });
    }

    @Test
    void getRepositoriesForEnterpriseConfiguration_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfigurationRepositories.class,
                                        "code-security-configuration-repositories.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfigurationRepositories> page =
                api().getRepositoriesForEnterpriseConfiguration(
                                "enterprise", 3_000_000_000L, GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code-security/configurations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void getRepositoriesForEnterpriseConfiguration_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfigurationRepositories.class,
                                        "code-security-configuration-repositories.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfigurationRepositories> page =
                api().getRepositoriesForEnterpriseConfiguration(
                                "enterprise",
                                3_000_000_000L,
                                CodeSecurityCatalogFixtures.getRepositoriesForEnterpriseConfigurationFilter(),
                                GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code-security/configurations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("status", "status");
        });
    }

    @Test
    void getRepositoriesForEnterpriseConfiguration_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositoriesForEnterpriseConfiguration(
                "enterprise", 3_000_000_000L, (GitHubGetRepositoriesForEnterpriseConfigurationFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoriesForEnterpriseConfiguration_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.getRepositoriesForEnterpriseConfiguration("enterprise", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoriesForEnterpriseConfiguration_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(
                () -> api.getRepositoriesForEnterpriseConfiguration("enterprise", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoriesForEnterpriseConfiguration_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getRepositoriesForEnterpriseConfiguration(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getConfigurationsForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfiguration> page = api().getConfigurationsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/code-security/configurations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getConfigurationsForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfiguration> page =
                api().getConfigurationsForOrg("org", CodeSecurityCatalogFixtures.getConfigurationsForOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/code-security/configurations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("target_type", "global");
        });
    }

    @Test
    void getConfigurationsForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfiguration> page =
                api().getConfigurationsForOrg("org", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/code-security/configurations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void getConfigurationsForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfiguration> page = api().getConfigurationsForOrg(
                        "org",
                        CodeSecurityCatalogFixtures.getConfigurationsForOrgFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/code-security/configurations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("target_type", "global");
        });
    }

    @Test
    void getConfigurationsForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getConfigurationsForOrg("org", (GitHubGetConfigurationsForOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getConfigurationsForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getConfigurationsForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getConfigurationsForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.getConfigurationsForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getConfigurationsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getConfigurationsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")));

        final GitHubCodeSecurityConfiguration result =
                api().createConfiguration("org", CodeSecurityCatalogFixtures.createConfigurationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/code-security/configurations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createConfiguration_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createConfiguration("org", CodeSecurityCatalogFixtures.createConfigurationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createConfiguration_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createConfiguration("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createConfiguration_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubCreateConfigurationPayload payload = CodeSecurityCatalogFixtures.createConfigurationPayload();

        final Throwable thrown = catchThrowable(() -> api.createConfiguration(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDefaultConfigurations_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityDefaultConfiguration.class,
                                        "code-security-default-configuration.json")
                                + "]"));

        final List<GitHubCodeSecurityDefaultConfiguration> result = api().getDefaultConfigurations("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CodeSecurityCatalogFixtures.codeSecurityDefaultConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/code-security/configurations/defaults");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDefaultConfigurations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getDefaultConfigurations(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void detachConfiguration_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().detachConfiguration("org", CodeSecurityCatalogFixtures.detachConfigurationPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/code-security/configurations/detach");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_repository_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void detachConfiguration_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().detachConfiguration("org", CodeSecurityCatalogFixtures.detachConfigurationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void detachConfiguration_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.detachConfiguration("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void detachConfiguration_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubDetachConfigurationPayload payload = CodeSecurityCatalogFixtures.detachConfigurationPayload();

        final Throwable thrown = catchThrowable(() -> api.detachConfiguration(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")));

        final Optional<GitHubCodeSecurityConfiguration> result = api().getConfiguration("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/code-security/configurations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getConfiguration_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeSecurityConfiguration> result = api().getConfiguration("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getConfiguration_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getConfiguration(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")));

        final Optional<GitHubCodeSecurityConfiguration> result = api().updateConfiguration(
                        "org", 3_000_000_000L, CodeSecurityCatalogFixtures.updateConfigurationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/code-security/configurations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateConfiguration_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateConfiguration(
                        "org", 3_000_000_000L, CodeSecurityCatalogFixtures.updateConfigurationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateConfiguration_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubCodeSecurityConfiguration> result = api().updateConfiguration(
                        "org", 3_000_000_000L, CodeSecurityCatalogFixtures.updateConfigurationPayload());

        assertThat(result).isEmpty();
    }

    @Test
    void updateConfiguration_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateConfiguration("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateConfiguration_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubUpdateConfigurationPayload payload = CodeSecurityCatalogFixtures.updateConfigurationPayload();

        final Throwable thrown = catchThrowable(() -> api.updateConfiguration(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteConfiguration_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteConfiguration("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/code-security/configurations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteConfiguration_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteConfiguration("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteConfiguration_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteConfiguration(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void attachConfiguration_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().attachConfiguration("org", 3_000_000_000L, CodeSecurityCatalogFixtures.attachConfigurationPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/code-security/configurations/3000000000/attach");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"scope\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void attachConfiguration_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().attachConfiguration(
                        "org", 3_000_000_000L, CodeSecurityCatalogFixtures.attachConfigurationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void attachConfiguration_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.attachConfiguration("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void attachConfiguration_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubAttachConfigurationPayload payload = CodeSecurityCatalogFixtures.attachConfigurationPayload();

        final Throwable thrown = catchThrowable(() -> api.attachConfiguration(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setConfigurationAsDefault_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSetConfigurationAsDefaultResponse.class,
                                "set-configuration-as-default-response.json")));

        final GitHubSetConfigurationAsDefaultResponse result = api().setConfigurationAsDefault(
                        "org", 3_000_000_000L, CodeSecurityCatalogFixtures.setConfigurationAsDefaultPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeSecurityCatalogFixtures.setConfigurationAsDefaultResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/code-security/configurations/3000000000/defaults");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"default_for_new_repos\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setConfigurationAsDefault_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setConfigurationAsDefault(
                        "org", 3_000_000_000L, CodeSecurityCatalogFixtures.setConfigurationAsDefaultPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setConfigurationAsDefault_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setConfigurationAsDefault("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setConfigurationAsDefault_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubSetConfigurationAsDefaultPayload payload =
                CodeSecurityCatalogFixtures.setConfigurationAsDefaultPayload();

        final Throwable thrown = catchThrowable(() -> api.setConfigurationAsDefault(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoriesForConfiguration_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfigurationRepositories.class,
                                        "code-security-configuration-repositories.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfigurationRepositories> page =
                api().getRepositoriesForConfiguration("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/code-security/configurations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getRepositoriesForConfiguration_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfigurationRepositories.class,
                                        "code-security-configuration-repositories.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfigurationRepositories> page = api().getRepositoriesForConfiguration(
                        "org", 3_000_000_000L, CodeSecurityCatalogFixtures.getRepositoriesForConfigurationFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/code-security/configurations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("status", "status");
        });
    }

    @Test
    void getRepositoriesForConfiguration_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfigurationRepositories.class,
                                        "code-security-configuration-repositories.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfigurationRepositories> page =
                api().getRepositoriesForConfiguration("org", 3_000_000_000L, GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/code-security/configurations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void getRepositoriesForConfiguration_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfigurationRepositories.class,
                                        "code-security-configuration-repositories.json")
                                + "]"));

        final GitHubPage<GitHubCodeSecurityConfigurationRepositories> page = api().getRepositoriesForConfiguration(
                        "org",
                        3_000_000_000L,
                        CodeSecurityCatalogFixtures.getRepositoriesForConfigurationFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/code-security/configurations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("status", "status");
        });
    }

    @Test
    void getRepositoriesForConfiguration_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositoriesForConfiguration(
                "org", 3_000_000_000L, (GitHubGetRepositoriesForConfigurationFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoriesForConfiguration_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getRepositoriesForConfiguration("org", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoriesForConfiguration_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodeSecurityApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown =
                catchThrowable(() -> api.getRepositoriesForConfiguration("org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoriesForConfiguration_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositoriesForConfiguration(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getConfigurationForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeSecurityConfigurationForRepository.class,
                                "code-security-configuration-for-repository.json")));

        final Optional<GitHubCodeSecurityConfigurationForRepository> result =
                api().getConfigurationForRepository("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeSecurityCatalogFixtures.codeSecurityConfigurationForRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-security-configuration");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getConfigurationForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getConfigurationForRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getConfigurationForRepository_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubCodeSecurityConfigurationForRepository> result =
                api().getConfigurationForRepository("owner", "repo");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getConfigurationForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getConfigurationForRepository(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
