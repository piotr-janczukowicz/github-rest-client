package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleset;
import io.github.piotr_janczukowicz.github.api.common.GitHubRulesetVersion;
import io.github.piotr_janczukowicz.github.api.common.GitHubRulesetVersionWithState;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubRepositoriesRulesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubRepositoriesRulesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubRepositoriesRulesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubRepositoriesRulesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubRepositoriesRulesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getBranchRules_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/rules/branches/branch",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubRepositoryRuleDetailed.class, "repository-rule-creation-detailed.json")
                                + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/rules/branches/branch?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubRepositoryRuleDetailed.class, "repository-rule-creation-detailed.json")
                        + "]"));

        final List<GitHubRepositoryRuleDetailed> items =
                call(api -> api.getBranchRules("owner", "repo", "branch").all());

        assertThat(items)
                .containsExactly(
                        RepositoriesCatalogFixtures.repositoryRuleCreationDetailed(),
                        RepositoriesCatalogFixtures.repositoryRuleCreationDetailed());
        HTTP.verifyRequested(GET, "/repos/owner/repo/rules/branches/branch", 2);
    }

    @Test
    void getRepoRulesets_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/rulesets",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/rulesets?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json") + "]"));

        final List<GitHubRepositoryRuleset> items =
                call(api -> api.getRepoRulesets("owner", "repo").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.repositoryRuleset(), CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(GET, "/repos/owner/repo/rulesets", 2);
    }

    @Test
    void createRepoRuleset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/rulesets",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json")));

        final GitHubRepositoryRuleset result = call(
                api -> api.createRepoRuleset("owner", "repo", RepositoriesCatalogFixtures.createRepoRulesetPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(POST, "/repos/owner/repo/rulesets");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/rulesets",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.createRepoRulesetPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/rulesets", "Content-Type", "application/json");
    }

    @Test
    void createRepoRuleset_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/rulesets", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesRulesApi, Object> request =
                api -> api.createRepoRuleset("owner", "repo", RepositoriesCatalogFixtures.createRepoRulesetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/rulesets");
    }

    @Test
    void getRepoRuleset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/rulesets/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json")));

        final Optional<GitHubRepositoryRuleset> result =
                call(api -> api.getRepoRuleset("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(GET, "/repos/owner/repo/rulesets/3000000000");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/rulesets/3000000000", "includes_parents");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/rulesets/3000000000");
    }

    @Test
    void getRepoRuleset_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/rulesets/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRepositoryRuleset> result =
                call(api -> api.getRepoRuleset("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/rulesets/3000000000");
    }

    @Test
    void updateRepoRuleset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/rulesets/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json")));

        final GitHubRepositoryRuleset result = call(api -> api.updateRepoRuleset(
                "owner", "repo", 3_000_000_000L, RepositoriesCatalogFixtures.updateRepoRulesetPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/rulesets/3000000000");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/rulesets/3000000000",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.updateRepoRulesetPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/rulesets/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateRepoRuleset_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/rulesets/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesRulesApi, Object> request = api -> api.updateRepoRuleset(
                "owner", "repo", 3_000_000_000L, RepositoriesCatalogFixtures.updateRepoRulesetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/rulesets/3000000000");
    }

    @Test
    void updateRepoRulesetWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/rulesets/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json")));

        final GitHubRepositoryRuleset result = call(api -> api.updateRepoRuleset("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/rulesets/3000000000");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/rulesets/3000000000");
    }

    @Test
    void updateRepoRulesetWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/rulesets/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesRulesApi, Object> request =
                api -> api.updateRepoRuleset("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/rulesets/3000000000");
    }

    @Test
    void deleteRepoRuleset_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/rulesets/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteRepoRuleset("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/rulesets/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/rulesets/3000000000");
    }

    @Test
    void deleteRepoRuleset_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/rulesets/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoriesRulesApi> request =
                api -> api.deleteRepoRuleset("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/rulesets/3000000000");
    }

    @Test
    void getRepoRulesetHistory_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/rulesets/3000000000/history",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubRulesetVersion.class, "ruleset-version.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/rulesets/3000000000/history?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRulesetVersion.class, "ruleset-version.json") + "]"));

        final List<GitHubRulesetVersion> items = call(api ->
                api.getRepoRulesetHistory("owner", "repo", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.rulesetVersion(), CommonCatalogFixtures.rulesetVersion());
        HTTP.verifyRequested(GET, "/repos/owner/repo/rulesets/3000000000/history", 2);
    }

    @Test
    void getRepoRulesetVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/rulesets/3000000000/history/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRulesetVersionWithState.class, "ruleset-version-with-state.json")));

        final Optional<GitHubRulesetVersionWithState> result =
                call(api -> api.getRepoRulesetVersion("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.rulesetVersionWithState());
        HTTP.verifyRequested(GET, "/repos/owner/repo/rulesets/3000000000/history/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/rulesets/3000000000/history/3000000000");
    }

    @Test
    void getRepoRulesetVersion_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/rulesets/3000000000/history/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRulesetVersionWithState> result =
                call(api -> api.getRepoRulesetVersion("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/rulesets/3000000000/history/3000000000");
    }
}
