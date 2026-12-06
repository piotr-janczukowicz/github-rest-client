package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAdvancedSecurityActiveCommitters;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubBillingAdvancedSecurityApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubBillingAdvancedSecurityApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubBillingAdvancedSecurityApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getGithubAdvancedSecurityBillingOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/settings/billing/advanced-security",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubAdvancedSecurityActiveCommitters.class, "advanced-security-active-committers.json")));

        final GitHubAdvancedSecurityActiveCommitters result =
                call(api -> api.getGithubAdvancedSecurityBillingOrg("org"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.advancedSecurityActiveCommitters());
        HTTP.verifyRequested(GET, "/orgs/org/settings/billing/advanced-security");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/settings/billing/advanced-security", "advanced_security_product");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/settings/billing/advanced-security", "per_page");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/settings/billing/advanced-security", "page");
        HTTP.verifyAbsentBody(GET, "/orgs/org/settings/billing/advanced-security");
    }

    @Test
    void getGithubAdvancedSecurityBillingOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/settings/billing/advanced-security", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingAdvancedSecurityApi, Object> request =
                api -> api.getGithubAdvancedSecurityBillingOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/settings/billing/advanced-security");
    }
}
