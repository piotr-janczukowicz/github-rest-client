package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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
class GitHubOrganizationsIssueFieldsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOrganizationsIssueFieldsApi api() {
        return new GitHubOrganizationsIssueFieldsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationsIssueFieldsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listIssueFields_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsIssueFieldsApi otherFlavor =
                new GitHubOrganizationsIssueFieldsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listIssueFields("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listIssueFields_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsIssueFieldsApi otherFlavor =
                new GitHubOrganizationsIssueFieldsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listIssueFields("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listIssueFields_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubIssueField.class, "issue-field.json") + "]"));

        final List<GitHubIssueField> result = api().listIssueFields("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(OrganizationsCatalogFixtures.issueField());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/issue-fields");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listIssueFields_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsIssueFieldsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listIssueFields(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createIssueField_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsIssueFieldsApi otherFlavor =
                new GitHubOrganizationsIssueFieldsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createIssueField("org", OrganizationsCatalogFixtures.createIssueFieldPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createIssueField_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsIssueFieldsApi otherFlavor =
                new GitHubOrganizationsIssueFieldsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createIssueField("org", OrganizationsCatalogFixtures.createIssueFieldPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createIssueField_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubIssueField.class, "issue-field.json")));

        final GitHubIssueField result =
                api().createIssueField("org", OrganizationsCatalogFixtures.createIssueFieldPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.issueField());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/issue-fields");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createIssueField_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createIssueField("org", OrganizationsCatalogFixtures.createIssueFieldPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createIssueField_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsIssueFieldsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createIssueField("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createIssueField_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsIssueFieldsApi api = api();
        final GitHubCreateIssueFieldPayload payload = OrganizationsCatalogFixtures.createIssueFieldPayload();

        final Throwable thrown = catchThrowable(() -> api.createIssueField(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateIssueField_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsIssueFieldsApi otherFlavor =
                new GitHubOrganizationsIssueFieldsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateIssueField(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.updateIssueFieldPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateIssueField_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsIssueFieldsApi otherFlavor =
                new GitHubOrganizationsIssueFieldsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateIssueField(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.updateIssueFieldPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateIssueField_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubIssueField.class, "issue-field.json")));

        final GitHubIssueField result =
                api().updateIssueField("org", 3_000_000_000L, OrganizationsCatalogFixtures.updateIssueFieldPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.issueField());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/issue-fields/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateIssueField_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateIssueField("org", 3_000_000_000L, OrganizationsCatalogFixtures.updateIssueFieldPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateIssueField_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsIssueFieldsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateIssueField("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateIssueField_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsIssueFieldsApi api = api();
        final GitHubUpdateIssueFieldPayload payload = OrganizationsCatalogFixtures.updateIssueFieldPayload();

        final Throwable thrown = catchThrowable(() -> api.updateIssueField(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteIssueField_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsIssueFieldsApi otherFlavor =
                new GitHubOrganizationsIssueFieldsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteIssueField("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteIssueField_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsIssueFieldsApi otherFlavor =
                new GitHubOrganizationsIssueFieldsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteIssueField("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteIssueField_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteIssueField("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /orgs/org/issue-fields/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteIssueField_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteIssueField("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteIssueField_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsIssueFieldsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteIssueField(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
