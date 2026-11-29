package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubOrganizationsApiInsightsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsApiInsightsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsApiInsightsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getRouteStatsByActor_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/insights/api/route-stats/installation/3000000000",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubApiInsightsRouteStat.class, "api-insights-route-stat.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/insights/api/route-stats/installation/3000000000?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubApiInsightsRouteStat.class, "api-insights-route-stat.json")
                                + "]"));

        final List<GitHubApiInsightsRouteStat> items = call(api -> api.getRouteStatsByActor(
                        "org",
                        GitHubApiInsightsActorType.INSTALLATION,
                        3_000_000_000L,
                        GitHubApiInsightsRouteStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z")))
                .all());

        assertThat(items)
                .containsExactly(
                        OrganizationsCatalogFixtures.apiInsightsRouteStat(),
                        OrganizationsCatalogFixtures.apiInsightsRouteStat());
        HTTP.verifyRequested(GET, "/orgs/org/insights/api/route-stats/installation/3000000000", 2);
    }

    @Test
    void getSubjectStats_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/insights/api/subject-stats",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubApiInsightsSubjectStat.class, "api-insights-subject-stat.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/insights/api/subject-stats?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubApiInsightsSubjectStat.class, "api-insights-subject-stat.json")
                                + "]"));

        final List<GitHubApiInsightsSubjectStat> items = call(api -> api.getSubjectStats(
                        "org", GitHubApiInsightsSubjectStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z")))
                .all());

        assertThat(items)
                .containsExactly(
                        OrganizationsCatalogFixtures.apiInsightsSubjectStat(),
                        OrganizationsCatalogFixtures.apiInsightsSubjectStat());
        HTTP.verifyRequested(GET, "/orgs/org/insights/api/subject-stats", 2);
    }

    @Test
    void getSummaryStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/insights/api/summary-stats",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubApiInsightsSummaryStats.class, "api-insights-summary-stats.json")));

        final GitHubApiInsightsSummaryStats result = call(api -> api.getSummaryStats(
                "org", GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.apiInsightsSummaryStats());
        HTTP.verifyRequested(GET, "/orgs/org/insights/api/summary-stats");
        HTTP.verifyQueryParam(GET, "/orgs/org/insights/api/summary-stats", "min_timestamp", "2026-01-01T00:00:00Z");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/insights/api/summary-stats", "max_timestamp");
        HTTP.verifyAbsentBody(GET, "/orgs/org/insights/api/summary-stats");
    }

    @Test
    void getSummaryStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/insights/api/summary-stats", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsApiInsightsApi, Object> request = api ->
                api.getSummaryStats("org", GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z")));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/insights/api/summary-stats");
    }

    @Test
    void getSummaryStatsByUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/insights/api/summary-stats/users/user_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubApiInsightsSummaryStats.class, "api-insights-summary-stats.json")));

        final Optional<GitHubApiInsightsSummaryStats> result = call(api -> api.getSummaryStatsByUser(
                "org", "user_id", GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(result).contains(OrganizationsCatalogFixtures.apiInsightsSummaryStats());
        HTTP.verifyRequested(GET, "/orgs/org/insights/api/summary-stats/users/user_id");
        HTTP.verifyQueryParam(
                GET, "/orgs/org/insights/api/summary-stats/users/user_id", "min_timestamp", "2026-01-01T00:00:00Z");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/insights/api/summary-stats/users/user_id", "max_timestamp");
        HTTP.verifyAbsentBody(GET, "/orgs/org/insights/api/summary-stats/users/user_id");
    }

    @Test
    void getSummaryStatsByUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/insights/api/summary-stats/users/user_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubApiInsightsSummaryStats> result = call(api -> api.getSummaryStatsByUser(
                "org", "user_id", GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/insights/api/summary-stats/users/user_id");
    }

    @Test
    void getSummaryStatsByActor_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/insights/api/summary-stats/installation/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubApiInsightsSummaryStats.class, "api-insights-summary-stats.json")));

        final Optional<GitHubApiInsightsSummaryStats> result = call(api -> api.getSummaryStatsByActor(
                "org",
                GitHubApiInsightsActorType.INSTALLATION,
                3_000_000_000L,
                GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(result).contains(OrganizationsCatalogFixtures.apiInsightsSummaryStats());
        HTTP.verifyRequested(GET, "/orgs/org/insights/api/summary-stats/installation/3000000000");
        HTTP.verifyQueryParam(
                GET,
                "/orgs/org/insights/api/summary-stats/installation/3000000000",
                "min_timestamp",
                "2026-01-01T00:00:00Z");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/insights/api/summary-stats/installation/3000000000", "max_timestamp");
        HTTP.verifyAbsentBody(GET, "/orgs/org/insights/api/summary-stats/installation/3000000000");
    }

    @Test
    void getSummaryStatsByActor_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/insights/api/summary-stats/installation/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubApiInsightsSummaryStats> result = call(api -> api.getSummaryStatsByActor(
                "org",
                GitHubApiInsightsActorType.INSTALLATION,
                3_000_000_000L,
                GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/insights/api/summary-stats/installation/3000000000");
    }

    @Test
    void getTimeStats_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/insights/api/time-stats",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubApiInsightsTimeStat.class, "api-insights-time-stat.json") + "]"));

        final List<GitHubApiInsightsTimeStat> result = call(api -> api.getTimeStats(
                "org",
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment")));

        assertThat(result).containsExactly(OrganizationsCatalogFixtures.apiInsightsTimeStat());
        HTTP.verifyRequested(GET, "/orgs/org/insights/api/time-stats");
        HTTP.verifyQueryParam(GET, "/orgs/org/insights/api/time-stats", "min_timestamp", "2026-01-01T00:00:00Z");
        HTTP.verifyQueryParam(GET, "/orgs/org/insights/api/time-stats", "timestamp_increment", "timestamp_increment");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/insights/api/time-stats", "max_timestamp");
        HTTP.verifyAbsentBody(GET, "/orgs/org/insights/api/time-stats");
    }

    @Test
    void getTimeStatsByUser_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/insights/api/time-stats/users/user_id",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubApiInsightsTimeStat.class, "api-insights-time-stat.json") + "]"));

        final List<GitHubApiInsightsTimeStat> result = call(api -> api.getTimeStatsByUser(
                "org",
                "user_id",
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment")));

        assertThat(result).containsExactly(OrganizationsCatalogFixtures.apiInsightsTimeStat());
        HTTP.verifyRequested(GET, "/orgs/org/insights/api/time-stats/users/user_id");
        HTTP.verifyQueryParam(
                GET, "/orgs/org/insights/api/time-stats/users/user_id", "min_timestamp", "2026-01-01T00:00:00Z");
        HTTP.verifyQueryParam(
                GET, "/orgs/org/insights/api/time-stats/users/user_id", "timestamp_increment", "timestamp_increment");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/insights/api/time-stats/users/user_id", "max_timestamp");
        HTTP.verifyAbsentBody(GET, "/orgs/org/insights/api/time-stats/users/user_id");
    }

    @Test
    void getTimeStatsByActor_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/insights/api/time-stats/installation/3000000000",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubApiInsightsTimeStat.class, "api-insights-time-stat.json") + "]"));

        final List<GitHubApiInsightsTimeStat> result = call(api -> api.getTimeStatsByActor(
                "org",
                GitHubApiInsightsActorType.INSTALLATION,
                3_000_000_000L,
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment")));

        assertThat(result).containsExactly(OrganizationsCatalogFixtures.apiInsightsTimeStat());
        HTTP.verifyRequested(GET, "/orgs/org/insights/api/time-stats/installation/3000000000");
        HTTP.verifyQueryParam(
                GET,
                "/orgs/org/insights/api/time-stats/installation/3000000000",
                "min_timestamp",
                "2026-01-01T00:00:00Z");
        HTTP.verifyQueryParam(
                GET,
                "/orgs/org/insights/api/time-stats/installation/3000000000",
                "timestamp_increment",
                "timestamp_increment");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/insights/api/time-stats/installation/3000000000", "max_timestamp");
        HTTP.verifyAbsentBody(GET, "/orgs/org/insights/api/time-stats/installation/3000000000");
    }

    @Test
    void getUserStats_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/insights/api/user-stats/user_id",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubApiInsightsUserStat.class, "api-insights-user-stat.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/insights/api/user-stats/user_id?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubApiInsightsUserStat.class, "api-insights-user-stat.json") + "]"));

        final List<GitHubApiInsightsUserStat> items = call(api -> api.getUserStats(
                        "org", "user_id", GitHubApiInsightsUserStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z")))
                .all());

        assertThat(items)
                .containsExactly(
                        OrganizationsCatalogFixtures.apiInsightsUserStat(),
                        OrganizationsCatalogFixtures.apiInsightsUserStat());
        HTTP.verifyRequested(GET, "/orgs/org/insights/api/user-stats/user_id", 2);
    }
}
