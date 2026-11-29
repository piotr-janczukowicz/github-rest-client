package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminBypassRequestsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminBypassRequestsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminBypassRequestsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listPushBypassRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/bypass-requests/push-rules",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubPushRuleBypassRequest.class, "push-rule-bypass-request.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/bypass-requests/push-rules?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPushRuleBypassRequest.class, "push-rule-bypass-request.json")
                                + "]"));

        final List<GitHubPushRuleBypassRequest> items =
                call(api -> api.listPushBypassRequests("enterprise").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.pushRuleBypassRequest(), CommonCatalogFixtures.pushRuleBypassRequest());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/bypass-requests/push-rules", 2);
    }
}
