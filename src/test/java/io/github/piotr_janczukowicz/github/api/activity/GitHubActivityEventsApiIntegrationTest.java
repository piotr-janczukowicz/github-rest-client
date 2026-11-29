package io.github.piotr_janczukowicz.github.api.activity;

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
class GitHubActivityEventsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActivityEventsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActivityEventsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listPublicEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/events",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]")
                        .header("Link", "<" + base + "/events?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final List<GitHubEvent> items = call(api -> api.listPublicEvents().all());

        assertThat(items).containsExactly(ActivityCatalogFixtures.event(), ActivityCatalogFixtures.event());
        HTTP.verifyRequested(GET, "/events", 2);
    }

    @Test
    void listPublicEventsForRepoNetwork_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/networks/owner/repo/events",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]")
                        .header("Link", "<" + base + "/networks/owner/repo/events?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final List<GitHubEvent> items =
                call(api -> api.listPublicEventsForRepoNetwork("owner", "repo").all());

        assertThat(items).containsExactly(ActivityCatalogFixtures.event(), ActivityCatalogFixtures.event());
        HTTP.verifyRequested(GET, "/networks/owner/repo/events", 2);
    }

    @Test
    void listPublicOrgEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/events",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/events?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final List<GitHubEvent> items =
                call(api -> api.listPublicOrgEvents("org").all());

        assertThat(items).containsExactly(ActivityCatalogFixtures.event(), ActivityCatalogFixtures.event());
        HTTP.verifyRequested(GET, "/orgs/org/events", 2);
    }

    @Test
    void listRepoEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/events",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/events?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final List<GitHubEvent> items =
                call(api -> api.listRepoEvents("owner", "repo").all());

        assertThat(items).containsExactly(ActivityCatalogFixtures.event(), ActivityCatalogFixtures.event());
        HTTP.verifyRequested(GET, "/repos/owner/repo/events", 2);
    }

    @Test
    void listEventsForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/events",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]")
                        .header("Link", "<" + base + "/users/username/events?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final List<GitHubEvent> items =
                call(api -> api.listEventsForAuthenticatedUser("username").all());

        assertThat(items).containsExactly(ActivityCatalogFixtures.event(), ActivityCatalogFixtures.event());
        HTTP.verifyRequested(GET, "/users/username/events", 2);
    }

    @Test
    void listOrgEventsForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/events/orgs/org",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]")
                        .header("Link", "<" + base + "/users/username/events/orgs/org?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final List<GitHubEvent> items = call(
                api -> api.listOrgEventsForAuthenticatedUser("username", "org").all());

        assertThat(items).containsExactly(ActivityCatalogFixtures.event(), ActivityCatalogFixtures.event());
        HTTP.verifyRequested(GET, "/users/username/events/orgs/org", 2);
    }

    @Test
    void listPublicEventsForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/events/public",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]")
                        .header("Link", "<" + base + "/users/username/events/public?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final List<GitHubEvent> items =
                call(api -> api.listPublicEventsForUser("username").all());

        assertThat(items).containsExactly(ActivityCatalogFixtures.event(), ActivityCatalogFixtures.event());
        HTTP.verifyRequested(GET, "/users/username/events/public", 2);
    }

    @Test
    void listReceivedEventsForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/received_events",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]")
                        .header("Link", "<" + base + "/users/username/received_events?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final List<GitHubEvent> items =
                call(api -> api.listReceivedEventsForUser("username").all());

        assertThat(items).containsExactly(ActivityCatalogFixtures.event(), ActivityCatalogFixtures.event());
        HTTP.verifyRequested(GET, "/users/username/received_events", 2);
    }

    @Test
    void listReceivedPublicEventsForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/received_events/public",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]")
                        .header("Link", "<" + base + "/users/username/received_events/public?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final List<GitHubEvent> items =
                call(api -> api.listReceivedPublicEventsForUser("username").all());

        assertThat(items).containsExactly(ActivityCatalogFixtures.event(), ActivityCatalogFixtures.event());
        HTTP.verifyRequested(GET, "/users/username/received_events/public", 2);
    }
}
