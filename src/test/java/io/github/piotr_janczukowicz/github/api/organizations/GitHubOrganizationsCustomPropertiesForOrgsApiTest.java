package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubOrganizationsCustomPropertiesForOrgsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOrganizationsCustomPropertiesForOrgsApi api() {
        return new GitHubOrganizationsCustomPropertiesForOrgsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationsCustomPropertiesForOrgsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void customPropertiesForOrgsGetOrganizationValues_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomPropertiesForOrgsApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.customPropertiesForOrgsGetOrganizationValues("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void customPropertiesForOrgsGetOrganizationValues_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubOrganizationsCustomPropertiesForOrgsApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.customPropertiesForOrgsGetOrganizationValues("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForOrgsGetOrganizationValues_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCustomPropertyValue.class, "custom-property-value.json")
                                + "]"));

        final List<GitHubCustomPropertyValue> result = api().customPropertiesForOrgsGetOrganizationValues("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.customPropertyValue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /organizations/org/org-properties/values");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForOrgsGetOrganizationValues_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationsCustomPropertiesForOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customPropertiesForOrgsGetOrganizationValues(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateOrganizationValues_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomPropertiesForOrgsApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForOrgsCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.customPropertiesForOrgsCreateOrUpdateValuesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateOrganizationValues_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubOrganizationsCustomPropertiesForOrgsApi otherFlavor =
                new GitHubOrganizationsCustomPropertiesForOrgsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.customPropertiesForOrgsCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.customPropertiesForOrgsCreateOrUpdateValuesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateOrganizationValues_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().customPropertiesForOrgsCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.customPropertiesForOrgsCreateOrUpdateValuesPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /organizations/org/org-properties/values");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"properties\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateOrganizationValues_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().customPropertiesForOrgsCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.customPropertiesForOrgsCreateOrUpdateValuesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateOrganizationValues_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsCustomPropertiesForOrgsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForOrgsCreateOrUpdateOrganizationValues("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForOrgsCreateOrUpdateOrganizationValues_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubOrganizationsCustomPropertiesForOrgsApi api = api();
        final GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayload payload =
                OrganizationsCatalogFixtures.customPropertiesForOrgsCreateOrUpdateValuesPayload();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForOrgsCreateOrUpdateOrganizationValues(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
