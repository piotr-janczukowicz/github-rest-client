package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCopilotCodingAgentManagementApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotCodingAgentManagementApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotCodingAgentManagementApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCopilotCodingAgentManagementApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCopilotCodingAgentManagementApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void setEnterpriseCodingAgentPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/enterprises/enterprise/copilot/policies/coding_agent", GitHubApiStubSupport.noContent());

        run(api -> api.setEnterpriseCodingAgentPolicy(
                "enterprise", CopilotCatalogFixtures.setEnterpriseCodingAgentPolicyPayload()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/copilot/policies/coding_agent");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/copilot/policies/coding_agent",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.setEnterpriseCodingAgentPolicyPayload()));
        HTTP.verifyHeader(
                PUT, "/enterprises/enterprise/copilot/policies/coding_agent", "Content-Type", "application/json");
    }

    @Test
    void setEnterpriseCodingAgentPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/copilot/policies/coding_agent", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCodingAgentManagementApi> request = api -> api.setEnterpriseCodingAgentPolicy(
                "enterprise", CopilotCatalogFixtures.setEnterpriseCodingAgentPolicyPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/copilot/policies/coding_agent");
    }

    @Test
    void addOrganizationsToEnterpriseCodingAgentPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/copilot/policies/coding_agent/organizations",
                GitHubApiStubSupport.noContent());

        run(api -> api.addOrganizationsToEnterpriseCodingAgentPolicy(
                "enterprise", CopilotCatalogFixtures.addOrganizationsToEnterpriseCodingAgentPolicyPayload()));

        HTTP.verifyRequested(POST, "/enterprises/enterprise/copilot/policies/coding_agent/organizations");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/copilot/policies/coding_agent/organizations",
                GitHubApiStubSupport.json(
                        CopilotCatalogFixtures.addOrganizationsToEnterpriseCodingAgentPolicyPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/copilot/policies/coding_agent/organizations",
                "Content-Type",
                "application/json");
    }

    @Test
    void addOrganizationsToEnterpriseCodingAgentPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/copilot/policies/coding_agent/organizations",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCodingAgentManagementApi> request =
                api -> api.addOrganizationsToEnterpriseCodingAgentPolicy(
                        "enterprise", CopilotCatalogFixtures.addOrganizationsToEnterpriseCodingAgentPolicyPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/copilot/policies/coding_agent/organizations");
    }

    @Test
    void removeOrganizationsFromEnterpriseCodingAgentPolicy_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/copilot/policies/coding_agent/organizations",
                GitHubApiStubSupport.noContent());

        run(api -> api.removeOrganizationsFromEnterpriseCodingAgentPolicy(
                "enterprise", CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCodingAgentPolicyPayload()));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/copilot/policies/coding_agent/organizations");
        HTTP.verifyBody(
                DELETE,
                "/enterprises/enterprise/copilot/policies/coding_agent/organizations",
                GitHubApiStubSupport.json(
                        CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCodingAgentPolicyPayload()));
        HTTP.verifyHeader(
                DELETE,
                "/enterprises/enterprise/copilot/policies/coding_agent/organizations",
                "Content-Type",
                "application/json");
    }

    @Test
    void removeOrganizationsFromEnterpriseCodingAgentPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/copilot/policies/coding_agent/organizations",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCodingAgentManagementApi> request =
                api -> api.removeOrganizationsFromEnterpriseCodingAgentPolicy(
                        "enterprise",
                        CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCodingAgentPolicyPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/copilot/policies/coding_agent/organizations");
    }

    @Test
    void setEnterpriseCopilotInTheCloudPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT, "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud", GitHubApiStubSupport.noContent());

        run(api -> api.setEnterpriseCopilotInTheCloudPolicy(
                "enterprise", CopilotCatalogFixtures.setEnterpriseCopilotInTheCloudPolicyPayload()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.setEnterpriseCopilotInTheCloudPolicyPayload()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud",
                "Content-Type",
                "application/json");
    }

    @Test
    void setEnterpriseCopilotInTheCloudPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCodingAgentManagementApi> request =
                api -> api.setEnterpriseCopilotInTheCloudPolicy(
                        "enterprise", CopilotCatalogFixtures.setEnterpriseCopilotInTheCloudPolicyPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud");
    }

    @Test
    void addOrganizationsToEnterpriseCopilotInTheCloudPolicy_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations",
                GitHubApiStubSupport.noContent());

        run(api -> api.addOrganizationsToEnterpriseCopilotInTheCloudPolicy(
                "enterprise", CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload()));

        HTTP.verifyRequested(POST, "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations",
                GitHubApiStubSupport.json(
                        CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations",
                "Content-Type",
                "application/json");
    }

    @Test
    void addOrganizationsToEnterpriseCopilotInTheCloudPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCodingAgentManagementApi> request =
                api -> api.addOrganizationsToEnterpriseCopilotInTheCloudPolicy(
                        "enterprise",
                        CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations");
    }

    @Test
    void removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations",
                GitHubApiStubSupport.noContent());

        run(api -> api.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy(
                "enterprise",
                CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload()));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations");
        HTTP.verifyBody(
                DELETE,
                "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations",
                GitHubApiStubSupport.json(
                        CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload()));
        HTTP.verifyHeader(
                DELETE,
                "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations",
                "Content-Type",
                "application/json");
    }

    @Test
    void removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCodingAgentManagementApi> request =
                api -> api.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy(
                        "enterprise",
                        CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations");
    }

    @Test
    void getCopilotCodingAgentPermissionsOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/coding-agent/permissions",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetCopilotCodingAgentPermissionsOrganizationResponse.class,
                        "get-copilot-coding-agent-permissions-organization-response.json")));

        final GitHubGetCopilotCodingAgentPermissionsOrganizationResponse result =
                call(api -> api.getCopilotCodingAgentPermissionsOrganization("org"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.getCopilotCodingAgentPermissionsOrganizationResponse());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/coding-agent/permissions");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/coding-agent/permissions");
    }

    @Test
    void getCopilotCodingAgentPermissionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/coding-agent/permissions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotCodingAgentManagementApi, Object> request =
                api -> api.getCopilotCodingAgentPermissionsOrganization("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/coding-agent/permissions");
    }

    @Test
    void setCopilotCodingAgentPermissionsOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/copilot/coding-agent/permissions", GitHubApiStubSupport.noContent());

        run(api -> api.setCopilotCodingAgentPermissionsOrganization(
                "org", CopilotCatalogFixtures.setCopilotCodingAgentPermissionsOrganizationPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/copilot/coding-agent/permissions");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/copilot/coding-agent/permissions",
                GitHubApiStubSupport.json(
                        CopilotCatalogFixtures.setCopilotCodingAgentPermissionsOrganizationPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/copilot/coding-agent/permissions", "Content-Type", "application/json");
    }

    @Test
    void setCopilotCodingAgentPermissionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/copilot/coding-agent/permissions", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCodingAgentManagementApi> request =
                api -> api.setCopilotCodingAgentPermissionsOrganization(
                        "org", CopilotCatalogFixtures.setCopilotCodingAgentPermissionsOrganizationPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/copilot/coding-agent/permissions");
    }

    @Test
    void listCopilotCodingAgentSelectedRepositoriesForOrganization_shouldReadTheNextPage_whenTheResponseNamesIt()
            throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/copilot/coding-agent/permissions/repositories",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse.class,
                                "list-copilot-coding-agent-selected-repositories-for-organization-response.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/copilot/coding-agent/permissions/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse.class,
                        "list-copilot-coding-agent-selected-repositories-for-organization-response.json")));

        final List<GitHubMinimalRepository> items =
                call(api -> api.listCopilotCodingAgentSelectedRepositoriesForOrganization("org")
                        .all());

        final List<GitHubMinimalRepository> once =
                CopilotCatalogFixtures.listCopilotCodingAgentSelectedRepositoriesForOrganizationResponse()
                        .repositories();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/coding-agent/permissions/repositories", 2);
    }

    @Test
    void setCopilotCodingAgentSelectedRepositoriesForOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PUT, "/orgs/org/copilot/coding-agent/permissions/repositories", GitHubApiStubSupport.noContent());

        run(api -> api.setCopilotCodingAgentSelectedRepositoriesForOrganization(
                "org", CopilotCatalogFixtures.setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/copilot/coding-agent/permissions/repositories");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/copilot/coding-agent/permissions/repositories",
                GitHubApiStubSupport.json(
                        CopilotCatalogFixtures.setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload()));
        HTTP.verifyHeader(
                PUT, "/orgs/org/copilot/coding-agent/permissions/repositories", "Content-Type", "application/json");
    }

    @Test
    void setCopilotCodingAgentSelectedRepositoriesForOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/copilot/coding-agent/permissions/repositories", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCodingAgentManagementApi> request =
                api -> api.setCopilotCodingAgentSelectedRepositoriesForOrganization(
                        "org",
                        CopilotCatalogFixtures.setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/copilot/coding-agent/permissions/repositories");
    }

    @Test
    void enableCopilotCodingAgentForRepositoryInOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/copilot/coding-agent/permissions/repositories/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.enableCopilotCodingAgentForRepositoryInOrganization("org", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/orgs/org/copilot/coding-agent/permissions/repositories/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/copilot/coding-agent/permissions/repositories/3000000000");
    }

    @Test
    void enableCopilotCodingAgentForRepositoryInOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/orgs/org/copilot/coding-agent/permissions/repositories/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCodingAgentManagementApi> request =
                api -> api.enableCopilotCodingAgentForRepositoryInOrganization("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/copilot/coding-agent/permissions/repositories/3000000000");
    }

    @Test
    void disableCopilotCodingAgentForRepositoryInOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/copilot/coding-agent/permissions/repositories/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.disableCopilotCodingAgentForRepositoryInOrganization("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/copilot/coding-agent/permissions/repositories/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/copilot/coding-agent/permissions/repositories/3000000000");
    }

    @Test
    void disableCopilotCodingAgentForRepositoryInOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/orgs/org/copilot/coding-agent/permissions/repositories/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCodingAgentManagementApi> request =
                api -> api.disableCopilotCodingAgentForRepositoryInOrganization("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/copilot/coding-agent/permissions/repositories/3000000000");
    }
}
