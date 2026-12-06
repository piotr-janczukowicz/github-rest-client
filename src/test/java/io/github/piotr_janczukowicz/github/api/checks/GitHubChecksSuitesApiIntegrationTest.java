package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubChecksSuitesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubChecksSuitesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubChecksSuitesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubChecksSuitesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubChecksSuitesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void createSuite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/check-suites",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCheckSuite.class, "check-suite.json")));

        final GitHubCheckSuite result =
                call(api -> api.createSuite("owner", "repo", ChecksCatalogFixtures.createSuitePayload()));

        assertThat(result).isEqualTo(ChecksCatalogFixtures.checkSuite());
        HTTP.verifyRequested(POST, "/repos/owner/repo/check-suites");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/check-suites",
                GitHubApiStubSupport.json(ChecksCatalogFixtures.createSuitePayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/check-suites", "Content-Type", "application/json");
    }

    @Test
    void createSuite_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/check-suites", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubChecksSuitesApi, Object> request =
                api -> api.createSuite("owner", "repo", ChecksCatalogFixtures.createSuitePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/check-suites");
    }

    @Test
    void setSuitesPreferences_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/check-suites/preferences",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCheckSuitePreference.class, "check-suite-preference.json")));

        final GitHubCheckSuitePreference result = call(api ->
                api.setSuitesPreferences("owner", "repo", ChecksCatalogFixtures.setCheckSuitePreferencesPayload()));

        assertThat(result).isEqualTo(ChecksCatalogFixtures.checkSuitePreference());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/check-suites/preferences");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/check-suites/preferences",
                GitHubApiStubSupport.json(ChecksCatalogFixtures.setCheckSuitePreferencesPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/check-suites/preferences", "Content-Type", "application/json");
    }

    @Test
    void setSuitesPreferences_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/check-suites/preferences", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubChecksSuitesApi, Object> request = api ->
                api.setSuitesPreferences("owner", "repo", ChecksCatalogFixtures.setCheckSuitePreferencesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/check-suites/preferences");
    }

    @Test
    void getSuite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/check-suites/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCheckSuite.class, "check-suite.json")));

        final Optional<GitHubCheckSuite> result = call(api -> api.getSuite("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(ChecksCatalogFixtures.checkSuite());
        HTTP.verifyRequested(GET, "/repos/owner/repo/check-suites/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/check-suites/3000000000");
    }

    @Test
    void getSuite_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/check-suites/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCheckSuite> result = call(api -> api.getSuite("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/check-suites/3000000000");
    }

    @Test
    void rerequestSuite_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/check-suites/3000000000/rerequest", GitHubApiStubSupport.noContent());

        run(api -> api.rerequestSuite("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/repos/owner/repo/check-suites/3000000000/rerequest");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/check-suites/3000000000/rerequest");
    }

    @Test
    void rerequestSuite_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/check-suites/3000000000/rerequest", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubChecksSuitesApi> request = api -> api.rerequestSuite("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/check-suites/3000000000/rerequest");
    }

    @Test
    void listSuitesForRef_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/commits/ref/check-suites",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCheckSuitesPage.class, "check-suites-page.json"))
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/commits/ref/check-suites?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCheckSuitesPage.class, "check-suites-page.json")));

        final List<GitHubCheckSuite> items =
                call(api -> api.listSuitesForRef("owner", "repo", "ref").all());

        final List<GitHubCheckSuite> once =
                ChecksCatalogFixtures.checkSuitesPage().checkSuites();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref/check-suites", 2);
    }
}
