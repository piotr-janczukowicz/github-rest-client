package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertySetPayload;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubOrganizationsCustomPropertiesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOrganizationsCustomPropertiesApi api() {
        return new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationsCustomPropertiesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void externalPropertiesForReposGetOrganizationAppInstallations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomPropertiesApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.externalPropertiesForReposGetOrganizationAppInstallations("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void externalPropertiesForReposGetOrganizationAppInstallations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.externalPropertiesForReposGetOrganizationAppInstallations("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void externalPropertiesForReposGetOrganizationAppInstallations_shouldReturnTheItems_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationExternalPropertyInstallation.class,
                                        "organization-external-property-installation.json")
                                + "]"));

        final List<GitHubOrganizationExternalPropertyInstallation> result =
                api().externalPropertiesForReposGetOrganizationAppInstallations("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .containsExactly(OrganizationsCatalogFixtures.organizationExternalPropertyInstallation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/properties/installations");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void externalPropertiesForReposGetOrganizationAppInstallations_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.externalPropertiesForReposGetOrganizationAppInstallations(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void externalPropertiesForReposRegisterOrganizationAppInstallation_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomPropertiesApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.externalPropertiesForReposRegisterOrganizationAppInstallation(
                        "org", OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void
            externalPropertiesForReposRegisterOrganizationAppInstallation_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
                    throws Exception {
        final GitHubOrganizationsCustomPropertiesApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.externalPropertiesForReposRegisterOrganizationAppInstallation(
                        "org", OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void externalPropertiesForReposRegisterOrganizationAppInstallation_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationExternalPropertyInstallation.class,
                                "organization-external-property-installation.json")));

        final GitHubOrganizationExternalPropertyInstallation result =
                api().externalPropertiesForReposRegisterOrganizationAppInstallation(
                                "org", OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(OrganizationsCatalogFixtures.organizationExternalPropertyInstallation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/properties/installations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"installation_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void externalPropertiesForReposRegisterOrganizationAppInstallation_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().externalPropertiesForReposRegisterOrganizationAppInstallation(
                                "org", OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void externalPropertiesForReposRegisterOrganizationAppInstallation_shouldRefuseNull_whenPayloadIsNull()
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.externalPropertiesForReposRegisterOrganizationAppInstallation("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void externalPropertiesForReposRegisterOrganizationAppInstallation_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();
        final GitHubExternalPropertiesRegisterInstallationPayload payload =
                OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload();

        final Throwable thrown =
                catchThrowable(() -> api.externalPropertiesForReposRegisterOrganizationAppInstallation(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void externalPropertiesForReposGetOrganizationDefinitions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomPropertiesApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.externalPropertiesForReposGetOrganizationDefinitions("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void externalPropertiesForReposGetOrganizationDefinitions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.externalPropertiesForReposGetOrganizationDefinitions("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void externalPropertiesForReposGetOrganizationDefinitions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubExternalProperty.class, "external-property.json") + "]"));

        final List<GitHubExternalProperty> result = api().externalPropertiesForReposGetOrganizationDefinitions("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(OrganizationsCatalogFixtures.externalProperty());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/properties/installations/schema");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void externalPropertiesForReposGetOrganizationDefinitions_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.externalPropertiesForReposGetOrganizationDefinitions(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void externalPropertiesForReposCreateOrUpdateOrganizationValues_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomPropertiesApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.externalPropertiesForReposCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdateValuesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void
            externalPropertiesForReposCreateOrUpdateOrganizationValues_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
                    throws Exception {
        final GitHubOrganizationsCustomPropertiesApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.externalPropertiesForReposCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdateValuesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void externalPropertiesForReposCreateOrUpdateOrganizationValues_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().externalPropertiesForReposCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdateValuesPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/properties/installations/values");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"repository_names\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void externalPropertiesForReposCreateOrUpdateOrganizationValues_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().externalPropertiesForReposCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdateValuesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void externalPropertiesForReposCreateOrUpdateOrganizationValues_shouldRefuseNull_whenPayloadIsNull()
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.externalPropertiesForReposCreateOrUpdateOrganizationValues("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void externalPropertiesForReposCreateOrUpdateOrganizationValues_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();
        final GitHubExternalPropertiesCreateOrUpdateValuesPayload payload =
                OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdateValuesPayload();

        final Throwable thrown =
                catchThrowable(() -> api.externalPropertiesForReposCreateOrUpdateOrganizationValues(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void
            externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomPropertiesApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty(
                        "org",
                        "property_name",
                        OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void
            externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
                    throws Exception {
        final GitHubOrganizationsCustomPropertiesApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty(
                        "org",
                        "property_name",
                        OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void
            externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty_shouldSendTheRequest_whenResponseIsNoContent()
                    throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty(
                        "org",
                        "property_name",
                        OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/properties/installations/values/property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"repository_values\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void
            externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty_shouldThrowNotFound_whenResponseIsNotFound()
                    throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty(
                                "org",
                                "property_name",
                                OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty_shouldRefuseNull_whenPayloadIsNull()
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty(
                        "org", "property_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();
        final GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayload payload =
                OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload();

        final Throwable thrown =
                catchThrowable(() -> api.externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty(
                        value, "property_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void externalPropertiesForReposDeleteOrganizationValues_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomPropertiesApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.externalPropertiesForReposDeleteOrganizationValues("org", "property_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void externalPropertiesForReposDeleteOrganizationValues_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.externalPropertiesForReposDeleteOrganizationValues("org", "property_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void externalPropertiesForReposDeleteOrganizationValues_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().externalPropertiesForReposDeleteOrganizationValues("org", "property_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/properties/installations/values/property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void externalPropertiesForReposDeleteOrganizationValues_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().externalPropertiesForReposDeleteOrganizationValues("org", "property_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void externalPropertiesForReposDeleteOrganizationValues_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.externalPropertiesForReposDeleteOrganizationValues(value, "property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposGetOrganizationDefinitions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCustomProperty.class, "custom-property.json") + "]"));

        final List<GitHubCustomProperty> result = api().customPropertiesForReposGetOrganizationDefinitions("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.customProperty());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/properties/schema");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposGetOrganizationDefinitions_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customPropertiesForReposGetOrganizationDefinitions(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationDefinitions_shouldReturnTheItems_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCustomProperty.class, "custom-property.json") + "]"));

        final List<GitHubCustomProperty> result = api().customPropertiesForReposCreateOrUpdateOrganizationDefinitions(
                        "org", OrganizationsCatalogFixtures.createOrUpdateOrganizationDefinitionsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.customProperty());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/properties/schema");
        });
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationDefinitions_shouldRefuseNull_whenPayloadIsNull()
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForReposCreateOrUpdateOrganizationDefinitions("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposCreateOrUpdateOrganizationDefinitions_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();
        final GitHubCreateOrUpdateOrganizationDefinitionsPayload payload =
                OrganizationsCatalogFixtures.createOrUpdateOrganizationDefinitionsPayload();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForReposCreateOrUpdateOrganizationDefinitions(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposGetOrganizationDefinition_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCustomProperty.class, "custom-property.json")));

        final Optional<GitHubCustomProperty> result =
                api().customPropertiesForReposGetOrganizationDefinition("org", "custom_property_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.customProperty());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/properties/schema/custom_property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void customPropertiesForReposGetOrganizationDefinition_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCustomProperty> result =
                api().customPropertiesForReposGetOrganizationDefinition("org", "custom_property_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposGetOrganizationDefinition_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.customPropertiesForReposGetOrganizationDefinition(value, "custom_property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationDefinition_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCustomProperty.class, "custom-property.json")));

        final GitHubCustomProperty result = api().customPropertiesForReposCreateOrUpdateOrganizationDefinition(
                        "org", "custom_property_name", CommonCatalogFixtures.customPropertySetPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.customProperty());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/properties/schema/custom_property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"value_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationDefinition_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().customPropertiesForReposCreateOrUpdateOrganizationDefinition(
                                "org", "custom_property_name", CommonCatalogFixtures.customPropertySetPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationDefinition_shouldRefuseNull_whenPayloadIsNull()
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.customPropertiesForReposCreateOrUpdateOrganizationDefinition("org", "custom_property_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposCreateOrUpdateOrganizationDefinition_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();
        final GitHubCustomPropertySetPayload payload = CommonCatalogFixtures.customPropertySetPayload();

        final Throwable thrown = catchThrowable(() -> api.customPropertiesForReposCreateOrUpdateOrganizationDefinition(
                value, "custom_property_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposDeleteOrganizationDefinition_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().customPropertiesForReposDeleteOrganizationDefinition("org", "custom_property_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/properties/schema/custom_property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void customPropertiesForReposDeleteOrganizationDefinition_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().customPropertiesForReposDeleteOrganizationDefinition("org", "custom_property_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposDeleteOrganizationDefinition_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.customPropertiesForReposDeleteOrganizationDefinition(value, "custom_property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposGetOrganizationValues_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrgRepoCustomPropertyValues.class, "org-repo-custom-property-values.json")
                                + "]"));

        final GitHubPage<GitHubOrgRepoCustomPropertyValues> page =
                api().customPropertiesForReposGetOrganizationValues("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.orgRepoCustomPropertyValues());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/properties/values");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void customPropertiesForReposGetOrganizationValues_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrgRepoCustomPropertyValues.class, "org-repo-custom-property-values.json")
                                + "]"));

        final GitHubPage<GitHubOrgRepoCustomPropertyValues> page = api().customPropertiesForReposGetOrganizationValues(
                        "org", OrganizationsCatalogFixtures.organizationsCustomPropertyValuesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.orgRepoCustomPropertyValues());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/properties/values");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("repository_query", "repository_query");
        });
    }

    @Test
    void customPropertiesForReposGetOrganizationValues_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrgRepoCustomPropertyValues.class, "org-repo-custom-property-values.json")
                                + "]"));

        final GitHubPage<GitHubOrgRepoCustomPropertyValues> page =
                api().customPropertiesForReposGetOrganizationValues("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.orgRepoCustomPropertyValues());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/properties/values");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void customPropertiesForReposGetOrganizationValues_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrgRepoCustomPropertyValues.class, "org-repo-custom-property-values.json")
                                + "]"));

        final GitHubPage<GitHubOrgRepoCustomPropertyValues> page = api().customPropertiesForReposGetOrganizationValues(
                        "org",
                        OrganizationsCatalogFixtures.organizationsCustomPropertyValuesFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.orgRepoCustomPropertyValues());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/properties/values");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("repository_query", "repository_query");
        });
    }

    @Test
    void customPropertiesForReposGetOrganizationValues_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customPropertiesForReposGetOrganizationValues(
                "org", (GitHubOrganizationsCustomPropertyValuesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposGetOrganizationValues_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.customPropertiesForReposGetOrganizationValues("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposGetOrganizationValues_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForReposGetOrganizationValues("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposGetOrganizationValues_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customPropertiesForReposGetOrganizationValues(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationValues_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().customPropertiesForReposCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.createOrUpdateOrganizationValuesPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/properties/values");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"repository_names\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationValues_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().customPropertiesForReposCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.createOrUpdateOrganizationValuesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationValues_shouldRefuseNull_whenPayloadIsNull()
            throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForReposCreateOrUpdateOrganizationValues("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposCreateOrUpdateOrganizationValues_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubOrganizationsCustomPropertiesApi api = api();
        final GitHubCreateOrUpdateOrganizationValuesPayload payload =
                OrganizationsCatalogFixtures.createOrUpdateOrganizationValuesPayload();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForReposCreateOrUpdateOrganizationValues(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
