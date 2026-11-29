package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
class GitHubUsersSocialAccountsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubUsersSocialAccountsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubUsersSocialAccountsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubUsersSocialAccountsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubUsersSocialAccountsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listSocialAccountsForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/social_accounts",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSocialAccount.class, "social-account.json") + "]")
                        .header("Link", "<" + base + "/user/social_accounts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSocialAccount.class, "social-account.json") + "]"));

        final List<GitHubSocialAccount> items =
                call(api -> api.listSocialAccountsForAuthenticatedUser().all());

        assertThat(items).containsExactly(UsersCatalogFixtures.socialAccount(), UsersCatalogFixtures.socialAccount());
        HTTP.verifyRequested(GET, "/user/social_accounts", 2);
    }

    @Test
    void addSocialAccountForAuthenticatedUser_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/social_accounts",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSocialAccount.class, "social-account.json") + "]"));

        final List<GitHubSocialAccount> result = call(
                api -> api.addSocialAccountForAuthenticatedUser(UsersCatalogFixtures.updateSocialAccountsPayload()));

        assertThat(result).containsExactly(UsersCatalogFixtures.socialAccount());
        HTTP.verifyRequested(POST, "/user/social_accounts");
        HTTP.verifyBody(
                POST,
                "/user/social_accounts",
                GitHubApiStubSupport.json(UsersCatalogFixtures.updateSocialAccountsPayload()));
        HTTP.verifyHeader(POST, "/user/social_accounts", "Content-Type", "application/json");
    }

    @Test
    void deleteSocialAccountForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/social_accounts", GitHubApiStubSupport.noContent());

        run(api -> api.deleteSocialAccountForAuthenticatedUser(UsersCatalogFixtures.updateSocialAccountsPayload()));

        HTTP.verifyRequested(DELETE, "/user/social_accounts");
        HTTP.verifyBody(
                DELETE,
                "/user/social_accounts",
                GitHubApiStubSupport.json(UsersCatalogFixtures.updateSocialAccountsPayload()));
        HTTP.verifyHeader(DELETE, "/user/social_accounts", "Content-Type", "application/json");
    }

    @Test
    void deleteSocialAccountForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/social_accounts", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersSocialAccountsApi> request =
                api -> api.deleteSocialAccountForAuthenticatedUser(UsersCatalogFixtures.updateSocialAccountsPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/social_accounts");
    }

    @Test
    void listSocialAccountsForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/social_accounts",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSocialAccount.class, "social-account.json") + "]")
                        .header("Link", "<" + base + "/users/username/social_accounts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSocialAccount.class, "social-account.json") + "]"));

        final List<GitHubSocialAccount> items =
                call(api -> api.listSocialAccountsForUser("username").all());

        assertThat(items).containsExactly(UsersCatalogFixtures.socialAccount(), UsersCatalogFixtures.socialAccount());
        HTTP.verifyRequested(GET, "/users/username/social_accounts", 2);
    }
}
