package io.github.piotr_janczukowicz.github.api.securityadvisories;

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
class GitHubSecurityAdvisoriesGlobalAdvisoriesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubSecurityAdvisoriesGlobalAdvisoriesApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubSecurityAdvisoriesGlobalAdvisoriesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listGlobalAdvisories_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/advisories",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubGlobalAdvisory.class, "global-advisory.json") + "]")
                        .header("Link", "<" + base + "/advisories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubGlobalAdvisory.class, "global-advisory.json") + "]"));

        final List<GitHubGlobalAdvisory> items =
                call(api -> api.listGlobalAdvisories().all());

        assertThat(items)
                .containsExactly(
                        SecurityAdvisoriesCatalogFixtures.globalAdvisory(),
                        SecurityAdvisoriesCatalogFixtures.globalAdvisory());
        HTTP.verifyRequested(GET, "/advisories", 2);
    }

    @Test
    void getGlobalAdvisory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/advisories/ghsa_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGlobalAdvisory.class, "global-advisory.json")));

        final Optional<GitHubGlobalAdvisory> result = call(api -> api.getGlobalAdvisory("ghsa_id"));

        assertThat(result).contains(SecurityAdvisoriesCatalogFixtures.globalAdvisory());
        HTTP.verifyRequested(GET, "/advisories/ghsa_id");
        HTTP.verifyAbsentBody(GET, "/advisories/ghsa_id");
    }

    @Test
    void getGlobalAdvisory_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/advisories/ghsa_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubGlobalAdvisory> result = call(api -> api.getGlobalAdvisory("ghsa_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/advisories/ghsa_id");
    }
}
