package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitHubOrganizationsApiInsightsApi extends GitHubResourceApi {
    private static final String PARAM_ACTORTYPE = "actorType";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_USERID = "userId";
    private static final PathTemplate GET_ROUTE_STATS_BY_ACTOR =
            PathTemplate.of("/orgs/{org}/insights/api/route-stats/{actor_type}/{actor_id}");
    private static final PathTemplate GET_SUBJECT_STATS = PathTemplate.of("/orgs/{org}/insights/api/subject-stats");
    private static final PathTemplate GET_SUMMARY_STATS = PathTemplate.of("/orgs/{org}/insights/api/summary-stats");
    private static final PathTemplate GET_SUMMARY_STATS_BY_USER =
            PathTemplate.of("/orgs/{org}/insights/api/summary-stats/users/{user_id}");
    private static final PathTemplate GET_SUMMARY_STATS_BY_ACTOR =
            PathTemplate.of("/orgs/{org}/insights/api/summary-stats/{actor_type}/{actor_id}");
    private static final PathTemplate GET_TIME_STATS = PathTemplate.of("/orgs/{org}/insights/api/time-stats");
    private static final PathTemplate GET_TIME_STATS_BY_USER =
            PathTemplate.of("/orgs/{org}/insights/api/time-stats/users/{user_id}");
    private static final PathTemplate GET_TIME_STATS_BY_ACTOR =
            PathTemplate.of("/orgs/{org}/insights/api/time-stats/{actor_type}/{actor_id}");
    private static final PathTemplate GET_USER_STATS = PathTemplate.of("/orgs/{org}/insights/api/user-stats/{user_id}");
    private static final JsonType<List<GitHubApiInsightsRouteStat>> API_INSIGHTS_ROUTE_STAT_LIST_TYPE =
            JsonTypes.listOf(GitHubApiInsightsRouteStat.class);
    private static final JsonType<List<GitHubApiInsightsSubjectStat>> API_INSIGHTS_SUBJECT_STAT_LIST_TYPE =
            JsonTypes.listOf(GitHubApiInsightsSubjectStat.class);
    private static final JsonType<List<GitHubApiInsightsTimeStat>> API_INSIGHTS_TIME_STAT_LIST_TYPE =
            JsonTypes.listOf(GitHubApiInsightsTimeStat.class);
    private static final JsonType<List<GitHubApiInsightsUserStat>> API_INSIGHTS_USER_STAT_LIST_TYPE =
            JsonTypes.listOf(GitHubApiInsightsUserStat.class);
    private static final GitHubListSpec<GitHubApiInsightsRouteStat> API_INSIGHTS_ROUTE_STAT_SPEC =
            GitHubListSpec.pages(API_INSIGHTS_ROUTE_STAT_LIST_TYPE);
    private static final GitHubListSpec<GitHubApiInsightsSubjectStat> API_INSIGHTS_SUBJECT_STAT_SPEC =
            GitHubListSpec.pages(API_INSIGHTS_SUBJECT_STAT_LIST_TYPE);
    private static final GitHubListSpec<GitHubApiInsightsUserStat> API_INSIGHTS_USER_STAT_SPEC =
            GitHubListSpec.pages(API_INSIGHTS_USER_STAT_LIST_TYPE);

    public GitHubOrganizationsApiInsightsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get route stats by actor ({@code GET /orgs/{org}/insights/api/route-stats/{actor_type}/{actor_id}}).
     *
     * @param org the org
     * @param actorType the actor type
     * @param actorId the actor id
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code actorType} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubApiInsightsRouteStat> getRouteStatsByActor(
            final String org,
            final GitHubApiInsightsActorType actorType,
            final long actorId,
            final GitHubApiInsightsRouteStatsFilter filter)
            throws IOException {
        return getRouteStatsByActor(org, actorType, actorId, filter, GitHubPageRequest.byPage());
    }

    /**
     * Get route stats by actor ({@code GET /orgs/{org}/insights/api/route-stats/{actor_type}/{actor_id}}).
     *
     * @param org the org
     * @param actorType the actor type
     * @param actorId the actor id
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code actorType}, {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubApiInsightsRouteStat> getRouteStatsByActor(
            final String org,
            final GitHubApiInsightsActorType actorType,
            final long actorId,
            final GitHubApiInsightsRouteStatsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("api-insights/get-route-stats-by-actor", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(actorType, PARAM_ACTORTYPE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                GET_ROUTE_STATS_BY_ACTOR,
                filter.toQueryParameters(),
                request,
                API_INSIGHTS_ROUTE_STAT_SPEC,
                org,
                actorType.value(),
                actorId);
    }

    /**
     * Get subject stats ({@code GET /orgs/{org}/insights/api/subject-stats}).
     *
     * @param org the org
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubApiInsightsSubjectStat> getSubjectStats(
            final String org, final GitHubApiInsightsSubjectStatsFilter filter) throws IOException {
        return getSubjectStats(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * Get subject stats ({@code GET /orgs/{org}/insights/api/subject-stats}).
     *
     * @param org the org
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubApiInsightsSubjectStat> getSubjectStats(
            final String org, final GitHubApiInsightsSubjectStatsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("api-insights/get-subject-stats", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(GET_SUBJECT_STATS, filter.toQueryParameters(), request, API_INSIGHTS_SUBJECT_STAT_SPEC, org);
    }

    /**
     * Get summary stats ({@code GET /orgs/{org}/insights/api/summary-stats}).
     *
     * @param org the org
     * @param filter the query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubApiInsightsSummaryStats getSummaryStats(
            final String org, final GitHubApiInsightsTimeWindowFilter filter) throws IOException {
        requireFlavor("api-insights/get-summary-stats", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_SUMMARY_STATS, org).withQuery(filter.toQueryParameters()), GitHubApiInsightsSummaryStats.class);
    }

    /**
     * Get summary stats by user ({@code GET /orgs/{org}/insights/api/summary-stats/users/{user_id}}).
     *
     * @param org the org
     * @param userId the user id
     * @param filter the query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code userId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubApiInsightsSummaryStats> getSummaryStatsByUser(
            final String org, final String userId, final GitHubApiInsightsTimeWindowFilter filter) throws IOException {
        requireFlavor("api-insights/get-summary-stats-by-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(userId, PARAM_USERID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_SUMMARY_STATS_BY_USER, org, userId).withQuery(filter.toQueryParameters()),
                GitHubApiInsightsSummaryStats.class);
    }

    /**
     * Get summary stats by actor ({@code GET /orgs/{org}/insights/api/summary-stats/{actor_type}/{actor_id}}).
     *
     * @param org the org
     * @param actorType the actor type
     * @param actorId the actor id
     * @param filter the query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code actorType} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubApiInsightsSummaryStats> getSummaryStatsByActor(
            final String org,
            final GitHubApiInsightsActorType actorType,
            final long actorId,
            final GitHubApiInsightsTimeWindowFilter filter)
            throws IOException {
        requireFlavor("api-insights/get-summary-stats-by-actor", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(actorType, PARAM_ACTORTYPE);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_SUMMARY_STATS_BY_ACTOR, org, actorType.value(), actorId).withQuery(filter.toQueryParameters()),
                GitHubApiInsightsSummaryStats.class);
    }

    /**
     * Get time stats ({@code GET /orgs/{org}/insights/api/time-stats}).
     *
     * @param org the org
     * @param filter the query parameters
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubApiInsightsTimeStat> getTimeStats(final String org, final GitHubApiInsightsTimeStatsFilter filter)
            throws IOException {
        requireFlavor("api-insights/get-time-stats", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_TIME_STATS, org).withQuery(filter.toQueryParameters()), API_INSIGHTS_TIME_STAT_LIST_TYPE);
    }

    /**
     * Get time stats by user ({@code GET /orgs/{org}/insights/api/time-stats/users/{user_id}}).
     *
     * @param org the org
     * @param userId the user id
     * @param filter the query parameters
     * @return the items
     * @throws IllegalArgumentException if {@code org} or {@code userId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubApiInsightsTimeStat> getTimeStatsByUser(
            final String org, final String userId, final GitHubApiInsightsTimeStatsFilter filter) throws IOException {
        requireFlavor("api-insights/get-time-stats-by-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(userId, PARAM_USERID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_TIME_STATS_BY_USER, org, userId).withQuery(filter.toQueryParameters()),
                API_INSIGHTS_TIME_STAT_LIST_TYPE);
    }

    /**
     * Get time stats by actor ({@code GET /orgs/{org}/insights/api/time-stats/{actor_type}/{actor_id}}).
     *
     * @param org the org
     * @param actorType the actor type
     * @param actorId the actor id
     * @param filter the query parameters
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code actorType} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubApiInsightsTimeStat> getTimeStatsByActor(
            final String org,
            final GitHubApiInsightsActorType actorType,
            final long actorId,
            final GitHubApiInsightsTimeStatsFilter filter)
            throws IOException {
        requireFlavor("api-insights/get-time-stats-by-actor", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(actorType, PARAM_ACTORTYPE);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_TIME_STATS_BY_ACTOR, org, actorType.value(), actorId).withQuery(filter.toQueryParameters()),
                API_INSIGHTS_TIME_STAT_LIST_TYPE);
    }

    /**
     * Get user stats ({@code GET /orgs/{org}/insights/api/user-stats/{user_id}}).
     *
     * @param org the org
     * @param userId the user id
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code userId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubApiInsightsUserStat> getUserStats(
            final String org, final String userId, final GitHubApiInsightsUserStatsFilter filter) throws IOException {
        return getUserStats(org, userId, filter, GitHubPageRequest.byPage());
    }

    /**
     * Get user stats ({@code GET /orgs/{org}/insights/api/user-stats/{user_id}}).
     *
     * @param org the org
     * @param userId the user id
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code userId} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubApiInsightsUserStat> getUserStats(
            final String org,
            final String userId,
            final GitHubApiInsightsUserStatsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("api-insights/get-user-stats", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(userId, PARAM_USERID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(GET_USER_STATS, filter.toQueryParameters(), request, API_INSIGHTS_USER_STAT_SPEC, org, userId);
    }
}
