package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubOrganizationsApiInsightsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOrganizationsApiInsightsApi api() {
        return new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationsApiInsightsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getRouteStatsByActor_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRouteStatsByActor(
                "org",
                GitHubApiInsightsActorType.INSTALLATION,
                3_000_000_000L,
                GitHubApiInsightsRouteStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRouteStatsByActor_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRouteStatsByActor(
                "org",
                GitHubApiInsightsActorType.INSTALLATION,
                3_000_000_000L,
                GitHubApiInsightsRouteStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRouteStatsByActor_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsRouteStat.class, "api-insights-route-stat.json")
                                + "]"));

        final GitHubPage<GitHubApiInsightsRouteStat> page = api().getRouteStatsByActor(
                        "org",
                        GitHubApiInsightsActorType.INSTALLATION,
                        3_000_000_000L,
                        GitHubApiInsightsRouteStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.apiInsightsRouteStat());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/insights/api/route-stats/installation/3000000000");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getRouteStatsByActor_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsRouteStat.class, "api-insights-route-stat.json")
                                + "]"));

        final GitHubPage<GitHubApiInsightsRouteStat> page = api().getRouteStatsByActor(
                        "org",
                        GitHubApiInsightsActorType.INSTALLATION,
                        3_000_000_000L,
                        OrganizationsCatalogFixtures.apiInsightsRouteStatsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.apiInsightsRouteStat());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/insights/api/route-stats/installation/3000000000");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("max_timestamp", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void getRouteStatsByActor_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsRouteStat.class, "api-insights-route-stat.json")
                                + "]"));

        final GitHubPage<GitHubApiInsightsRouteStat> page = api().getRouteStatsByActor(
                        "org",
                        GitHubApiInsightsActorType.INSTALLATION,
                        3_000_000_000L,
                        GitHubApiInsightsRouteStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z")),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.apiInsightsRouteStat());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/insights/api/route-stats/installation/3000000000");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getRouteStatsByActor_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsRouteStat.class, "api-insights-route-stat.json")
                                + "]"));

        final GitHubPage<GitHubApiInsightsRouteStat> page = api().getRouteStatsByActor(
                        "org",
                        GitHubApiInsightsActorType.INSTALLATION,
                        3_000_000_000L,
                        OrganizationsCatalogFixtures.apiInsightsRouteStatsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.apiInsightsRouteStat());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/insights/api/route-stats/installation/3000000000");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("max_timestamp", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void getRouteStatsByActor_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getRouteStatsByActor("org", GitHubApiInsightsActorType.INSTALLATION, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRouteStatsByActor_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsRouteStatsFilter filter =
                GitHubApiInsightsRouteStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"));

        final Throwable thrown = catchThrowable(() ->
                api.getRouteStatsByActor("org", GitHubApiInsightsActorType.INSTALLATION, 3_000_000_000L, filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRouteStatsByActor_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsRouteStatsFilter filter =
                GitHubApiInsightsRouteStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"));
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getRouteStatsByActor(
                "org", GitHubApiInsightsActorType.INSTALLATION, 3_000_000_000L, filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRouteStatsByActor_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsRouteStatsFilter filter =
                GitHubApiInsightsRouteStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"));

        final Throwable thrown = catchThrowable(
                () -> api.getRouteStatsByActor(value, GitHubApiInsightsActorType.INSTALLATION, 3_000_000_000L, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSubjectStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSubjectStats(
                "org", GitHubApiInsightsSubjectStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSubjectStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSubjectStats(
                "org", GitHubApiInsightsSubjectStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSubjectStats_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsSubjectStat.class, "api-insights-subject-stat.json")
                                + "]"));

        final GitHubPage<GitHubApiInsightsSubjectStat> page = api().getSubjectStats(
                        "org", GitHubApiInsightsSubjectStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.apiInsightsSubjectStat());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/insights/api/subject-stats");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getSubjectStats_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsSubjectStat.class, "api-insights-subject-stat.json")
                                + "]"));

        final GitHubPage<GitHubApiInsightsSubjectStat> page =
                api().getSubjectStats("org", OrganizationsCatalogFixtures.apiInsightsSubjectStatsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.apiInsightsSubjectStat());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/insights/api/subject-stats");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("max_timestamp", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void getSubjectStats_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsSubjectStat.class, "api-insights-subject-stat.json")
                                + "]"));

        final GitHubPage<GitHubApiInsightsSubjectStat> page = api().getSubjectStats(
                        "org",
                        GitHubApiInsightsSubjectStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z")),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.apiInsightsSubjectStat());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/insights/api/subject-stats");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getSubjectStats_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsSubjectStat.class, "api-insights-subject-stat.json")
                                + "]"));

        final GitHubPage<GitHubApiInsightsSubjectStat> page = api().getSubjectStats(
                        "org",
                        OrganizationsCatalogFixtures.apiInsightsSubjectStatsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.apiInsightsSubjectStat());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/insights/api/subject-stats");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("max_timestamp", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void getSubjectStats_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSubjectStats("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSubjectStats_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsSubjectStatsFilter filter =
                GitHubApiInsightsSubjectStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"));

        final Throwable thrown = catchThrowable(() -> api.getSubjectStats("org", filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSubjectStats_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsSubjectStatsFilter filter =
                GitHubApiInsightsSubjectStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"));
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getSubjectStats("org", filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSubjectStats_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsSubjectStatsFilter filter =
                GitHubApiInsightsSubjectStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"));

        final Throwable thrown = catchThrowable(() -> api.getSubjectStats(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSummaryStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSummaryStats(
                "org", GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSummaryStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSummaryStats(
                "org", GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSummaryStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubApiInsightsSummaryStats.class, "api-insights-summary-stats.json")));

        final GitHubApiInsightsSummaryStats result = api().getSummaryStats(
                        "org", GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.apiInsightsSummaryStats());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/insights/api/summary-stats");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void getSummaryStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getSummaryStats(
                        "org", GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getSummaryStats_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubApiInsightsSummaryStats.class, "api-insights-summary-stats.json")));

        api().getSummaryStats("org", OrganizationsCatalogFixtures.apiInsightsTimeWindowFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("max_timestamp", "2026-01-01T00:00:00Z");
    }

    @Test
    void getSummaryStats_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSummaryStats("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSummaryStats_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsTimeWindowFilter filter =
                GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"));

        final Throwable thrown = catchThrowable(() -> api.getSummaryStats(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSummaryStatsByUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSummaryStatsByUser(
                "org", "user_id", GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSummaryStatsByUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSummaryStatsByUser(
                "org", "user_id", GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSummaryStatsByUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubApiInsightsSummaryStats.class, "api-insights-summary-stats.json")));

        final Optional<GitHubApiInsightsSummaryStats> result = api().getSummaryStatsByUser(
                        "org", "user_id", GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(OrganizationsCatalogFixtures.apiInsightsSummaryStats());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/insights/api/summary-stats/users/user_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void getSummaryStatsByUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubApiInsightsSummaryStats> result = api().getSummaryStatsByUser(
                        "org", "user_id", GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z")));

        assertThat(result).isEmpty();
    }

    @Test
    void getSummaryStatsByUser_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubApiInsightsSummaryStats.class, "api-insights-summary-stats.json")));

        api().getSummaryStatsByUser("org", "user_id", OrganizationsCatalogFixtures.apiInsightsTimeWindowFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("max_timestamp", "2026-01-01T00:00:00Z");
    }

    @Test
    void getSummaryStatsByUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSummaryStatsByUser("org", "user_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSummaryStatsByUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsTimeWindowFilter filter =
                GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"));

        final Throwable thrown = catchThrowable(() -> api.getSummaryStatsByUser(value, "user_id", filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSummaryStatsByActor_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSummaryStatsByActor(
                "org",
                GitHubApiInsightsActorType.INSTALLATION,
                3_000_000_000L,
                GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSummaryStatsByActor_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSummaryStatsByActor(
                "org",
                GitHubApiInsightsActorType.INSTALLATION,
                3_000_000_000L,
                GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSummaryStatsByActor_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubApiInsightsSummaryStats.class, "api-insights-summary-stats.json")));

        final Optional<GitHubApiInsightsSummaryStats> result = api().getSummaryStatsByActor(
                        "org",
                        GitHubApiInsightsActorType.INSTALLATION,
                        3_000_000_000L,
                        GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(OrganizationsCatalogFixtures.apiInsightsSummaryStats());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/insights/api/summary-stats/installation/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void getSummaryStatsByActor_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubApiInsightsSummaryStats> result = api().getSummaryStatsByActor(
                        "org",
                        GitHubApiInsightsActorType.INSTALLATION,
                        3_000_000_000L,
                        GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z")));

        assertThat(result).isEmpty();
    }

    @Test
    void getSummaryStatsByActor_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubApiInsightsSummaryStats.class, "api-insights-summary-stats.json")));

        api().getSummaryStatsByActor(
                        "org",
                        GitHubApiInsightsActorType.INSTALLATION,
                        3_000_000_000L,
                        OrganizationsCatalogFixtures.apiInsightsTimeWindowFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("max_timestamp", "2026-01-01T00:00:00Z");
    }

    @Test
    void getSummaryStatsByActor_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getSummaryStatsByActor("org", GitHubApiInsightsActorType.INSTALLATION, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSummaryStatsByActor_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsTimeWindowFilter filter =
                GitHubApiInsightsTimeWindowFilter.of(Instant.parse("2026-01-01T00:00:00Z"));

        final Throwable thrown = catchThrowable(() ->
                api.getSummaryStatsByActor(value, GitHubApiInsightsActorType.INSTALLATION, 3_000_000_000L, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getTimeStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTimeStats(
                "org",
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getTimeStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTimeStats(
                "org",
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getTimeStats_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsTimeStat.class, "api-insights-time-stat.json")
                                + "]"));

        final List<GitHubApiInsightsTimeStat> result = api().getTimeStats(
                        "org",
                        GitHubApiInsightsTimeStatsFilter.of(
                                Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(OrganizationsCatalogFixtures.apiInsightsTimeStat());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/insights/api/time-stats");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void getTimeStats_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getTimeStats("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getTimeStats_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsTimeStatsFilter filter =
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment");

        final Throwable thrown = catchThrowable(() -> api.getTimeStats(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getTimeStatsByUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTimeStatsByUser(
                "org",
                "user_id",
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getTimeStatsByUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTimeStatsByUser(
                "org",
                "user_id",
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getTimeStatsByUser_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsTimeStat.class, "api-insights-time-stat.json")
                                + "]"));

        final List<GitHubApiInsightsTimeStat> result = api().getTimeStatsByUser(
                        "org",
                        "user_id",
                        GitHubApiInsightsTimeStatsFilter.of(
                                Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(OrganizationsCatalogFixtures.apiInsightsTimeStat());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/insights/api/time-stats/users/user_id");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void getTimeStatsByUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getTimeStatsByUser("org", "user_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getTimeStatsByUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsTimeStatsFilter filter =
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment");

        final Throwable thrown = catchThrowable(() -> api.getTimeStatsByUser(value, "user_id", filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getTimeStatsByActor_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTimeStatsByActor(
                "org",
                GitHubApiInsightsActorType.INSTALLATION,
                3_000_000_000L,
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getTimeStatsByActor_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTimeStatsByActor(
                "org",
                GitHubApiInsightsActorType.INSTALLATION,
                3_000_000_000L,
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getTimeStatsByActor_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsTimeStat.class, "api-insights-time-stat.json")
                                + "]"));

        final List<GitHubApiInsightsTimeStat> result = api().getTimeStatsByActor(
                        "org",
                        GitHubApiInsightsActorType.INSTALLATION,
                        3_000_000_000L,
                        GitHubApiInsightsTimeStatsFilter.of(
                                Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(OrganizationsCatalogFixtures.apiInsightsTimeStat());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/insights/api/time-stats/installation/3000000000");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void getTimeStatsByActor_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getTimeStatsByActor("org", GitHubApiInsightsActorType.INSTALLATION, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getTimeStatsByActor_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsTimeStatsFilter filter =
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment");

        final Throwable thrown = catchThrowable(
                () -> api.getTimeStatsByActor(value, GitHubApiInsightsActorType.INSTALLATION, 3_000_000_000L, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUserStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getUserStats(
                "org", "user_id", GitHubApiInsightsUserStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getUserStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsApiInsightsApi otherFlavor =
                new GitHubOrganizationsApiInsightsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getUserStats(
                "org", "user_id", GitHubApiInsightsUserStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getUserStats_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsUserStat.class, "api-insights-user-stat.json")
                                + "]"));

        final GitHubPage<GitHubApiInsightsUserStat> page = api().getUserStats(
                        "org", "user_id", GitHubApiInsightsUserStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z")));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.apiInsightsUserStat());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/insights/api/user-stats/user_id");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getUserStats_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsUserStat.class, "api-insights-user-stat.json")
                                + "]"));

        final GitHubPage<GitHubApiInsightsUserStat> page =
                api().getUserStats("org", "user_id", OrganizationsCatalogFixtures.apiInsightsUserStatsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.apiInsightsUserStat());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/insights/api/user-stats/user_id");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("max_timestamp", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void getUserStats_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsUserStat.class, "api-insights-user-stat.json")
                                + "]"));

        final GitHubPage<GitHubApiInsightsUserStat> page = api().getUserStats(
                        "org",
                        "user_id",
                        GitHubApiInsightsUserStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z")),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.apiInsightsUserStat());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/insights/api/user-stats/user_id");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getUserStats_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubApiInsightsUserStat.class, "api-insights-user-stat.json")
                                + "]"));

        final GitHubPage<GitHubApiInsightsUserStat> page = api().getUserStats(
                        "org",
                        "user_id",
                        OrganizationsCatalogFixtures.apiInsightsUserStatsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.apiInsightsUserStat());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/insights/api/user-stats/user_id");
            softly.assertThat(request.uri()).hasParameter("min_timestamp", "2026-01-01T00:00:00Z");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("max_timestamp", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void getUserStats_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getUserStats("org", "user_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUserStats_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsUserStatsFilter filter =
                GitHubApiInsightsUserStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"));

        final Throwable thrown = catchThrowable(() -> api.getUserStats("org", "user_id", filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUserStats_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsUserStatsFilter filter =
                GitHubApiInsightsUserStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"));
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getUserStats("org", "user_id", filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getUserStats_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsApiInsightsApi api = api();
        final GitHubApiInsightsUserStatsFilter filter =
                GitHubApiInsightsUserStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"));

        final Throwable thrown = catchThrowable(() -> api.getUserStats(value, "user_id", filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
