package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubRepositoriesPlanningStatusesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubRepositoriesPlanningStatusesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubRepositoriesPlanningStatusesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listPlanningStatuses_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/planning-statuses",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPlanningStatus.class, "planning-status.json") + "]"));

        final List<GitHubPlanningStatus> result = call(api -> api.listPlanningStatuses("owner", "repo"));

        assertThat(result).containsExactly(RepositoriesCatalogFixtures.planningStatus());
        HTTP.verifyRequested(GET, "/repos/owner/repo/planning-statuses");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/planning-statuses");
    }
}
