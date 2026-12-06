package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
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
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubActivityStarringApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActivityStarringApi api() {
        return new GitHubActivityStarringApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActivityStarringApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listStargazersForRepo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final GitHubPage<GitHubSimpleUser> page = api().listStargazersForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/stargazers");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listStargazersForRepo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final GitHubPage<GitHubSimpleUser> page =
                api().listStargazersForRepo("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/stargazers");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listStargazersForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listStargazersForRepo("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listStargazersForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityStarringApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listStargazersForRepo("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listStargazersForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listStargazersForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listStargazersForRepoWithStarredAt_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubStargazer.class, "stargazer.json") + "]"));

        final GitHubPage<GitHubStargazer> page = api().listStargazersForRepoWithStarredAt("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.stargazer());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/stargazers");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.v3.star+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listStargazersForRepoWithStarredAt_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubStargazer.class, "stargazer.json") + "]"));

        final GitHubPage<GitHubStargazer> page =
                api().listStargazersForRepoWithStarredAt("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.stargazer());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/stargazers");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.v3.star+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listStargazersForRepoWithStarredAt_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listStargazersForRepoWithStarredAt("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listStargazersForRepoWithStarredAt_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityStarringApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listStargazersForRepoWithStarredAt("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listStargazersForRepoWithStarredAt_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listStargazersForRepoWithStarredAt(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getStargazerCountForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActivityStarringApi otherFlavor =
                new GitHubActivityStarringApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getStargazerCountForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getStargazerCountForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActivityStarringApi otherFlavor =
                new GitHubActivityStarringApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getStargazerCountForRepo("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getStargazerCountForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetStargazerCountForRepoResponse.class,
                                "get-stargazer-count-for-repo-response.json")));

        final GitHubGetStargazerCountForRepoResponse result = api().getStargazerCountForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActivityCatalogFixtures.getStargazerCountForRepoResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/stargazers/count");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getStargazerCountForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getStargazerCountForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getStargazerCountForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getStargazerCountForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getStargazerHistoryForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActivityStarringApi otherFlavor =
                new GitHubActivityStarringApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getStargazerHistoryForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getStargazerHistoryForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActivityStarringApi otherFlavor =
                new GitHubActivityStarringApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getStargazerHistoryForRepo("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getStargazerHistoryForRepo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubStargazerHistory.class, "stargazer-history.json") + "]"));

        final GitHubPage<GitHubStargazerHistory> page = api().getStargazerHistoryForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.stargazerHistory());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/stargazers/history");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getStargazerHistoryForRepo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubStargazerHistory.class, "stargazer-history.json") + "]"));

        final GitHubPage<GitHubStargazerHistory> page =
                api().getStargazerHistoryForRepo("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.stargazerHistory());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/stargazers/history");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getStargazerHistoryForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getStargazerHistoryForRepo("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getStargazerHistoryForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityStarringApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getStargazerHistoryForRepo("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getStargazerHistoryForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getStargazerHistoryForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposStarredByAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final GitHubPage<GitHubRepository> page = api().listReposStarredByAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.repository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/starred");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReposStarredByAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final GitHubPage<GitHubRepository> page = api().listReposStarredByAuthenticatedUser(
                        ActivityCatalogFixtures.listReposStarredByAuthenticatedUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.repository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/starred");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listReposStarredByAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final GitHubPage<GitHubRepository> page =
                api().listReposStarredByAuthenticatedUser(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.repository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/starred");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReposStarredByAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final GitHubPage<GitHubRepository> page = api().listReposStarredByAuthenticatedUser(
                        ActivityCatalogFixtures.listReposStarredByAuthenticatedUserFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.repository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/starred");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listReposStarredByAuthenticatedUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listReposStarredByAuthenticatedUser((GitHubListReposStarredByAuthenticatedUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposStarredByAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listReposStarredByAuthenticatedUser((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposStarredByAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityStarringApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReposStarredByAuthenticatedUser(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposStarredByAuthenticatedUserWithStarredAt_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubStarredRepository.class, "starred-repository.json") + "]"));

        final GitHubPage<GitHubStarredRepository> page = api().listReposStarredByAuthenticatedUserWithStarredAt();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.starredRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/starred");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.v3.star+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReposStarredByAuthenticatedUserWithStarredAt_shouldReturnTheFirstPage_whenAFilterIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubStarredRepository.class, "starred-repository.json") + "]"));

        final GitHubPage<GitHubStarredRepository> page = api().listReposStarredByAuthenticatedUserWithStarredAt(
                        ActivityCatalogFixtures.listReposStarredByAuthenticatedUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.starredRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/starred");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.v3.star+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listReposStarredByAuthenticatedUserWithStarredAt_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubStarredRepository.class, "starred-repository.json") + "]"));

        final GitHubPage<GitHubStarredRepository> page =
                api().listReposStarredByAuthenticatedUserWithStarredAt(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.starredRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/starred");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.v3.star+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReposStarredByAuthenticatedUserWithStarredAt_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubStarredRepository.class, "starred-repository.json") + "]"));

        final GitHubPage<GitHubStarredRepository> page = api().listReposStarredByAuthenticatedUserWithStarredAt(
                        ActivityCatalogFixtures.listReposStarredByAuthenticatedUserFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.starredRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/starred");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.v3.star+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listReposStarredByAuthenticatedUserWithStarredAt_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReposStarredByAuthenticatedUserWithStarredAt(
                (GitHubListReposStarredByAuthenticatedUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposStarredByAuthenticatedUserWithStarredAt_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listReposStarredByAuthenticatedUserWithStarredAt((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposStarredByAuthenticatedUserWithStarredAt_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubActivityStarringApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReposStarredByAuthenticatedUserWithStarredAt(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkRepoIsStarredByAuthenticatedUser_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists = api().checkRepoIsStarredByAuthenticatedUser("owner", "repo");

        assertThat(exists).isTrue();
    }

    @Test
    void checkRepoIsStarredByAuthenticatedUser_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists = api().checkRepoIsStarredByAuthenticatedUser("owner", "repo");

        assertThat(exists).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkRepoIsStarredByAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkRepoIsStarredByAuthenticatedUser(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void starRepoForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().starRepoForAuthenticatedUser("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /user/starred/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void starRepoForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().starRepoForAuthenticatedUser("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void starRepoForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.starRepoForAuthenticatedUser(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void unstarRepoForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().unstarRepoForAuthenticatedUser("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /user/starred/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void unstarRepoForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().unstarRepoForAuthenticatedUser("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void unstarRepoForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.unstarRepoForAuthenticatedUser(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposStarredByUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final GitHubPage<GitHubRepository> page = api().listReposStarredByUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.repository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/starred");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReposStarredByUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final GitHubPage<GitHubRepository> page =
                api().listReposStarredByUser("username", ActivityCatalogFixtures.listReposStarredByUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.repository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/starred");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listReposStarredByUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final GitHubPage<GitHubRepository> page =
                api().listReposStarredByUser("username", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.repository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/starred");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReposStarredByUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final GitHubPage<GitHubRepository> page = api().listReposStarredByUser(
                        "username",
                        ActivityCatalogFixtures.listReposStarredByUserFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.repository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/starred");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listReposStarredByUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listReposStarredByUser("username", (GitHubListReposStarredByUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposStarredByUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReposStarredByUser("username", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposStarredByUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityStarringApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReposStarredByUser("username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listReposStarredByUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReposStarredByUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposStarredByUserWithStarredAt_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubStarredRepository.class, "starred-repository.json") + "]"));

        final GitHubPage<GitHubStarredRepository> page = api().listReposStarredByUserWithStarredAt("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.starredRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/starred");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.v3.star+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReposStarredByUserWithStarredAt_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubStarredRepository.class, "starred-repository.json") + "]"));

        final GitHubPage<GitHubStarredRepository> page = api().listReposStarredByUserWithStarredAt(
                        "username", ActivityCatalogFixtures.listReposStarredByUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.starredRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/starred");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.v3.star+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listReposStarredByUserWithStarredAt_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubStarredRepository.class, "starred-repository.json") + "]"));

        final GitHubPage<GitHubStarredRepository> page =
                api().listReposStarredByUserWithStarredAt("username", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.starredRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/starred");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.v3.star+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReposStarredByUserWithStarredAt_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubStarredRepository.class, "starred-repository.json") + "]"));

        final GitHubPage<GitHubStarredRepository> page = api().listReposStarredByUserWithStarredAt(
                        "username",
                        ActivityCatalogFixtures.listReposStarredByUserFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.starredRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/starred");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.v3.star+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listReposStarredByUserWithStarredAt_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listReposStarredByUserWithStarredAt("username", (GitHubListReposStarredByUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposStarredByUserWithStarredAt_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listReposStarredByUserWithStarredAt("username", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposStarredByUserWithStarredAt_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityStarringApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReposStarredByUserWithStarredAt("username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listReposStarredByUserWithStarredAt_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActivityStarringApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReposStarredByUserWithStarredAt(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
