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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubIssuesTimelineApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubIssuesTimelineApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubIssuesTimelineApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listEventsForTimeline_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/timeline",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubTimelineEvent.class, "timeline-event.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/issues/3000000000/timeline?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubTimelineEvent.class, "timeline-event.json") + "]"));

        final List<GitHubTimelineEvent> items = call(api ->
                api.listEventsForTimeline("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(IssuesCatalogFixtures.timelineEvent(), IssuesCatalogFixtures.timelineEvent());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/timeline", 2);
    }
}
