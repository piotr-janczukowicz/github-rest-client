package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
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
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubAppsInstallationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubAppsInstallationsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubAppsInstallationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubAppsInstallationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubAppsInstallationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listReposAccessibleToInstallation_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/installation/repositories",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubListReposAccessibleToInstallationPage.class,
                                "list-repos-accessible-to-installation-page.json"))
                        .header("Link", "<" + base + "/installation/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListReposAccessibleToInstallationPage.class,
                        "list-repos-accessible-to-installation-page.json")));

        final List<GitHubListReposAccessibleToInstallationRepository> items =
                call(api -> api.listReposAccessibleToInstallation().all());

        final List<GitHubListReposAccessibleToInstallationRepository> once =
                AppsCatalogFixtures.listReposAccessibleToInstallationPage().repositories();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/installation/repositories", 2);
    }

    @Test
    void revokeInstallationAccessToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/installation/token", GitHubApiStubSupport.noContent());

        run(GitHubAppsInstallationsApi::revokeInstallationAccessToken);

        HTTP.verifyRequested(DELETE, "/installation/token");
        HTTP.verifyAbsentBody(DELETE, "/installation/token");
    }

    @Test
    void revokeInstallationAccessToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/installation/token", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAppsInstallationsApi> request =
                GitHubAppsInstallationsApi::revokeInstallationAccessToken;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/installation/token");
    }

    @Test
    void listInstallationsForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/installations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubListInstallationsForAuthenticatedUserPage.class,
                                "list-installations-for-authenticated-user-page.json"))
                        .header("Link", "<" + base + "/user/installations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListInstallationsForAuthenticatedUserPage.class,
                        "list-installations-for-authenticated-user-page.json")));

        final List<GitHubInstallation> items =
                call(api -> api.listInstallationsForAuthenticatedUser().all());

        final List<GitHubInstallation> once =
                AppsCatalogFixtures.listInstallationsForAuthenticatedUserPage().installations();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/user/installations", 2);
    }

    @Test
    void listInstallationReposForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/installations/3000000000/repositories",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubListInstallationReposForAuthenticatedUserPage.class,
                                "list-installation-repos-for-authenticated-user-page.json"))
                        .header(
                                "Link",
                                "<" + base + "/user/installations/3000000000/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListInstallationReposForAuthenticatedUserPage.class,
                        "list-installation-repos-for-authenticated-user-page.json")));

        final List<GitHubListInstallationReposForAuthenticatedUserRepository> items = call(api ->
                api.listInstallationReposForAuthenticatedUser(3_000_000_000L).all());

        final List<GitHubListInstallationReposForAuthenticatedUserRepository> once =
                AppsCatalogFixtures.listInstallationReposForAuthenticatedUserPage()
                        .repositories();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/user/installations/3000000000/repositories", 2);
    }

    @Test
    void addRepoToInstallationForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/user/installations/3000000000/repositories/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.addRepoToInstallationForAuthenticatedUser(3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/user/installations/3000000000/repositories/3000000000");
        HTTP.verifyAbsentBody(PUT, "/user/installations/3000000000/repositories/3000000000");
    }

    @Test
    void addRepoToInstallationForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/user/installations/3000000000/repositories/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAppsInstallationsApi> request =
                api -> api.addRepoToInstallationForAuthenticatedUser(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/user/installations/3000000000/repositories/3000000000");
    }

    @Test
    void removeRepoFromInstallationForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(DELETE, "/user/installations/3000000000/repositories/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.removeRepoFromInstallationForAuthenticatedUser(3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/user/installations/3000000000/repositories/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/user/installations/3000000000/repositories/3000000000");
    }

    @Test
    void removeRepoFromInstallationForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/installations/3000000000/repositories/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAppsInstallationsApi> request =
                api -> api.removeRepoFromInstallationForAuthenticatedUser(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/installations/3000000000/repositories/3000000000");
    }
}
