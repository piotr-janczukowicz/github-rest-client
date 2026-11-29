package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCopilotUserManagementApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotUserManagementApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotUserManagementApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getCopilotOrganizationDetails_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/billing",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotOrganizationDetails.class, "copilot-organization-details.json")));

        final GitHubCopilotOrganizationDetails result = call(api -> api.getCopilotOrganizationDetails("org"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.copilotOrganizationDetails());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/billing");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/billing");
    }

    @Test
    void getCopilotOrganizationDetails_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/billing", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUserManagementApi, Object> request =
                api -> api.getCopilotOrganizationDetails("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/billing");
    }

    @Test
    void listCopilotSeats_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/copilot/billing/seats",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubListCopilotSeatsResponse.class, "list-copilot-seats-response.json"))
                        .header("Link", "<" + base + "/orgs/org/copilot/billing/seats?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListCopilotSeatsResponse.class, "list-copilot-seats-response.json")));

        final List<GitHubCopilotSeatDetails> items =
                call(api -> api.listCopilotSeats("org").all());

        final List<GitHubCopilotSeatDetails> once =
                CopilotCatalogFixtures.listCopilotSeatsResponse().seats();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/billing/seats", 2);
    }

    @Test
    void addCopilotSeatsForTeams_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/copilot/billing/selected_teams",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubAddCopilotSeatsForTeamsResponse.class, "add-copilot-seats-for-teams-response.json")));

        final GitHubAddCopilotSeatsForTeamsResponse result = call(
                api -> api.addCopilotSeatsForTeams("org", CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.addCopilotSeatsForTeamsResponse());
        HTTP.verifyRequested(POST, "/orgs/org/copilot/billing/selected_teams");
        HTTP.verifyBody(
                POST,
                "/orgs/org/copilot/billing/selected_teams",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/copilot/billing/selected_teams", "Content-Type", "application/json");
    }

    @Test
    void addCopilotSeatsForTeams_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/copilot/billing/selected_teams", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUserManagementApi, Object> request =
                api -> api.addCopilotSeatsForTeams("org", CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/copilot/billing/selected_teams");
    }

    @Test
    void cancelCopilotSeatAssignmentForTeams_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/copilot/billing/selected_teams",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCancelCopilotSeatAssignmentForTeamsResponse.class,
                        "cancel-copilot-seat-assignment-for-teams-response.json")));

        final GitHubCancelCopilotSeatAssignmentForTeamsResponse result =
                call(api -> api.cancelCopilotSeatAssignmentForTeams(
                        "org", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsResponse());
        HTTP.verifyRequested(DELETE, "/orgs/org/copilot/billing/selected_teams");
        HTTP.verifyBody(
                DELETE,
                "/orgs/org/copilot/billing/selected_teams",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload()));
        HTTP.verifyHeader(DELETE, "/orgs/org/copilot/billing/selected_teams", "Content-Type", "application/json");
    }

    @Test
    void cancelCopilotSeatAssignmentForTeams_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/copilot/billing/selected_teams", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUserManagementApi, Object> request =
                api -> api.cancelCopilotSeatAssignmentForTeams(
                        "org", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/copilot/billing/selected_teams");
    }

    @Test
    void addCopilotSeatsForUsers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/copilot/billing/selected_users",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubAddCopilotSeatsForUsersResponse.class, "add-copilot-seats-for-users-response.json")));

        final GitHubAddCopilotSeatsForUsersResponse result = call(
                api -> api.addCopilotSeatsForUsers("org", CopilotCatalogFixtures.addCopilotSeatsForUsersPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.addCopilotSeatsForUsersResponse());
        HTTP.verifyRequested(POST, "/orgs/org/copilot/billing/selected_users");
        HTTP.verifyBody(
                POST,
                "/orgs/org/copilot/billing/selected_users",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.addCopilotSeatsForUsersPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/copilot/billing/selected_users", "Content-Type", "application/json");
    }

    @Test
    void addCopilotSeatsForUsers_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/copilot/billing/selected_users", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUserManagementApi, Object> request =
                api -> api.addCopilotSeatsForUsers("org", CopilotCatalogFixtures.addCopilotSeatsForUsersPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/copilot/billing/selected_users");
    }

    @Test
    void cancelCopilotSeatAssignmentForUsers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/copilot/billing/selected_users",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCancelCopilotSeatAssignmentForUsersResponse.class,
                        "cancel-copilot-seat-assignment-for-users-response.json")));

        final GitHubCancelCopilotSeatAssignmentForUsersResponse result =
                call(api -> api.cancelCopilotSeatAssignmentForUsers(
                        "org", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersResponse());
        HTTP.verifyRequested(DELETE, "/orgs/org/copilot/billing/selected_users");
        HTTP.verifyBody(
                DELETE,
                "/orgs/org/copilot/billing/selected_users",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload()));
        HTTP.verifyHeader(DELETE, "/orgs/org/copilot/billing/selected_users", "Content-Type", "application/json");
    }

    @Test
    void cancelCopilotSeatAssignmentForUsers_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/copilot/billing/selected_users", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUserManagementApi, Object> request =
                api -> api.cancelCopilotSeatAssignmentForUsers(
                        "org", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/copilot/billing/selected_users");
    }

    @Test
    void getCopilotSeatDetailsForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/members/username/copilot",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCopilotSeatDetails.class, "copilot-seat-details.json")));

        final Optional<GitHubCopilotSeatDetails> result =
                call(api -> api.getCopilotSeatDetailsForUser("org", "username"));

        assertThat(result).contains(CopilotCatalogFixtures.copilotSeatDetails());
        HTTP.verifyRequested(GET, "/orgs/org/members/username/copilot");
        HTTP.verifyAbsentBody(GET, "/orgs/org/members/username/copilot");
    }

    @Test
    void getCopilotSeatDetailsForUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/members/username/copilot", GitHubApiStubSupport.notFound());

        final Optional<GitHubCopilotSeatDetails> result =
                call(api -> api.getCopilotSeatDetailsForUser("org", "username"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/members/username/copilot");
    }

    @Test
    void listCopilotSeatsForEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/billing/seats",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubListCopilotSeatsForEnterpriseResponse.class,
                                "list-copilot-seats-for-enterprise-response.json"))
                        .header(
                                "Link",
                                "<" + base + "/enterprises/enterprise/copilot/billing/seats?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListCopilotSeatsForEnterpriseResponse.class,
                        "list-copilot-seats-for-enterprise-response.json")));

        final List<GitHubCopilotSeatDetails> items =
                call(api -> api.listCopilotSeatsForEnterprise("enterprise").all());

        final List<GitHubCopilotSeatDetails> once =
                CopilotCatalogFixtures.listCopilotSeatsForEnterpriseResponse().seats();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/billing/seats", 2);
    }

    @Test
    void addCopilotSeatsForEnterpriseTeams_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/copilot/billing/selected_enterprise_teams",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubAddCopilotSeatsForEnterpriseTeamsResponse.class,
                        "add-copilot-seats-for-enterprise-teams-response.json")));

        final GitHubAddCopilotSeatsForEnterpriseTeamsResponse result =
                call(api -> api.addCopilotSeatsForEnterpriseTeams(
                        "enterprise", CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsResponse());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/copilot/billing/selected_enterprise_teams");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/copilot/billing/selected_enterprise_teams",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/copilot/billing/selected_enterprise_teams",
                "Content-Type",
                "application/json");
    }

    @Test
    void addCopilotSeatsForEnterpriseTeams_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/copilot/billing/selected_enterprise_teams",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUserManagementApi, Object> request = api -> api.addCopilotSeatsForEnterpriseTeams(
                "enterprise", CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/copilot/billing/selected_enterprise_teams");
    }

    @Test
    void cancelCopilotSeatsForEnterpriseTeams_shouldReturnOk_whenTheStatusIs200() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/copilot/billing/selected_enterprise_teams",
                StubHttpServer.status(200)
                        .header("Content-Type", "application/json")
                        .body((FileUtils.readString(
                                        GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponse.class,
                                        "cancel-copilot-seat-assignment-for-enterprise-teams-response.json"))
                                .getBytes(StandardCharsets.UTF_8)));

        final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResult result =
                call(api -> api.cancelCopilotSeatsForEnterpriseTeams(
                        "enterprise", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload()));

        assertThat(result)
                .isEqualTo(new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResult.Ok(
                        CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsResponse()));
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/copilot/billing/selected_enterprise_teams");
        HTTP.verifyBody(
                DELETE,
                "/enterprises/enterprise/copilot/billing/selected_enterprise_teams",
                GitHubApiStubSupport.json(
                        CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload()));
        HTTP.verifyHeader(
                DELETE,
                "/enterprises/enterprise/copilot/billing/selected_enterprise_teams",
                "Content-Type",
                "application/json");
    }

    @Test
    void cancelCopilotSeatsForEnterpriseTeams_shouldReturnAccepted_whenTheStatusIs202() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/copilot/billing/selected_enterprise_teams",
                StubHttpServer.status(202)
                        .header("Content-Type", "application/json")
                        .body((FileUtils.readString(
                                        GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse.class,
                                        "cancel-copilot-seat-assignment-for-enterprise-teams-accepted-response.json"))
                                .getBytes(StandardCharsets.UTF_8)));

        final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResult result =
                call(api -> api.cancelCopilotSeatsForEnterpriseTeams(
                        "enterprise", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload()));

        assertThat(result)
                .isEqualTo(new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResult.Accepted(
                        CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse()));
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/copilot/billing/selected_enterprise_teams");
        HTTP.verifyBody(
                DELETE,
                "/enterprises/enterprise/copilot/billing/selected_enterprise_teams",
                GitHubApiStubSupport.json(
                        CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload()));
        HTTP.verifyHeader(
                DELETE,
                "/enterprises/enterprise/copilot/billing/selected_enterprise_teams",
                "Content-Type",
                "application/json");
    }

    @Test
    void cancelCopilotSeatsForEnterpriseTeams_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/copilot/billing/selected_enterprise_teams",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUserManagementApi, Object> request =
                api -> api.cancelCopilotSeatsForEnterpriseTeams(
                        "enterprise", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/copilot/billing/selected_enterprise_teams");
    }

    @Test
    void addCopilotSeatsForEnterpriseUsers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/copilot/billing/selected_users",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubAddCopilotSeatsForEnterpriseUsersResponse.class,
                        "add-copilot-seats-for-enterprise-users-response.json")));

        final GitHubAddCopilotSeatsForEnterpriseUsersResponse result =
                call(api -> api.addCopilotSeatsForEnterpriseUsers(
                        "enterprise", CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersResponse());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/copilot/billing/selected_users");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/copilot/billing/selected_users",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersPayload()));
        HTTP.verifyHeader(
                POST, "/enterprises/enterprise/copilot/billing/selected_users", "Content-Type", "application/json");
    }

    @Test
    void addCopilotSeatsForEnterpriseUsers_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/copilot/billing/selected_users", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUserManagementApi, Object> request = api -> api.addCopilotSeatsForEnterpriseUsers(
                "enterprise", CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/copilot/billing/selected_users");
    }

    @Test
    void cancelCopilotSeatsForEnterpriseUsers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/copilot/billing/selected_users",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponse.class,
                        "cancel-copilot-seat-assignment-for-enterprise-users-response.json")));

        final GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponse result =
                call(api -> api.cancelCopilotSeatsForEnterpriseUsers(
                        "enterprise", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersResponse());
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/copilot/billing/selected_users");
        HTTP.verifyBody(
                DELETE,
                "/enterprises/enterprise/copilot/billing/selected_users",
                GitHubApiStubSupport.json(
                        CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersPayload()));
        HTTP.verifyHeader(
                DELETE, "/enterprises/enterprise/copilot/billing/selected_users", "Content-Type", "application/json");
    }

    @Test
    void cancelCopilotSeatsForEnterpriseUsers_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/copilot/billing/selected_users", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotUserManagementApi, Object> request =
                api -> api.cancelCopilotSeatsForEnterpriseUsers(
                        "enterprise", CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/copilot/billing/selected_users");
    }

    @Test
    void getCopilotSeatDetailsForEnterpriseUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/members/username/copilot",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetCopilotSeatDetailsForEnterpriseUserResponse.class,
                        "get-copilot-seat-details-for-enterprise-user-response.json")));

        final Optional<GitHubGetCopilotSeatDetailsForEnterpriseUserResponse> result =
                call(api -> api.getCopilotSeatDetailsForEnterpriseUser("enterprise", "username"));

        assertThat(result).contains(CopilotCatalogFixtures.getCopilotSeatDetailsForEnterpriseUserResponse());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/members/username/copilot");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/members/username/copilot");
    }

    @Test
    void getCopilotSeatDetailsForEnterpriseUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/members/username/copilot", GitHubApiStubSupport.notFound());

        final Optional<GitHubGetCopilotSeatDetailsForEnterpriseUserResponse> result =
                call(api -> api.getCopilotSeatDetailsForEnterpriseUser("enterprise", "username"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/members/username/copilot");
    }
}
