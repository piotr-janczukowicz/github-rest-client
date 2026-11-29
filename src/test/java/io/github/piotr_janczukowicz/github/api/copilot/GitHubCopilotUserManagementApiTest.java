package io.github.piotr_janczukowicz.github.api.copilot;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubCopilotUserManagementApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCopilotUserManagementApi api() {
        return new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotUserManagementApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getCopilotOrganizationDetails_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCopilotOrganizationDetails("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCopilotOrganizationDetails_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCopilotOrganizationDetails("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCopilotOrganizationDetails_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotOrganizationDetails.class, "copilot-organization-details.json")));

        final GitHubCopilotOrganizationDetails result = api().getCopilotOrganizationDetails("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotOrganizationDetails());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/copilot/billing");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCopilotOrganizationDetails_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getCopilotOrganizationDetails("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCopilotOrganizationDetails_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCopilotOrganizationDetails(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCopilotSeats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCopilotSeats("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCopilotSeats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCopilotSeats("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCopilotSeats_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListCopilotSeatsResponse.class, "list-copilot-seats-response.json")));

        final GitHubPage<GitHubCopilotSeatDetails> page = api().listCopilotSeats("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CopilotCatalogFixtures.listCopilotSeatsResponse().seats());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/copilot/billing/seats");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listCopilotSeats_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListCopilotSeatsResponse.class, "list-copilot-seats-response.json")));

        final GitHubPage<GitHubCopilotSeatDetails> page = api().listCopilotSeats("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CopilotCatalogFixtures.listCopilotSeatsResponse().seats());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/copilot/billing/seats");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listCopilotSeats_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCopilotSeats("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCopilotSeats_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCopilotUserManagementApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listCopilotSeats("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCopilotSeats_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCopilotSeats(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addCopilotSeatsForTeams_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.addCopilotSeatsForTeams("org", CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addCopilotSeatsForTeams_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.addCopilotSeatsForTeams("org", CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addCopilotSeatsForTeams_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubAddCopilotSeatsForTeamsResponse.class,
                                "add-copilot-seats-for-teams-response.json")));

        final GitHubAddCopilotSeatsForTeamsResponse result =
                api().addCopilotSeatsForTeams("org", CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.addCopilotSeatsForTeamsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/copilot/billing/selected_teams");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_teams\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addCopilotSeatsForTeams_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().addCopilotSeatsForTeams("org", CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addCopilotSeatsForTeams_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addCopilotSeatsForTeams("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addCopilotSeatsForTeams_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUserManagementApi api = api();
        final GitHubAddCopilotSeatsForTeamsPayload payload = CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload();

        final Throwable thrown = catchThrowable(() -> api.addCopilotSeatsForTeams(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cancelCopilotSeatAssignmentForTeams_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.cancelCopilotSeatAssignmentForTeams(
                "org", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void cancelCopilotSeatAssignmentForTeams_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.cancelCopilotSeatAssignmentForTeams(
                "org", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void cancelCopilotSeatAssignmentForTeams_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCancelCopilotSeatAssignmentForTeamsResponse.class,
                                "cancel-copilot-seat-assignment-for-teams-response.json")));

        final GitHubCancelCopilotSeatAssignmentForTeamsResponse result = api().cancelCopilotSeatAssignmentForTeams(
                        "org", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/copilot/billing/selected_teams");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_teams\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void cancelCopilotSeatAssignmentForTeams_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().cancelCopilotSeatAssignmentForTeams(
                        "org", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void cancelCopilotSeatAssignmentForTeams_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.cancelCopilotSeatAssignmentForTeams("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void cancelCopilotSeatAssignmentForTeams_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotUserManagementApi api = api();
        final GitHubCancelCopilotSeatAssignmentForTeamsPayload payload =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload();

        final Throwable thrown = catchThrowable(() -> api.cancelCopilotSeatAssignmentForTeams(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addCopilotSeatsForUsers_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.addCopilotSeatsForUsers("org", CopilotCatalogFixtures.addCopilotSeatsForUsersPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addCopilotSeatsForUsers_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.addCopilotSeatsForUsers("org", CopilotCatalogFixtures.addCopilotSeatsForUsersPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addCopilotSeatsForUsers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubAddCopilotSeatsForUsersResponse.class,
                                "add-copilot-seats-for-users-response.json")));

        final GitHubAddCopilotSeatsForUsersResponse result =
                api().addCopilotSeatsForUsers("org", CopilotCatalogFixtures.addCopilotSeatsForUsersPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.addCopilotSeatsForUsersResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/copilot/billing/selected_users");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_usernames\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addCopilotSeatsForUsers_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().addCopilotSeatsForUsers("org", CopilotCatalogFixtures.addCopilotSeatsForUsersPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addCopilotSeatsForUsers_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addCopilotSeatsForUsers("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addCopilotSeatsForUsers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUserManagementApi api = api();
        final GitHubAddCopilotSeatsForUsersPayload payload = CopilotCatalogFixtures.addCopilotSeatsForUsersPayload();

        final Throwable thrown = catchThrowable(() -> api.addCopilotSeatsForUsers(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cancelCopilotSeatAssignmentForUsers_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.cancelCopilotSeatAssignmentForUsers(
                "org", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void cancelCopilotSeatAssignmentForUsers_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.cancelCopilotSeatAssignmentForUsers(
                "org", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void cancelCopilotSeatAssignmentForUsers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCancelCopilotSeatAssignmentForUsersResponse.class,
                                "cancel-copilot-seat-assignment-for-users-response.json")));

        final GitHubCancelCopilotSeatAssignmentForUsersResponse result = api().cancelCopilotSeatAssignmentForUsers(
                        "org", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/copilot/billing/selected_users");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_usernames\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void cancelCopilotSeatAssignmentForUsers_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().cancelCopilotSeatAssignmentForUsers(
                        "org", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void cancelCopilotSeatAssignmentForUsers_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.cancelCopilotSeatAssignmentForUsers("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void cancelCopilotSeatAssignmentForUsers_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotUserManagementApi api = api();
        final GitHubCancelCopilotSeatAssignmentForUsersPayload payload =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload();

        final Throwable thrown = catchThrowable(() -> api.cancelCopilotSeatAssignmentForUsers(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCopilotSeatDetailsForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCopilotSeatDetailsForUser("org", "username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCopilotSeatDetailsForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCopilotSeatDetailsForUser("org", "username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCopilotSeatDetailsForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCopilotSeatDetails.class, "copilot-seat-details.json")));

        final Optional<GitHubCopilotSeatDetails> result = api().getCopilotSeatDetailsForUser("org", "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotCatalogFixtures.copilotSeatDetails());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/members/username/copilot");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCopilotSeatDetailsForUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCopilotSeatDetails> result = api().getCopilotSeatDetailsForUser("org", "username");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCopilotSeatDetailsForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCopilotSeatDetailsForUser(value, "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCopilotSeatsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCopilotSeatsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCopilotSeatsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCopilotSeatsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCopilotSeatsForEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListCopilotSeatsForEnterpriseResponse.class,
                                "list-copilot-seats-for-enterprise-response.json")));

        final GitHubPage<GitHubCopilotSeatDetails> page = api().listCopilotSeatsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CopilotCatalogFixtures.listCopilotSeatsForEnterpriseResponse()
                            .seats());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/billing/seats");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listCopilotSeatsForEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListCopilotSeatsForEnterpriseResponse.class,
                                "list-copilot-seats-for-enterprise-response.json")));

        final GitHubPage<GitHubCopilotSeatDetails> page =
                api().listCopilotSeatsForEnterprise("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CopilotCatalogFixtures.listCopilotSeatsForEnterpriseResponse()
                            .seats());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/billing/seats");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listCopilotSeatsForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCopilotSeatsForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCopilotSeatsForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCopilotUserManagementApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listCopilotSeatsForEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCopilotSeatsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCopilotSeatsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addCopilotSeatsForEnterpriseTeams_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addCopilotSeatsForEnterpriseTeams(
                "enterprise", CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addCopilotSeatsForEnterpriseTeams_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addCopilotSeatsForEnterpriseTeams(
                "enterprise", CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addCopilotSeatsForEnterpriseTeams_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubAddCopilotSeatsForEnterpriseTeamsResponse.class,
                                "add-copilot-seats-for-enterprise-teams-response.json")));

        final GitHubAddCopilotSeatsForEnterpriseTeamsResponse result = api().addCopilotSeatsForEnterpriseTeams(
                        "enterprise", CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/copilot/billing/selected_enterprise_teams");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_enterprise_teams\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addCopilotSeatsForEnterpriseTeams_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addCopilotSeatsForEnterpriseTeams(
                        "enterprise", CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addCopilotSeatsForEnterpriseTeams_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addCopilotSeatsForEnterpriseTeams("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addCopilotSeatsForEnterpriseTeams_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUserManagementApi api = api();
        final GitHubAddCopilotSeatsForEnterpriseTeamsPayload payload =
                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload();

        final Throwable thrown = catchThrowable(() -> api.addCopilotSeatsForEnterpriseTeams(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cancelCopilotSeatsForEnterpriseTeams_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.cancelCopilotSeatsForEnterpriseTeams(
                "enterprise", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void cancelCopilotSeatsForEnterpriseTeams_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.cancelCopilotSeatsForEnterpriseTeams(
                "enterprise", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void cancelCopilotSeatsForEnterpriseTeams_shouldReturnOk_whenTheStatusIs200() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponse.class,
                                "cancel-copilot-seat-assignment-for-enterprise-teams-response.json")));

        final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResult result =
                api().cancelCopilotSeatsForEnterpriseTeams(
                                "enterprise",
                                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResult.Ok(
                            CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsResponse()));
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/copilot/billing/selected_enterprise_teams");
        });
    }

    @Test
    void cancelCopilotSeatsForEnterpriseTeams_shouldReturnAccepted_whenTheStatusIs202() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        202,
                        FileUtils.readString(
                                GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse.class,
                                "cancel-copilot-seat-assignment-for-enterprise-teams-accepted-response.json")));

        final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResult result =
                api().cancelCopilotSeatsForEnterpriseTeams(
                                "enterprise",
                                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResult.Accepted(
                            CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse()));
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/copilot/billing/selected_enterprise_teams");
        });
    }

    @Test
    void cancelCopilotSeatsForEnterpriseTeams_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().cancelCopilotSeatsForEnterpriseTeams(
                        "enterprise", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void cancelCopilotSeatsForEnterpriseTeams_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.cancelCopilotSeatsForEnterpriseTeams("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void cancelCopilotSeatsForEnterpriseTeams_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotUserManagementApi api = api();
        final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayload payload =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload();

        final Throwable thrown = catchThrowable(() -> api.cancelCopilotSeatsForEnterpriseTeams(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addCopilotSeatsForEnterpriseUsers_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addCopilotSeatsForEnterpriseUsers(
                "enterprise", CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addCopilotSeatsForEnterpriseUsers_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addCopilotSeatsForEnterpriseUsers(
                "enterprise", CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addCopilotSeatsForEnterpriseUsers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubAddCopilotSeatsForEnterpriseUsersResponse.class,
                                "add-copilot-seats-for-enterprise-users-response.json")));

        final GitHubAddCopilotSeatsForEnterpriseUsersResponse result = api().addCopilotSeatsForEnterpriseUsers(
                        "enterprise", CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/copilot/billing/selected_users");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_usernames\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addCopilotSeatsForEnterpriseUsers_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addCopilotSeatsForEnterpriseUsers(
                        "enterprise", CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addCopilotSeatsForEnterpriseUsers_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addCopilotSeatsForEnterpriseUsers("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addCopilotSeatsForEnterpriseUsers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotUserManagementApi api = api();
        final GitHubAddCopilotSeatsForEnterpriseUsersPayload payload =
                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersPayload();

        final Throwable thrown = catchThrowable(() -> api.addCopilotSeatsForEnterpriseUsers(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cancelCopilotSeatsForEnterpriseUsers_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.cancelCopilotSeatsForEnterpriseUsers(
                "enterprise", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void cancelCopilotSeatsForEnterpriseUsers_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.cancelCopilotSeatsForEnterpriseUsers(
                "enterprise", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void cancelCopilotSeatsForEnterpriseUsers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponse.class,
                                "cancel-copilot-seat-assignment-for-enterprise-users-response.json")));

        final GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponse result =
                api().cancelCopilotSeatsForEnterpriseUsers(
                                "enterprise",
                                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/copilot/billing/selected_users");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_usernames\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void cancelCopilotSeatsForEnterpriseUsers_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().cancelCopilotSeatsForEnterpriseUsers(
                        "enterprise", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void cancelCopilotSeatsForEnterpriseUsers_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.cancelCopilotSeatsForEnterpriseUsers("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void cancelCopilotSeatsForEnterpriseUsers_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotUserManagementApi api = api();
        final GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayload payload =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersPayload();

        final Throwable thrown = catchThrowable(() -> api.cancelCopilotSeatsForEnterpriseUsers(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCopilotSeatDetailsForEnterpriseUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getCopilotSeatDetailsForEnterpriseUser("enterprise", "username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCopilotSeatDetailsForEnterpriseUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotUserManagementApi otherFlavor =
                new GitHubCopilotUserManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getCopilotSeatDetailsForEnterpriseUser("enterprise", "username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCopilotSeatDetailsForEnterpriseUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetCopilotSeatDetailsForEnterpriseUserResponse.class,
                                "get-copilot-seat-details-for-enterprise-user-response.json")));

        final Optional<GitHubGetCopilotSeatDetailsForEnterpriseUserResponse> result =
                api().getCopilotSeatDetailsForEnterpriseUser("enterprise", "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotCatalogFixtures.getCopilotSeatDetailsForEnterpriseUserResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/members/username/copilot");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCopilotSeatDetailsForEnterpriseUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetCopilotSeatDetailsForEnterpriseUserResponse> result =
                api().getCopilotSeatDetailsForEnterpriseUser("enterprise", "username");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCopilotSeatDetailsForEnterpriseUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotUserManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCopilotSeatDetailsForEnterpriseUser(value, "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
