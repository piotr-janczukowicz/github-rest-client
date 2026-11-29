package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubUsersIssueFieldsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubUsersIssueFieldsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubUsersIssueFieldsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubUsersIssueFieldsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubUsersIssueFieldsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listIssueFieldsForAuthenticatedUser_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/issue-fields",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubUserIssueField.class, "user-issue-field.json") + "]"));

        final List<GitHubUserIssueField> result = call(GitHubUsersIssueFieldsApi::listIssueFieldsForAuthenticatedUser);

        assertThat(result).containsExactly(UsersCatalogFixtures.userIssueField());
        HTTP.verifyRequested(GET, "/user/issue-fields");
        HTTP.verifyAbsentBody(GET, "/user/issue-fields");
    }

    @Test
    void createIssueFieldForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/issue-fields",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubUserIssueField.class, "user-issue-field.json")));

        final GitHubUserIssueField result = call(
                api -> api.createIssueFieldForAuthenticatedUser(UsersCatalogFixtures.createUserIssueFieldPayload()));

        assertThat(result).isEqualTo(UsersCatalogFixtures.userIssueField());
        HTTP.verifyRequested(POST, "/user/issue-fields");
        HTTP.verifyBody(
                POST,
                "/user/issue-fields",
                GitHubApiStubSupport.json(UsersCatalogFixtures.createUserIssueFieldPayload()));
        HTTP.verifyHeader(POST, "/user/issue-fields", "Content-Type", "application/json");
    }

    @Test
    void createIssueFieldForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/issue-fields", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubUsersIssueFieldsApi, Object> request =
                api -> api.createIssueFieldForAuthenticatedUser(UsersCatalogFixtures.createUserIssueFieldPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/issue-fields");
    }

    @Test
    void updateIssueFieldForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/user/issue-fields/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubUserIssueField.class, "user-issue-field.json")));

        final GitHubUserIssueField result = call(api -> api.updateIssueFieldForAuthenticatedUser(
                3_000_000_000L, UsersCatalogFixtures.updateUserIssueFieldPayload()));

        assertThat(result).isEqualTo(UsersCatalogFixtures.userIssueField());
        HTTP.verifyRequested(PATCH, "/user/issue-fields/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/user/issue-fields/3000000000",
                GitHubApiStubSupport.json(UsersCatalogFixtures.updateUserIssueFieldPayload()));
        HTTP.verifyHeader(PATCH, "/user/issue-fields/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateIssueFieldForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/user/issue-fields/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubUsersIssueFieldsApi, Object> request = api -> api.updateIssueFieldForAuthenticatedUser(
                3_000_000_000L, UsersCatalogFixtures.updateUserIssueFieldPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/user/issue-fields/3000000000");
    }

    @Test
    void deleteIssueFieldForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/issue-fields/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteIssueFieldForAuthenticatedUser(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/user/issue-fields/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/user/issue-fields/3000000000");
    }

    @Test
    void deleteIssueFieldForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/issue-fields/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersIssueFieldsApi> request =
                api -> api.deleteIssueFieldForAuthenticatedUser(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/issue-fields/3000000000");
    }
}
