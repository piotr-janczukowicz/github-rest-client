package io.github.piotr_janczukowicz.github.api.dependabot;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDependabotUpdatesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDependabotUpdatesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDependabotUpdatesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void triggerVersionUpdate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/dependabot/updates",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDependabotUpdateJob.class, "dependabot-update-job.json")));

        final GitHubDependabotUpdateJob result = call(api ->
                api.triggerVersionUpdate("owner", "repo", DependabotCatalogFixtures.triggerVersionUpdatePayload()));

        assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotUpdateJob());
        HTTP.verifyRequested(POST, "/repos/owner/repo/dependabot/updates");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/dependabot/updates",
                GitHubApiStubSupport.json(DependabotCatalogFixtures.triggerVersionUpdatePayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/dependabot/updates", "Content-Type", "application/json");
    }

    @Test
    void triggerVersionUpdate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/dependabot/updates", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependabotUpdatesApi, Object> request = api ->
                api.triggerVersionUpdate("owner", "repo", DependabotCatalogFixtures.triggerVersionUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/dependabot/updates");
    }

    @Test
    void triggerMultiEcosystemGroupUpdate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/dependabot/updates/multi-ecosystem-groups/group_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubDependabotMultiEcosystemGroupUpdate.class,
                        "dependabot-multi-ecosystem-group-update.json")));

        final GitHubDependabotMultiEcosystemGroupUpdate result =
                call(api -> api.triggerMultiEcosystemGroupUpdate("owner", "repo", "group_name"));

        assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotMultiEcosystemGroupUpdate());
        HTTP.verifyRequested(POST, "/repos/owner/repo/dependabot/updates/multi-ecosystem-groups/group_name");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/dependabot/updates/multi-ecosystem-groups/group_name");
    }

    @Test
    void triggerMultiEcosystemGroupUpdate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/dependabot/updates/multi-ecosystem-groups/group_name",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependabotUpdatesApi, Object> request =
                api -> api.triggerMultiEcosystemGroupUpdate("owner", "repo", "group_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/dependabot/updates/multi-ecosystem-groups/group_name");
    }

    @Test
    void getUpdateJob_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/dependabot/updates/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDependabotUpdateJob.class, "dependabot-update-job.json")));

        final Optional<GitHubDependabotUpdateJob> result =
                call(api -> api.getUpdateJob("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(DependabotCatalogFixtures.dependabotUpdateJob());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dependabot/updates/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/dependabot/updates/3000000000");
    }

    @Test
    void getUpdateJob_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/dependabot/updates/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubDependabotUpdateJob> result =
                call(api -> api.getUpdateJob("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/dependabot/updates/3000000000");
    }
}
