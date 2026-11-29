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
class GitHubUsersEmailsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubUsersEmailsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubUsersEmailsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubUsersEmailsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubUsersEmailsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void setPrimaryEmailVisibilityForAuthenticatedUser_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/user/email/visibility",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEmail.class, "email.json") + "]"));

        final List<GitHubEmail> result = call(api -> api.setPrimaryEmailVisibilityForAuthenticatedUser(
                UsersCatalogFixtures.setPrimaryEmailVisibilityPayload()));

        assertThat(result).containsExactly(UsersCatalogFixtures.email());
        HTTP.verifyRequested(PATCH, "/user/email/visibility");
        HTTP.verifyBody(
                PATCH,
                "/user/email/visibility",
                GitHubApiStubSupport.json(UsersCatalogFixtures.setPrimaryEmailVisibilityPayload()));
        HTTP.verifyHeader(PATCH, "/user/email/visibility", "Content-Type", "application/json");
    }

    @Test
    void listEmailsForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/emails",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEmail.class, "email.json") + "]")
                        .header("Link", "<" + base + "/user/emails?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEmail.class, "email.json") + "]"));

        final List<GitHubEmail> items =
                call(api -> api.listEmailsForAuthenticatedUser().all());

        assertThat(items).containsExactly(UsersCatalogFixtures.email(), UsersCatalogFixtures.email());
        HTTP.verifyRequested(GET, "/user/emails", 2);
    }

    @Test
    void addEmailForAuthenticatedUser_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/emails",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEmail.class, "email.json") + "]"));

        final List<GitHubEmail> result =
                call(api -> api.addEmailForAuthenticatedUser(UsersCatalogFixtures.updateEmailsPayload()));

        assertThat(result).containsExactly(UsersCatalogFixtures.email());
        HTTP.verifyRequested(POST, "/user/emails");
        HTTP.verifyBody(POST, "/user/emails", GitHubApiStubSupport.json(UsersCatalogFixtures.updateEmailsPayload()));
        HTTP.verifyHeader(POST, "/user/emails", "Content-Type", "application/json");
    }

    @Test
    void addEmailForAuthenticatedUserWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/emails",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEmail.class, "email.json") + "]"));

        final List<GitHubEmail> result = call(GitHubUsersEmailsApi::addEmailForAuthenticatedUser);

        assertThat(result).containsExactly(UsersCatalogFixtures.email());
        HTTP.verifyRequested(POST, "/user/emails");
        HTTP.verifyAbsentBody(POST, "/user/emails");
    }

    @Test
    void deleteEmailForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/emails", GitHubApiStubSupport.noContent());

        run(api -> api.deleteEmailForAuthenticatedUser(UsersCatalogFixtures.updateEmailsPayload()));

        HTTP.verifyRequested(DELETE, "/user/emails");
        HTTP.verifyBody(DELETE, "/user/emails", GitHubApiStubSupport.json(UsersCatalogFixtures.updateEmailsPayload()));
        HTTP.verifyHeader(DELETE, "/user/emails", "Content-Type", "application/json");
    }

    @Test
    void deleteEmailForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/emails", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersEmailsApi> request =
                api -> api.deleteEmailForAuthenticatedUser(UsersCatalogFixtures.updateEmailsPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/emails");
    }

    @Test
    void deleteEmailForAuthenticatedUserWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/emails", GitHubApiStubSupport.noContent());

        run(GitHubUsersEmailsApi::deleteEmailForAuthenticatedUser);

        HTTP.verifyRequested(DELETE, "/user/emails");
        HTTP.verifyAbsentBody(DELETE, "/user/emails");
    }

    @Test
    void deleteEmailForAuthenticatedUserWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/emails", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersEmailsApi> request = GitHubUsersEmailsApi::deleteEmailForAuthenticatedUser;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/emails");
    }

    @Test
    void listPublicEmailsForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/public_emails",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEmail.class, "email.json") + "]")
                        .header("Link", "<" + base + "/user/public_emails?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubEmail.class, "email.json") + "]"));

        final List<GitHubEmail> items =
                call(api -> api.listPublicEmailsForAuthenticatedUser().all());

        assertThat(items).containsExactly(UsersCatalogFixtures.email(), UsersCatalogFixtures.email());
        HTTP.verifyRequested(GET, "/user/public_emails", 2);
    }
}
