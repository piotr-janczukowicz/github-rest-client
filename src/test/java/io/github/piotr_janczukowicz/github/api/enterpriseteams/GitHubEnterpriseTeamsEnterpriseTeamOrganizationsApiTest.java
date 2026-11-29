package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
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
class GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi api() {
        return new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAssignments_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAssignments("enterprise", "enterprise-team"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAssignments_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAssignments("enterprise", "enterprise-team"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAssignments_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final GitHubPage<GitHubOrganizationSimple> page = api().getAssignments("enterprise", "enterprise-team");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.organizationSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/teams/enterprise-team/organizations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getAssignments_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final GitHubPage<GitHubOrganizationSimple> page =
                api().getAssignments("enterprise", "enterprise-team", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.organizationSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/teams/enterprise-team/organizations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getAssignments_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAssignments("enterprise", "enterprise-team", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAssignments_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getAssignments("enterprise", "enterprise-team", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAssignments_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAssignments(value, "enterprise-team"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkAdd_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkAdd(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamOrganizationsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkAdd_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkAdd(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamOrganizationsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkAdd_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final List<GitHubOrganizationSimple> result = api().bulkAdd(
                        "enterprise",
                        "enterprise-team",
                        EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamOrganizationsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.organizationSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/teams/enterprise-team/organizations/add");
        });
    }

    @Test
    void bulkAdd_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkAdd("enterprise", "enterprise-team", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkAdd_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi api = api();
        final GitHubBulkAddEnterpriseTeamOrganizationsPayload payload =
                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamOrganizationsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkAdd(value, "enterprise-team", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkRemove_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkRemove(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamOrganizationsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkRemove_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkRemove(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamOrganizationsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkRemove_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().bulkRemove(
                        "enterprise",
                        "enterprise-team",
                        EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamOrganizationsPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/teams/enterprise-team/organizations/remove");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"organization_slugs\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bulkRemove_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkRemove(
                        "enterprise",
                        "enterprise-team",
                        EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamOrganizationsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void bulkRemove_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkRemove("enterprise", "enterprise-team", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkRemove_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi api = api();
        final GitHubBulkRemoveEnterpriseTeamOrganizationsPayload payload =
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamOrganizationsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkRemove(value, "enterprise-team", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAssignment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getAssignment("enterprise", "enterprise-team", "org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAssignment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getAssignment("enterprise", "enterprise-team", "org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAssignment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json")));

        final Optional<GitHubOrganizationSimple> result = api().getAssignment("enterprise", "enterprise-team", "org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.organizationSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/teams/enterprise-team/organizations/org");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAssignment_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubOrganizationSimple> result = api().getAssignment("enterprise", "enterprise-team", "org");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAssignment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAssignment(value, "enterprise-team", "org"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void add_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.add("enterprise", "enterprise-team", "org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void add_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.add("enterprise", "enterprise-team", "org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void add_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json")));

        final GitHubOrganizationSimple result = api().add("enterprise", "enterprise-team", "org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.organizationSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/teams/enterprise-team/organizations/org");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void add_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().add("enterprise", "enterprise-team", "org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void add_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.add(value, "enterprise-team", "org"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void delete_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.delete("enterprise", "enterprise-team", "org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void delete_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.delete("enterprise", "enterprise-team", "org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().delete("enterprise", "enterprise-team", "org");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/teams/enterprise-team/organizations/org");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void delete_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().delete("enterprise", "enterprise-team", "org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void delete_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.delete(value, "enterprise-team", "org"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
