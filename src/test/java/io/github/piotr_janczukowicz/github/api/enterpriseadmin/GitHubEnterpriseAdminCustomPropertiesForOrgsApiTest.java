package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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
class GitHubEnterpriseAdminCustomPropertiesForOrgsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminCustomPropertiesForOrgsApi api() {
        return new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseDefinitions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForOrgsGetEnterpriseDefinitions("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseDefinitions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForOrgsGetEnterpriseDefinitions("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseDefinitions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationCustomProperty.class, "organization-custom-property.json")
                                + "]"));

        final List<GitHubOrganizationCustomProperty> result =
                api().customPropertiesForOrgsGetEnterpriseDefinitions("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.organizationCustomProperty());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/org-properties/schema");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForOrgsGetEnterpriseDefinitions_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customPropertiesForOrgsGetEnterpriseDefinitions(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions(
                        "enterprise", EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseDefinitionsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void
            customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
                    throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions(
                        "enterprise", EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseDefinitionsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions_shouldReturnTheItems_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationCustomProperty.class, "organization-custom-property.json")
                                + "]"));

        final List<GitHubOrganizationCustomProperty> result =
                api().customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions(
                                "enterprise",
                                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseDefinitionsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.organizationCustomProperty());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/org-properties/schema");
        });
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions_shouldRefuseNull_whenPayloadIsNull()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi api = api();
        final GitHubCreateOrUpdateEnterpriseDefinitionsPayload payload =
                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseDefinitionsPayload();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseDefinition_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.customPropertiesForOrgsGetEnterpriseDefinition("enterprise", "custom_property_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseDefinition_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.customPropertiesForOrgsGetEnterpriseDefinition("enterprise", "custom_property_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseDefinition_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCustomProperty.class, "organization-custom-property.json")));

        final Optional<GitHubOrganizationCustomProperty> result =
                api().customPropertiesForOrgsGetEnterpriseDefinition("enterprise", "custom_property_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.organizationCustomProperty());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/org-properties/schema/custom_property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseDefinition_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubOrganizationCustomProperty> result =
                api().customPropertiesForOrgsGetEnterpriseDefinition("enterprise", "custom_property_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForOrgsGetEnterpriseDefinition_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForOrgsGetEnterpriseDefinition(value, "custom_property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition(
                        "enterprise",
                        "custom_property_name",
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition(
                        "enterprise",
                        "custom_property_name",
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCustomProperty.class, "organization-custom-property.json")));

        final GitHubOrganizationCustomProperty result = api().customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition(
                        "enterprise",
                        "custom_property_name",
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.organizationCustomProperty());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/org-properties/schema/custom_property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"value_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition(
                        "enterprise",
                        "custom_property_name",
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition_shouldRefuseNull_whenPayloadIsNull()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition(
                "enterprise", "custom_property_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi api = api();
        final GitHubOrganizationCustomPropertyPayload payload =
                EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload();

        final Throwable thrown = catchThrowable(() ->
                api.customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition(value, "custom_property_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForOrgsDeleteEnterpriseDefinition_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.customPropertiesForOrgsDeleteEnterpriseDefinition("enterprise", "custom_property_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void customPropertiesForOrgsDeleteEnterpriseDefinition_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.customPropertiesForOrgsDeleteEnterpriseDefinition("enterprise", "custom_property_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForOrgsDeleteEnterpriseDefinition_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().customPropertiesForOrgsDeleteEnterpriseDefinition("enterprise", "custom_property_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/org-properties/schema/custom_property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void customPropertiesForOrgsDeleteEnterpriseDefinition_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().customPropertiesForOrgsDeleteEnterpriseDefinition("enterprise", "custom_property_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForOrgsDeleteEnterpriseDefinition_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.customPropertiesForOrgsDeleteEnterpriseDefinition(value, "custom_property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseValues_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForOrgsGetEnterpriseValues("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseValues_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForOrgsGetEnterpriseValues("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseValues_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubEnterpriseOrgPropertyValues.class, "enterprise-org-property-values.json")
                                + "]"));

        final GitHubPage<GitHubEnterpriseOrgPropertyValues> page =
                api().customPropertiesForOrgsGetEnterpriseValues("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(EnterpriseAdminCatalogFixtures.enterpriseOrgPropertyValues());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/org-properties/values");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseValues_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubEnterpriseOrgPropertyValues.class, "enterprise-org-property-values.json")
                                + "]"));

        final GitHubPage<GitHubEnterpriseOrgPropertyValues> page =
                api().customPropertiesForOrgsGetEnterpriseValues("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(EnterpriseAdminCatalogFixtures.enterpriseOrgPropertyValues());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/org-properties/values");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseValues_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForOrgsGetEnterpriseValues("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseValues_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForOrgsGetEnterpriseValues("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForOrgsGetEnterpriseValues_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customPropertiesForOrgsGetEnterpriseValues(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseValues_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.customPropertiesForOrgsCreateOrUpdateEnterpriseValues(
                "enterprise", EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseValues_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi otherFlavor =
                new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.customPropertiesForOrgsCreateOrUpdateEnterpriseValues(
                "enterprise", EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseValues_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().customPropertiesForOrgsCreateOrUpdateEnterpriseValues(
                        "enterprise", EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/org-properties/values");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"organization_logins\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseValues_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().customPropertiesForOrgsCreateOrUpdateEnterpriseValues(
                        "enterprise", EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseValues_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForOrgsCreateOrUpdateEnterpriseValues("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForOrgsCreateOrUpdateEnterpriseValues_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCustomPropertiesForOrgsApi api = api();
        final GitHubCreateOrUpdateEnterpriseValuesPayload payload =
                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForOrgsCreateOrUpdateEnterpriseValues(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
