package io.github.piotr_janczukowicz.github.api.issues;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubIssuesEventsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubIssuesEventsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubIssuesEventsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listEventsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/events",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubIssueEvent.class, "issue-event.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/issues/events?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIssueEvent.class, "issue-event.json") + "]"));

        final List<GitHubIssueEvent> items =
                call(api -> api.listEventsForRepo("owner", "repo").all());

        assertThat(items).containsExactly(IssuesCatalogFixtures.issueEvent(), IssuesCatalogFixtures.issueEvent());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/events", 2);
    }

    @Test
    void getEvent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/events/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueEvent.class, "issue-event.json")));

        final Optional<GitHubIssueEvent> result = call(api -> api.getEvent("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(IssuesCatalogFixtures.issueEvent());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/events/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/issues/events/3000000000");
    }

    @Test
    void getEvent_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/issues/events/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubIssueEvent> result = call(api -> api.getEvent("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/events/3000000000");
    }

    @Test
    void listEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/events",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubIssueEventForIssue.class, "issue-event-for-issue.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/issues/3000000000/events?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubIssueEventForIssue.class, "issue-event-for-issue.json") + "]"));

        final List<GitHubIssueEventForIssue> items =
                call(api -> api.listEvents("owner", "repo", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        IssuesCatalogFixtures.issueEventForIssue(), IssuesCatalogFixtures.issueEventForIssue());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/events", 2);
    }
}
