package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAppsInstallationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubAppsInstallationsApi api() {
        return new GitHubAppsInstallationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubAppsInstallationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listReposAccessibleToInstallation_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListReposAccessibleToInstallationPage.class,
                                "list-repos-accessible-to-installation-page.json")));

        final GitHubPage<GitHubListReposAccessibleToInstallationRepository> page =
                api().listReposAccessibleToInstallation();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AppsCatalogFixtures.listReposAccessibleToInstallationPage()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /installation/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReposAccessibleToInstallation_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListReposAccessibleToInstallationPage.class,
                                "list-repos-accessible-to-installation-page.json")));

        final GitHubPage<GitHubListReposAccessibleToInstallationRepository> page =
                api().listReposAccessibleToInstallation(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AppsCatalogFixtures.listReposAccessibleToInstallationPage()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /installation/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReposAccessibleToInstallation_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAppsInstallationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReposAccessibleToInstallation(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposAccessibleToInstallation_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAppsInstallationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReposAccessibleToInstallation(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeInstallationAccessToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().revokeInstallationAccessToken();

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /installation/token");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revokeInstallationAccessToken_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeInstallationAccessToken());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void listInstallationsForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListInstallationsForAuthenticatedUserPage.class,
                                "list-installations-for-authenticated-user-page.json")));

        final GitHubPage<GitHubInstallation> page = api().listInstallationsForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AppsCatalogFixtures.listInstallationsForAuthenticatedUserPage()
                            .installations());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/installations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listInstallationsForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListInstallationsForAuthenticatedUserPage.class,
                                "list-installations-for-authenticated-user-page.json")));

        final GitHubPage<GitHubInstallation> page =
                api().listInstallationsForAuthenticatedUser(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AppsCatalogFixtures.listInstallationsForAuthenticatedUserPage()
                            .installations());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/installations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listInstallationsForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAppsInstallationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listInstallationsForAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInstallationsForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAppsInstallationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listInstallationsForAuthenticatedUser(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInstallationReposForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListInstallationReposForAuthenticatedUserPage.class,
                                "list-installation-repos-for-authenticated-user-page.json")));

        final GitHubPage<GitHubListInstallationReposForAuthenticatedUserRepository> page =
                api().listInstallationReposForAuthenticatedUser(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AppsCatalogFixtures.listInstallationReposForAuthenticatedUserPage()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /user/installations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listInstallationReposForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListInstallationReposForAuthenticatedUserPage.class,
                                "list-installation-repos-for-authenticated-user-page.json")));

        final GitHubPage<GitHubListInstallationReposForAuthenticatedUserRepository> page =
                api().listInstallationReposForAuthenticatedUser(3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AppsCatalogFixtures.listInstallationReposForAuthenticatedUserPage()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /user/installations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listInstallationReposForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAppsInstallationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listInstallationReposForAuthenticatedUser(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInstallationReposForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAppsInstallationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listInstallationReposForAuthenticatedUser(3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addRepoToInstallationForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addRepoToInstallationForAuthenticatedUser(3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /user/installations/3000000000/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addRepoToInstallationForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().addRepoToInstallationForAuthenticatedUser(3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void removeRepoFromInstallationForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeRepoFromInstallationForAuthenticatedUser(3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /user/installations/3000000000/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeRepoFromInstallationForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().removeRepoFromInstallationForAuthenticatedUser(3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }
}
