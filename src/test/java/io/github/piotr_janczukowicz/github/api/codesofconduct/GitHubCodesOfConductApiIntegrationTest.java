package io.github.piotr_janczukowicz.github.api.codesofconduct;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCodeOfConduct;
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
class GitHubCodesOfConductApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCodesOfConductApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCodesOfConductApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAllCodesOfConduct_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/codes_of_conduct",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCodeOfConduct.class, "code-of-conduct.json") + "]"));

        final List<GitHubCodeOfConduct> result = call(GitHubCodesOfConductApi::getAllCodesOfConduct);

        assertThat(result).containsExactly(CommonCatalogFixtures.codeOfConduct());
        HTTP.verifyRequested(GET, "/codes_of_conduct");
        HTTP.verifyAbsentBody(GET, "/codes_of_conduct");
    }

    @Test
    void getConductCode_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/codes_of_conduct/key",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodeOfConduct.class, "code-of-conduct.json")));

        final Optional<GitHubCodeOfConduct> result = call(api -> api.getConductCode("key"));

        assertThat(result).contains(CommonCatalogFixtures.codeOfConduct());
        HTTP.verifyRequested(GET, "/codes_of_conduct/key");
        HTTP.verifyAbsentBody(GET, "/codes_of_conduct/key");
    }

    @Test
    void getConductCode_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/codes_of_conduct/key", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeOfConduct> result = call(api -> api.getConductCode("key"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/codes_of_conduct/key");
    }
}
