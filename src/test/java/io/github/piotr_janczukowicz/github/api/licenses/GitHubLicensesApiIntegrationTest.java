package io.github.piotr_janczukowicz.github.api.licenses;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubLicenseSimple;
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
class GitHubLicensesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubLicensesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubLicensesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAllCommonlyUsed_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/licenses",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubLicenseSimple.class, "license-simple.json") + "]")
                        .header("Link", "<" + base + "/licenses?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubLicenseSimple.class, "license-simple.json") + "]"));

        final List<GitHubLicenseSimple> items =
                call(api -> api.getAllCommonlyUsed().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.licenseSimple(), CommonCatalogFixtures.licenseSimple());
        HTTP.verifyRequested(GET, "/licenses", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/licenses/license",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubLicense.class, "license.json")));

        final Optional<GitHubLicense> result = call(api -> api.get("license"));

        assertThat(result).contains(LicensesCatalogFixtures.license());
        HTTP.verifyRequested(GET, "/licenses/license");
        HTTP.verifyAbsentBody(GET, "/licenses/license");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/licenses/license", GitHubApiStubSupport.notFound());

        final Optional<GitHubLicense> result = call(api -> api.get("license"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/licenses/license");
    }

    @Test
    void getForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/license",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubLicenseContent.class, "license-content.json")));

        final Optional<GitHubLicenseContent> result = call(api -> api.getForRepo("owner", "repo"));

        assertThat(result).contains(LicensesCatalogFixtures.licenseContent());
        HTTP.verifyRequested(GET, "/repos/owner/repo/license");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/license", "ref");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/license");
    }

    @Test
    void getForRepo_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/license", GitHubApiStubSupport.notFound());

        final Optional<GitHubLicenseContent> result = call(api -> api.getForRepo("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/license");
    }
}
