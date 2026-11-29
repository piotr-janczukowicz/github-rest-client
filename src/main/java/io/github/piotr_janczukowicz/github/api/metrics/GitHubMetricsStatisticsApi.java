package io.github.piotr_janczukowicz.github.api.metrics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.http.client.HttpAcceptedPolling;
import io.github.piotr_janczukowicz.http.client.HttpComputed;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubMetricsStatisticsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_POLLING = "polling";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_CODE_FREQUENCY_STATS =
            PathTemplate.of("/repos/{owner}/{repo}/stats/code_frequency");
    private static final PathTemplate GET_COMMIT_ACTIVITY_STATS =
            PathTemplate.of("/repos/{owner}/{repo}/stats/commit_activity");
    private static final PathTemplate GET_CONTRIBUTORS_STATS =
            PathTemplate.of("/repos/{owner}/{repo}/stats/contributors");
    private static final PathTemplate GET_PARTICIPATION_STATS =
            PathTemplate.of("/repos/{owner}/{repo}/stats/participation");
    private static final PathTemplate GET_PUNCH_CARD_STATS = PathTemplate.of("/repos/{owner}/{repo}/stats/punch_card");
    private static final JsonType<List<List<Integer>>> INTEGER_LIST_LIST_TYPE =
            JsonTypes.listOf(JsonTypes.listOf(Integer.class));
    private static final JsonType<List<GitHubCommitActivity>> COMMIT_ACTIVITY_LIST_TYPE =
            JsonTypes.listOf(GitHubCommitActivity.class);
    private static final JsonType<List<GitHubContributorActivity>> CONTRIBUTOR_ACTIVITY_LIST_TYPE =
            JsonTypes.listOf(GitHubContributorActivity.class);

    public GitHubMetricsStatisticsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get code frequency stats ({@code GET /repos/{owner}/{repo}/stats/code_frequency}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items, or an empty list while the answer is still being computed (HTTP 202) or has no data
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<List<Integer>> getCodeFrequencyStats(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetchExcept(
                        get(GET_CODE_FREQUENCY_STATS, owner, repo),
                        INTEGER_LIST_LIST_TYPE,
                        HttpStatus.ACCEPTED,
                        HttpStatus.NO_CONTENT)
                .orElseGet(List::of);
    }

    /**
     * Get code frequency stats ({@code GET /repos/{owner}/{repo}/stats/code_frequency}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param polling the number of tries and the pause between them
     * @return the result, HttpComputed.NotReady when the server is still computing after the last try, or
     *     HttpComputed.NoData when it has none
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code polling} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public HttpComputed<List<List<Integer>>> getCodeFrequencyStats(
            final String owner, final String repo, final HttpAcceptedPolling polling) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(polling, PARAM_POLLING);
        return caller.awaitFetch(get(GET_CODE_FREQUENCY_STATS, owner, repo), INTEGER_LIST_LIST_TYPE, polling);
    }

    /**
     * Get commit activity stats ({@code GET /repos/{owner}/{repo}/stats/commit_activity}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items, or an empty list while the answer is still being computed (HTTP 202) or has no data
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubCommitActivity> getCommitActivityStats(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetchExcept(
                        get(GET_COMMIT_ACTIVITY_STATS, owner, repo),
                        COMMIT_ACTIVITY_LIST_TYPE,
                        HttpStatus.ACCEPTED,
                        HttpStatus.NO_CONTENT)
                .orElseGet(List::of);
    }

    /**
     * Get commit activity stats ({@code GET /repos/{owner}/{repo}/stats/commit_activity}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param polling the number of tries and the pause between them
     * @return the result, HttpComputed.NotReady when the server is still computing after the last try, or
     *     HttpComputed.NoData when it has none
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code polling} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public HttpComputed<List<GitHubCommitActivity>> getCommitActivityStats(
            final String owner, final String repo, final HttpAcceptedPolling polling) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(polling, PARAM_POLLING);
        return caller.awaitFetch(get(GET_COMMIT_ACTIVITY_STATS, owner, repo), COMMIT_ACTIVITY_LIST_TYPE, polling);
    }

    /**
     * Get contributors stats ({@code GET /repos/{owner}/{repo}/stats/contributors}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items, or an empty list while the answer is still being computed (HTTP 202) or has no data
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubContributorActivity> getContributorsStats(final String owner, final String repo)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetchExcept(
                        get(GET_CONTRIBUTORS_STATS, owner, repo),
                        CONTRIBUTOR_ACTIVITY_LIST_TYPE,
                        HttpStatus.ACCEPTED,
                        HttpStatus.NO_CONTENT)
                .orElseGet(List::of);
    }

    /**
     * Get contributors stats ({@code GET /repos/{owner}/{repo}/stats/contributors}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param polling the number of tries and the pause between them
     * @return the result, HttpComputed.NotReady when the server is still computing after the last try, or
     *     HttpComputed.NoData when it has none
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code polling} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public HttpComputed<List<GitHubContributorActivity>> getContributorsStats(
            final String owner, final String repo, final HttpAcceptedPolling polling) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(polling, PARAM_POLLING);
        return caller.awaitFetch(get(GET_CONTRIBUTORS_STATS, owner, repo), CONTRIBUTOR_ACTIVITY_LIST_TYPE, polling);
    }

    /**
     * Get participation stats ({@code GET /repos/{owner}/{repo}/stats/participation}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubParticipationStats getParticipationStats(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_PARTICIPATION_STATS, owner, repo), GitHubParticipationStats.class);
    }

    /**
     * Get punch card stats ({@code GET /repos/{owner}/{repo}/stats/punch_card}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items, or an empty list when GitHub answers with no body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<List<Integer>> getPunchCardStats(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetchExcept(get(GET_PUNCH_CARD_STATS, owner, repo), INTEGER_LIST_LIST_TYPE, HttpStatus.NO_CONTENT)
                .orElseGet(List::of);
    }
}
