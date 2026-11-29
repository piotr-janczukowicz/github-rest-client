package io.github.piotr_janczukowicz.github.api.actions;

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
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubActionsConcurrencyGroupsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsConcurrencyGroupsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsConcurrencyGroupsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listConcurrencyGroupsForRepository_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/concurrency_groups",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubConcurrencyGroupList.class, "concurrency-group-list.json"))
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/actions/concurrency_groups?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubConcurrencyGroupList.class, "concurrency-group-list.json")));

        final List<GitHubConcurrencyGroupListEntry> items = call(
                api -> api.listConcurrencyGroupsForRepository("owner", "repo").all());

        final List<GitHubConcurrencyGroupListEntry> once =
                ActionsCatalogFixtures.concurrencyGroupList().concurrencyGroups();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/concurrency_groups", 2);
    }

    @Test
    void getConcurrencyGroupForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/concurrency_groups/concurrency_group_name",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubConcurrencyGroup.class, "concurrency-group.json")));

        final Optional<GitHubConcurrencyGroup> result =
                call(api -> api.getConcurrencyGroupForRepository("owner", "repo", "concurrency_group_name"));

        assertThat(result).contains(ActionsCatalogFixtures.concurrencyGroup());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/concurrency_groups/concurrency_group_name");
        HTTP.verifyNoQueryParam(
                GET, "/repos/owner/repo/actions/concurrency_groups/concurrency_group_name", "ahead_of_run");
        HTTP.verifyNoQueryParam(
                GET, "/repos/owner/repo/actions/concurrency_groups/concurrency_group_name", "ahead_of_job");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/concurrency_groups/concurrency_group_name");
    }

    @Test
    void getConcurrencyGroupForRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/concurrency_groups/concurrency_group_name",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubConcurrencyGroup> result =
                call(api -> api.getConcurrencyGroupForRepository("owner", "repo", "concurrency_group_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/concurrency_groups/concurrency_group_name");
    }

    @Test
    void listConcurrencyGroupsForWorkflowRun_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runs/3000000000/concurrency_groups",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubConcurrencyGroupRunList.class, "concurrency-group-run-list.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/actions/runs/3000000000/concurrency_groups?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubConcurrencyGroupRunList.class, "concurrency-group-run-list.json")));

        final List<GitHubConcurrencyGroupRunListEntry> items =
                call(api -> api.listConcurrencyGroupsForWorkflowRun("owner", "repo", 3_000_000_000L)
                        .all());

        final List<GitHubConcurrencyGroupRunListEntry> once =
                ActionsCatalogFixtures.concurrencyGroupRunList().concurrencyGroups();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs/3000000000/concurrency_groups", 2);
    }
}
