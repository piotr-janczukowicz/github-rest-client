package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
class GitHubEnterpriseAdminEnterprisesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminEnterprisesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminEnterprisesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void disableAccessRestrictions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/access-restrictions/disable",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseAccessRestrictions.class, "enterprise-access-restrictions.json")));

        final GitHubEnterpriseAccessRestrictions result = call(api -> api.disableAccessRestrictions("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseAccessRestrictions());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/access-restrictions/disable");
        HTTP.verifyAbsentBody(POST, "/enterprises/enterprise/access-restrictions/disable");
    }

    @Test
    void disableAccessRestrictions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/access-restrictions/disable", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminEnterprisesApi, Object> request =
                api -> api.disableAccessRestrictions("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/access-restrictions/disable");
    }

    @Test
    void enableAccessRestrictions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/access-restrictions/enable",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseAccessRestrictions.class, "enterprise-access-restrictions.json")));

        final GitHubEnterpriseAccessRestrictions result = call(api -> api.enableAccessRestrictions("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseAccessRestrictions());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/access-restrictions/enable");
        HTTP.verifyAbsentBody(POST, "/enterprises/enterprise/access-restrictions/enable");
    }

    @Test
    void enableAccessRestrictions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/access-restrictions/enable", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminEnterprisesApi, Object> request =
                api -> api.enableAccessRestrictions("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/access-restrictions/enable");
    }
}
