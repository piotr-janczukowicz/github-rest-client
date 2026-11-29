package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuite;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteListItem;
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
class GitHubRepositoriesRuleSuitesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubRepositoriesRuleSuitesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubRepositoriesRuleSuitesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getRepoRuleSuites_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/rulesets/rule-suites",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubRuleSuiteListItem.class, "rule-suite-list-item.json")
                                        + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/rulesets/rule-suites?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRuleSuiteListItem.class, "rule-suite-list-item.json") + "]"));

        final List<GitHubRuleSuiteListItem> items =
                call(api -> api.getRepoRuleSuites("owner", "repo").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.ruleSuiteListItem(), CommonCatalogFixtures.ruleSuiteListItem());
        HTTP.verifyRequested(GET, "/repos/owner/repo/rulesets/rule-suites", 2);
    }

    @Test
    void getRepoRuleSuite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/rulesets/rule-suites/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRuleSuite.class, "rule-suite.json")));

        final Optional<GitHubRuleSuite> result = call(api -> api.getRepoRuleSuite("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.ruleSuite());
        HTTP.verifyRequested(GET, "/repos/owner/repo/rulesets/rule-suites/3000000000");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/rulesets/rule-suites/3000000000", "include_metadata");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/rulesets/rule-suites/3000000000");
    }

    @Test
    void getRepoRuleSuite_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/rulesets/rule-suites/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRuleSuite> result = call(api -> api.getRepoRuleSuite("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/rulesets/rule-suites/3000000000");
    }
}
