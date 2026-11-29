package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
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
class GitHubProjectsViewsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubProjectsViewsApi api() {
        return new GitHubProjectsViewsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubProjectsViewsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createViewForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProjectView.class, "project-view.json")));

        final GitHubProjectView result =
                api().createViewForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.createProjectViewPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectView());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/projectsV2/3000000000/views");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createViewForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createViewForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.createProjectViewPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createViewForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubProjectsViewsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createViewForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createViewForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsViewsApi api = api();
        final GitHubCreateProjectViewPayload payload = ProjectsCatalogFixtures.createProjectViewPayload();

        final Throwable thrown = catchThrowable(() -> api.createViewForOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createViewForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProjectView.class, "project-view.json")));

        final GitHubProjectView result =
                api().createViewForUser("user_id", 3_000_000_000L, ProjectsCatalogFixtures.createProjectViewPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectView());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /users/user_id/projectsV2/3000000000/views");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createViewForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createViewForUser("user_id", 3_000_000_000L, ProjectsCatalogFixtures.createProjectViewPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createViewForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubProjectsViewsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createViewForUser("user_id", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createViewForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsViewsApi api = api();
        final GitHubCreateProjectViewPayload payload = ProjectsCatalogFixtures.createProjectViewPayload();

        final Throwable thrown = catchThrowable(() -> api.createViewForUser(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("userId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
