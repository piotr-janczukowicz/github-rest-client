package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueType;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubUsersIssueTypesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubUsersIssueTypesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubUsersIssueTypesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubUsersIssueTypesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubUsersIssueTypesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listIssueTypesForAuthenticatedUser_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/issue-types",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIssueType.class, "issue-type.json") + "]"));

        final List<GitHubIssueType> result = call(GitHubUsersIssueTypesApi::listIssueTypesForAuthenticatedUser);

        assertThat(result).containsExactly(CommonCatalogFixtures.issueType());
        HTTP.verifyRequested(GET, "/user/issue-types");
        HTTP.verifyAbsentBody(GET, "/user/issue-types");
    }

    @Test
    void createIssueTypeForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/issue-types",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueType.class, "issue-type.json")));

        final GitHubIssueType result =
                call(api -> api.createIssueTypeForAuthenticatedUser(CommonCatalogFixtures.issueTypeRequest()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issueType());
        HTTP.verifyRequested(POST, "/user/issue-types");
        HTTP.verifyBody(POST, "/user/issue-types", GitHubApiStubSupport.json(CommonCatalogFixtures.issueTypeRequest()));
        HTTP.verifyHeader(POST, "/user/issue-types", "Content-Type", "application/json");
    }

    @Test
    void createIssueTypeForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/issue-types", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubUsersIssueTypesApi, Object> request =
                api -> api.createIssueTypeForAuthenticatedUser(CommonCatalogFixtures.issueTypeRequest());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/issue-types");
    }

    @Test
    void updateIssueTypeForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/user/issue-types/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueType.class, "issue-type.json")));

        final GitHubIssueType result = call(api ->
                api.updateIssueTypeForAuthenticatedUser(3_000_000_000L, CommonCatalogFixtures.issueTypeRequest()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issueType());
        HTTP.verifyRequested(PUT, "/user/issue-types/3000000000");
        HTTP.verifyBody(
                PUT,
                "/user/issue-types/3000000000",
                GitHubApiStubSupport.json(CommonCatalogFixtures.issueTypeRequest()));
        HTTP.verifyHeader(PUT, "/user/issue-types/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateIssueTypeForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/user/issue-types/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubUsersIssueTypesApi, Object> request = api ->
                api.updateIssueTypeForAuthenticatedUser(3_000_000_000L, CommonCatalogFixtures.issueTypeRequest());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/user/issue-types/3000000000");
    }

    @Test
    void deleteIssueTypeForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/issue-types/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteIssueTypeForAuthenticatedUser(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/user/issue-types/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/user/issue-types/3000000000");
    }

    @Test
    void deleteIssueTypeForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/issue-types/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersIssueTypesApi> request =
                api -> api.deleteIssueTypeForAuthenticatedUser(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/issue-types/3000000000");
    }
}
