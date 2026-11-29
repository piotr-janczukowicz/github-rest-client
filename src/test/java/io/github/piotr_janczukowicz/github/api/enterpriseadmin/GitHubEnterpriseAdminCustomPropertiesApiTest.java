package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
class GitHubEnterpriseAdminCustomPropertiesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminCustomPropertiesApi api() {
        return new GitHubEnterpriseAdminCustomPropertiesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminCustomPropertiesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void customPropertiesForReposGetEnterpriseDefinitions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesApi otherFlavor = new GitHubEnterpriseAdminCustomPropertiesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForReposGetEnterpriseDefinitions("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void customPropertiesForReposGetEnterpriseDefinitions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi otherFlavor = new GitHubEnterpriseAdminCustomPropertiesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForReposGetEnterpriseDefinitions("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForReposGetEnterpriseDefinitions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCustomProperty.class, "custom-property.json") + "]"));

        final List<GitHubCustomProperty> result = api().customPropertiesForReposGetEnterpriseDefinitions("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.customProperty());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/properties/schema");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposGetEnterpriseDefinitions_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customPropertiesForReposGetEnterpriseDefinitions(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposCreateOrUpdateEnterpriseDefinitions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesApi otherFlavor = new GitHubEnterpriseAdminCustomPropertiesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForReposCreateOrUpdateEnterpriseDefinitions(
                        "enterprise",
                        EnterpriseAdminCatalogFixtures.customPropertiesCreateOrUpdateEnterpriseDefinitionsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void
            customPropertiesForReposCreateOrUpdateEnterpriseDefinitions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
                    throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi otherFlavor = new GitHubEnterpriseAdminCustomPropertiesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForReposCreateOrUpdateEnterpriseDefinitions(
                        "enterprise",
                        EnterpriseAdminCatalogFixtures.customPropertiesCreateOrUpdateEnterpriseDefinitionsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForReposCreateOrUpdateEnterpriseDefinitions_shouldReturnTheItems_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCustomProperty.class, "custom-property.json") + "]"));

        final List<GitHubCustomProperty> result = api().customPropertiesForReposCreateOrUpdateEnterpriseDefinitions(
                        "enterprise",
                        EnterpriseAdminCatalogFixtures.customPropertiesCreateOrUpdateEnterpriseDefinitionsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.customProperty());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/properties/schema");
        });
    }

    @Test
    void customPropertiesForReposCreateOrUpdateEnterpriseDefinitions_shouldRefuseNull_whenPayloadIsNull()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.customPropertiesForReposCreateOrUpdateEnterpriseDefinitions("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposCreateOrUpdateEnterpriseDefinitions_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi api = api();
        final GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayload payload =
                EnterpriseAdminCatalogFixtures.customPropertiesCreateOrUpdateEnterpriseDefinitionsPayload();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForReposCreateOrUpdateEnterpriseDefinitions(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposPromoteDefinitionToEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesApi otherFlavor = new GitHubEnterpriseAdminCustomPropertiesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.customPropertiesForReposPromoteDefinitionToEnterprise(
                "enterprise", "org", "custom_property_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void customPropertiesForReposPromoteDefinitionToEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi otherFlavor = new GitHubEnterpriseAdminCustomPropertiesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.customPropertiesForReposPromoteDefinitionToEnterprise(
                "enterprise", "org", "custom_property_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForReposPromoteDefinitionToEnterprise_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCustomProperty.class, "custom-property.json")));

        final GitHubCustomProperty result = api().customPropertiesForReposPromoteDefinitionToEnterprise(
                        "enterprise", "org", "custom_property_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.customProperty());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /enterprises/enterprise/properties/schema/organizations/org/custom_property_name/promote");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void customPropertiesForReposPromoteDefinitionToEnterprise_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().customPropertiesForReposPromoteDefinitionToEnterprise(
                        "enterprise", "org", "custom_property_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposPromoteDefinitionToEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.customPropertiesForReposPromoteDefinitionToEnterprise(value, "org", "custom_property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposGetEnterpriseDefinition_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesApi otherFlavor = new GitHubEnterpriseAdminCustomPropertiesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.customPropertiesForReposGetEnterpriseDefinition("enterprise", "custom_property_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void customPropertiesForReposGetEnterpriseDefinition_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi otherFlavor = new GitHubEnterpriseAdminCustomPropertiesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.customPropertiesForReposGetEnterpriseDefinition("enterprise", "custom_property_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForReposGetEnterpriseDefinition_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCustomProperty.class, "custom-property.json")));

        final Optional<GitHubCustomProperty> result =
                api().customPropertiesForReposGetEnterpriseDefinition("enterprise", "custom_property_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.customProperty());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/properties/schema/custom_property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void customPropertiesForReposGetEnterpriseDefinition_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCustomProperty> result =
                api().customPropertiesForReposGetEnterpriseDefinition("enterprise", "custom_property_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposGetEnterpriseDefinition_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.customPropertiesForReposGetEnterpriseDefinition(value, "custom_property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposCreateOrUpdateEnterpriseDefinition_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesApi otherFlavor = new GitHubEnterpriseAdminCustomPropertiesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForReposCreateOrUpdateEnterpriseDefinition(
                        "enterprise", "custom_property_name", CommonCatalogFixtures.customPropertySetPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void
            customPropertiesForReposCreateOrUpdateEnterpriseDefinition_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
                    throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi otherFlavor = new GitHubEnterpriseAdminCustomPropertiesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForReposCreateOrUpdateEnterpriseDefinition(
                        "enterprise", "custom_property_name", CommonCatalogFixtures.customPropertySetPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForReposCreateOrUpdateEnterpriseDefinition_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCustomProperty.class, "custom-property.json")));

        final GitHubCustomProperty result = api().customPropertiesForReposCreateOrUpdateEnterpriseDefinition(
                        "enterprise", "custom_property_name", CommonCatalogFixtures.customPropertySetPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.customProperty());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/properties/schema/custom_property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"value_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void customPropertiesForReposCreateOrUpdateEnterpriseDefinition_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().customPropertiesForReposCreateOrUpdateEnterpriseDefinition(
                        "enterprise", "custom_property_name", CommonCatalogFixtures.customPropertySetPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void customPropertiesForReposCreateOrUpdateEnterpriseDefinition_shouldRefuseNull_whenPayloadIsNull()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customPropertiesForReposCreateOrUpdateEnterpriseDefinition(
                "enterprise", "custom_property_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposCreateOrUpdateEnterpriseDefinition_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi api = api();
        final GitHubCustomPropertySetPayload payload = CommonCatalogFixtures.customPropertySetPayload();

        final Throwable thrown = catchThrowable(() ->
                api.customPropertiesForReposCreateOrUpdateEnterpriseDefinition(value, "custom_property_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposDeleteEnterpriseDefinition_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesApi otherFlavor = new GitHubEnterpriseAdminCustomPropertiesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.customPropertiesForReposDeleteEnterpriseDefinition("enterprise", "custom_property_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void customPropertiesForReposDeleteEnterpriseDefinition_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi otherFlavor = new GitHubEnterpriseAdminCustomPropertiesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.customPropertiesForReposDeleteEnterpriseDefinition("enterprise", "custom_property_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForReposDeleteEnterpriseDefinition_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().customPropertiesForReposDeleteEnterpriseDefinition("enterprise", "custom_property_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/properties/schema/custom_property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void customPropertiesForReposDeleteEnterpriseDefinition_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().customPropertiesForReposDeleteEnterpriseDefinition("enterprise", "custom_property_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposDeleteEnterpriseDefinition_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.customPropertiesForReposDeleteEnterpriseDefinition(value, "custom_property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
