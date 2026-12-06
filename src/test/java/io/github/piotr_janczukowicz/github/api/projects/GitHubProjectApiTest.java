package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubProjectApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubProjectApi api() {
        return new GitHubProjectApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubProjectApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubProject.class, "project.json") + "]"));

        final GitHubPage<GitHubProject> page = api().listForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.project());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/projectsV2");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubProject.class, "project.json") + "]"));

        final GitHubPage<GitHubProject> page = api().listForOrg("org", ProjectsCatalogFixtures.listProjectsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.project());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/projectsV2");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubProject.class, "project.json") + "]"));

        final GitHubPage<GitHubProject> page = api().listForOrg("org", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.project());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/projectsV2");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubProject.class, "project.json") + "]"));

        final GitHubPage<GitHubProject> page =
                api().listForOrg("org", ProjectsCatalogFixtures.listProjectsFilter(), GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.project());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/projectsV2");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForOrg("org", (GitHubListProjectsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubProjectApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProject.class, "project.json")));

        final Optional<GitHubProject> result = api().getForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ProjectsCatalogFixtures.project());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/projectsV2/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubProject> result = api().getForOrg("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubProject.class, "project.json") + "]"));

        final GitHubPage<GitHubProject> page = api().listForUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.project());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/projectsV2");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubProject.class, "project.json") + "]"));

        final GitHubPage<GitHubProject> page =
                api().listForUser("username", ProjectsCatalogFixtures.listProjectsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.project());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/projectsV2");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubProject.class, "project.json") + "]"));

        final GitHubPage<GitHubProject> page = api().listForUser("username", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.project());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/projectsV2");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubProject.class, "project.json") + "]"));

        final GitHubPage<GitHubProject> page = api().listForUser(
                        "username", ProjectsCatalogFixtures.listProjectsFilter(), GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.project());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/projectsV2");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listForUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForUser("username", (GitHubListProjectsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForUser("username", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubProjectApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listForUser("username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProject.class, "project.json")));

        final Optional<GitHubProject> result = api().getForUser("username", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ProjectsCatalogFixtures.project());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getForUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubProject> result = api().getForUser("username", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getForUser(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
