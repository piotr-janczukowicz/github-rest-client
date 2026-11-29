package io.github.piotr_janczukowicz.github.api.codequality;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCodeQualityApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCodeQualityApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCodeQualityApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listFindingsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-quality/findings",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubCodeQualityFinding.class, "code-quality-finding.json")
                                        + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/code-quality/findings?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCodeQualityFinding.class, "code-quality-finding.json") + "]"));

        final List<GitHubCodeQualityFinding> items =
                call(api -> api.listFindingsForRepo("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        CodeQualityCatalogFixtures.codeQualityFinding(),
                        CodeQualityCatalogFixtures.codeQualityFinding());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-quality/findings", 2);
    }

    @Test
    void getFinding_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-quality/findings/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodeQualityFinding.class, "code-quality-finding.json")));

        final Optional<GitHubCodeQualityFinding> result = call(api -> api.getFinding("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CodeQualityCatalogFixtures.codeQualityFinding());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-quality/findings/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-quality/findings/3000000000");
    }

    @Test
    void getFinding_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/code-quality/findings/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeQualityFinding> result = call(api -> api.getFinding("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-quality/findings/3000000000");
    }

    @Test
    void getSetup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-quality/setup",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodeQualitySetup.class, "code-quality-setup.json")));

        final GitHubCodeQualitySetup result = call(api -> api.getSetup("owner", "repo"));

        assertThat(result).isEqualTo(CodeQualityCatalogFixtures.codeQualitySetup());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-quality/setup");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-quality/setup");
    }

    @Test
    void getSetup_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/code-quality/setup", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeQualityApi, Object> request = api -> api.getSetup("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-quality/setup");
    }

    @Test
    void updateSetup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/code-quality/setup",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeQualitySetupUpdateResponse.class, "code-quality-setup-update-response.json")));

        final Optional<GitHubCodeQualitySetupUpdateResponse> result =
                call(api -> api.updateSetup("owner", "repo", CodeQualityCatalogFixtures.codeQualitySetupUpdate()));

        assertThat(result).contains(CodeQualityCatalogFixtures.codeQualitySetupUpdateResponse());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/code-quality/setup");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/code-quality/setup",
                GitHubApiStubSupport.json(CodeQualityCatalogFixtures.codeQualitySetupUpdate()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/code-quality/setup", "Content-Type", "application/json");
    }

    @Test
    void updateSetup_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/code-quality/setup", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeQualityApi, Object> request =
                api -> api.updateSetup("owner", "repo", CodeQualityCatalogFixtures.codeQualitySetupUpdate());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/code-quality/setup");
    }

    @Test
    void updateSetup_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/repos/owner/repo/code-quality/setup", GitHubApiStubSupport.noContent());

        final Optional<GitHubCodeQualitySetupUpdateResponse> result =
                call(api -> api.updateSetup("owner", "repo", CodeQualityCatalogFixtures.codeQualitySetupUpdate()));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/code-quality/setup");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/code-quality/setup",
                GitHubApiStubSupport.json(CodeQualityCatalogFixtures.codeQualitySetupUpdate()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/code-quality/setup", "Content-Type", "application/json");
    }
}
