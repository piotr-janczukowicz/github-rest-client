package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminOrgsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminOrgsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminOrgsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void createOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/admin/organizations",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json")));

        final GitHubOrganizationSimple result =
                call(api -> api.createOrg(EnterpriseAdminCatalogFixtures.createOrgPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.organizationSimple());
        HTTP.verifyRequested(POST, "/admin/organizations");
        HTTP.verifyBody(
                POST,
                "/admin/organizations",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.createOrgPayload()));
        HTTP.verifyHeader(POST, "/admin/organizations", "Content-Type", "application/json");
    }

    @Test
    void createOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/admin/organizations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminOrgsApi, Object> request =
                api -> api.createOrg(EnterpriseAdminCatalogFixtures.createOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/admin/organizations");
    }

    @Test
    void updateOrgName_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/admin/organizations/org",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubUpdateOrgName.class, "update-org-name.json")));

        final GitHubUpdateOrgName result =
                call(api -> api.updateOrgName("org", EnterpriseAdminCatalogFixtures.updateOrgNamePayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.updateOrgName());
        HTTP.verifyRequested(PATCH, "/admin/organizations/org");
        HTTP.verifyBody(
                PATCH,
                "/admin/organizations/org",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateOrgNamePayload()));
        HTTP.verifyHeader(PATCH, "/admin/organizations/org", "Content-Type", "application/json");
    }

    @Test
    void updateOrgName_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/admin/organizations/org", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminOrgsApi, Object> request =
                api -> api.updateOrgName("org", EnterpriseAdminCatalogFixtures.updateOrgNamePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/admin/organizations/org");
    }
}
