package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAssignments_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/teams/enterprise-team/organizations",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/teams/enterprise-team/organizations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final List<GitHubOrganizationSimple> items =
                call(api -> api.getAssignments("enterprise", "enterprise-team").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.organizationSimple(), CommonCatalogFixtures.organizationSimple());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/teams/enterprise-team/organizations", 2);
    }

    @Test
    void bulkAdd_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/organizations/add",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final List<GitHubOrganizationSimple> result = call(api -> api.bulkAdd(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamOrganizationsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.organizationSimple());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/teams/enterprise-team/organizations/add");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/organizations/add",
                GitHubApiStubSupport.json(EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamOrganizationsPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/organizations/add",
                "Content-Type",
                "application/json");
    }

    @Test
    void bulkRemove_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/organizations/remove",
                GitHubApiStubSupport.noContent());

        run(api -> api.bulkRemove(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamOrganizationsPayload()));

        HTTP.verifyRequested(POST, "/enterprises/enterprise/teams/enterprise-team/organizations/remove");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/organizations/remove",
                GitHubApiStubSupport.json(
                        EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamOrganizationsPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/organizations/remove",
                "Content-Type",
                "application/json");
    }

    @Test
    void bulkRemove_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/organizations/remove",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi> request = api -> api.bulkRemove(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamOrganizationsPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/teams/enterprise-team/organizations/remove");
    }

    @Test
    void getAssignment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/teams/enterprise-team/organizations/org",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json")));

        final Optional<GitHubOrganizationSimple> result =
                call(api -> api.getAssignment("enterprise", "enterprise-team", "org"));

        assertThat(result).contains(CommonCatalogFixtures.organizationSimple());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/teams/enterprise-team/organizations/org");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/teams/enterprise-team/organizations/org");
    }

    @Test
    void getAssignment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/teams/enterprise-team/organizations/org",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubOrganizationSimple> result =
                call(api -> api.getAssignment("enterprise", "enterprise-team", "org"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/teams/enterprise-team/organizations/org");
    }

    @Test
    void add_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/teams/enterprise-team/organizations/org",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json")));

        final GitHubOrganizationSimple result = call(api -> api.add("enterprise", "enterprise-team", "org"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.organizationSimple());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/teams/enterprise-team/organizations/org");
        HTTP.verifyAbsentBody(PUT, "/enterprises/enterprise/teams/enterprise-team/organizations/org");
    }

    @Test
    void add_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/teams/enterprise-team/organizations/org",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi, Object> request =
                api -> api.add("enterprise", "enterprise-team", "org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/teams/enterprise-team/organizations/org");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/teams/enterprise-team/organizations/org",
                GitHubApiStubSupport.noContent());

        run(api -> api.delete("enterprise", "enterprise-team", "org"));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/teams/enterprise-team/organizations/org");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/teams/enterprise-team/organizations/org");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/teams/enterprise-team/organizations/org",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi> request =
                api -> api.delete("enterprise", "enterprise-team", "org");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/teams/enterprise-team/organizations/org");
    }
}
