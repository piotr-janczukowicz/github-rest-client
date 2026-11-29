package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubPushRuleBypassRequest;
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
class GitHubRepositoriesBypassRequestsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubRepositoriesBypassRequestsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubRepositoriesBypassRequestsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listRepoPushBypassRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/bypass-requests/push-rules",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubPushRuleBypassRequest.class, "push-rule-bypass-request.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/bypass-requests/push-rules?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPushRuleBypassRequest.class, "push-rule-bypass-request.json")
                                + "]"));

        final List<GitHubPushRuleBypassRequest> items =
                call(api -> api.listRepoPushBypassRequests("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.pushRuleBypassRequest(), CommonCatalogFixtures.pushRuleBypassRequest());
        HTTP.verifyRequested(GET, "/repos/owner/repo/bypass-requests/push-rules", 2);
    }

    @Test
    void getRepoPushBypassRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/bypass-requests/push-rules/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPushRuleBypassRequest.class, "push-rule-bypass-request.json")));

        final Optional<GitHubPushRuleBypassRequest> result =
                call(api -> api.getRepoPushBypassRequest("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.pushRuleBypassRequest());
        HTTP.verifyRequested(GET, "/repos/owner/repo/bypass-requests/push-rules/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/bypass-requests/push-rules/3000000000");
    }

    @Test
    void getRepoPushBypassRequest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/bypass-requests/push-rules/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubPushRuleBypassRequest> result =
                call(api -> api.getRepoPushBypassRequest("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/bypass-requests/push-rules/3000000000");
    }
}
