package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDependabotRepositoryAccessApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDependabotRepositoryAccessApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDependabotRepositoryAccessApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubDependabotRepositoryAccessApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubDependabotRepositoryAccessApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void repositoryAccessForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/dependabot/repository-access",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubDependabotRepositoryAccessDetails.class, "dependabot-repository-access-details.json")));

        final GitHubDependabotRepositoryAccessDetails result =
                call(api -> api.repositoryAccessForEnterprise("enterprise"));

        assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotRepositoryAccessDetails());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/dependabot/repository-access");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/dependabot/repository-access", "page");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/dependabot/repository-access", "per_page");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/dependabot/repository-access");
    }

    @Test
    void repositoryAccessForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/dependabot/repository-access", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependabotRepositoryAccessApi, Object> request =
                api -> api.repositoryAccessForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/dependabot/repository-access");
    }

    @Test
    void updateRepositoryAccessForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/enterprises/enterprise/dependabot/repository-access", GitHubApiStubSupport.noContent());

        run(api -> api.updateRepositoryAccessForEnterprise(
                "enterprise", DependabotCatalogFixtures.updateRepositoryAccessPayload()));

        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/dependabot/repository-access");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/dependabot/repository-access",
                GitHubApiStubSupport.json(DependabotCatalogFixtures.updateRepositoryAccessPayload()));
        HTTP.verifyHeader(
                PATCH, "/enterprises/enterprise/dependabot/repository-access", "Content-Type", "application/json");
    }

    @Test
    void updateRepositoryAccessForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/dependabot/repository-access", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubDependabotRepositoryAccessApi> request = api -> api.updateRepositoryAccessForEnterprise(
                "enterprise", DependabotCatalogFixtures.updateRepositoryAccessPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/dependabot/repository-access");
    }

    @Test
    void setRepositoryAccessDefaultLevelForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/dependabot/repository-access/default-level",
                GitHubApiStubSupport.noContent());

        run(api -> api.setRepositoryAccessDefaultLevelForEnterprise(
                "enterprise", DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/dependabot/repository-access/default-level");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/dependabot/repository-access/default-level",
                GitHubApiStubSupport.json(DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/dependabot/repository-access/default-level",
                "Content-Type",
                "application/json");
    }

    @Test
    void setRepositoryAccessDefaultLevelForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/dependabot/repository-access/default-level",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubDependabotRepositoryAccessApi> request =
                api -> api.setRepositoryAccessDefaultLevelForEnterprise(
                        "enterprise", DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/dependabot/repository-access/default-level");
    }

    @Test
    void repositoryAccessForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/dependabot/repository-access",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubDependabotRepositoryAccessDetails.class, "dependabot-repository-access-details.json")));

        final GitHubDependabotRepositoryAccessDetails result = call(api -> api.repositoryAccessForOrg("org"));

        assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotRepositoryAccessDetails());
        HTTP.verifyRequested(GET, "/orgs/org/dependabot/repository-access");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/dependabot/repository-access", "page");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/dependabot/repository-access", "per_page");
        HTTP.verifyAbsentBody(GET, "/orgs/org/dependabot/repository-access");
    }

    @Test
    void repositoryAccessForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/dependabot/repository-access", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependabotRepositoryAccessApi, Object> request =
                api -> api.repositoryAccessForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/dependabot/repository-access");
    }

    @Test
    void updateRepositoryAccessForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/orgs/org/dependabot/repository-access", GitHubApiStubSupport.noContent());

        run(api -> api.updateRepositoryAccessForOrg("org", DependabotCatalogFixtures.updateRepositoryAccessPayload()));

        HTTP.verifyRequested(PATCH, "/orgs/org/dependabot/repository-access");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/dependabot/repository-access",
                GitHubApiStubSupport.json(DependabotCatalogFixtures.updateRepositoryAccessPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/dependabot/repository-access", "Content-Type", "application/json");
    }

    @Test
    void updateRepositoryAccessForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/dependabot/repository-access", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubDependabotRepositoryAccessApi> request = api ->
                api.updateRepositoryAccessForOrg("org", DependabotCatalogFixtures.updateRepositoryAccessPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/dependabot/repository-access");
    }

    @Test
    void setRepositoryAccessDefaultLevel_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/dependabot/repository-access/default-level", GitHubApiStubSupport.noContent());

        run(api -> api.setRepositoryAccessDefaultLevel(
                "org", DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/dependabot/repository-access/default-level");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/dependabot/repository-access/default-level",
                GitHubApiStubSupport.json(DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload()));
        HTTP.verifyHeader(
                PUT, "/orgs/org/dependabot/repository-access/default-level", "Content-Type", "application/json");
    }

    @Test
    void setRepositoryAccessDefaultLevel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/dependabot/repository-access/default-level", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubDependabotRepositoryAccessApi> request = api -> api.setRepositoryAccessDefaultLevel(
                "org", DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/dependabot/repository-access/default-level");
    }
}
