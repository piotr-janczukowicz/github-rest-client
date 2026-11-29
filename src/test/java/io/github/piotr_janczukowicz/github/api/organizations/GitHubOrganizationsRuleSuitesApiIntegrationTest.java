package io.github.piotr_janczukowicz.github.api.organizations;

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
class GitHubOrganizationsRuleSuitesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsRuleSuitesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsRuleSuitesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getOrgRuleSuites_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/rulesets/rule-suites",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubRuleSuiteListItem.class, "rule-suite-list-item.json")
                                        + "]")
                        .header("Link", "<" + base + "/orgs/org/rulesets/rule-suites?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRuleSuiteListItem.class, "rule-suite-list-item.json") + "]"));

        final List<GitHubRuleSuiteListItem> items =
                call(api -> api.getOrgRuleSuites("org").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.ruleSuiteListItem(), CommonCatalogFixtures.ruleSuiteListItem());
        HTTP.verifyRequested(GET, "/orgs/org/rulesets/rule-suites", 2);
    }

    @Test
    void getOrgRuleSuite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/rulesets/rule-suites/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRuleSuite.class, "rule-suite.json")));

        final Optional<GitHubRuleSuite> result = call(api -> api.getOrgRuleSuite("org", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.ruleSuite());
        HTTP.verifyRequested(GET, "/orgs/org/rulesets/rule-suites/3000000000");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/rulesets/rule-suites/3000000000", "include_metadata");
        HTTP.verifyAbsentBody(GET, "/orgs/org/rulesets/rule-suites/3000000000");
    }

    @Test
    void getOrgRuleSuite_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/rulesets/rule-suites/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRuleSuite> result = call(api -> api.getOrgRuleSuite("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/rulesets/rule-suites/3000000000");
    }
}
