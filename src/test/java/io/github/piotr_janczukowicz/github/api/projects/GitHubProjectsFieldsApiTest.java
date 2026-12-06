package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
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
class GitHubProjectsFieldsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubProjectsFieldsApi api() {
        return new GitHubProjectsFieldsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubProjectsFieldsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listFieldsForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubProjectField.class, "project-field.json") + "]"));

        final GitHubPage<GitHubProjectField> page = api().listFieldsForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectField());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/projectsV2/3000000000/fields");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listFieldsForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubProjectField.class, "project-field.json") + "]"));

        final GitHubPage<GitHubProjectField> page =
                api().listFieldsForOrg("org", 3_000_000_000L, GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectField());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/projectsV2/3000000000/fields");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listFieldsForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubProjectsFieldsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listFieldsForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listFieldsForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubProjectsFieldsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listFieldsForOrg("org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listFieldsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsFieldsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listFieldsForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addFieldForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProjectField.class, "project-field.json")));

        final GitHubProjectField result =
                api().addFieldForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.addProjectFieldIssueField());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectField());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/projectsV2/3000000000/fields");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isNotEmpty();
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addFieldForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().addFieldForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.addProjectFieldIssueField()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addFieldForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubProjectsFieldsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addFieldForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addFieldForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsFieldsApi api = api();
        final GitHubAddProjectFieldPayload payload = ProjectsCatalogFixtures.addProjectFieldIssueField();

        final Throwable thrown = catchThrowable(() -> api.addFieldForOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getFieldForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProjectField.class, "project-field.json")));

        final Optional<GitHubProjectField> result = api().getFieldForOrg("org", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ProjectsCatalogFixtures.projectField());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/projectsV2/3000000000/fields/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getFieldForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubProjectField> result = api().getFieldForOrg("org", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getFieldForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsFieldsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getFieldForOrg(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listFieldsForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubProjectField.class, "project-field.json") + "]"));

        final GitHubPage<GitHubProjectField> page = api().listFieldsForUser("username", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectField());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000/fields");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listFieldsForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubProjectField.class, "project-field.json") + "]"));

        final GitHubPage<GitHubProjectField> page =
                api().listFieldsForUser("username", 3_000_000_000L, GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectField());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000/fields");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listFieldsForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubProjectsFieldsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listFieldsForUser("username", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listFieldsForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubProjectsFieldsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listFieldsForUser("username", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listFieldsForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsFieldsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listFieldsForUser(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addFieldForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProjectField.class, "project-field.json")));

        final GitHubProjectField result =
                api().addFieldForUser("username", 3_000_000_000L, ProjectsCatalogFixtures.addProjectFieldBasic());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectField());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /users/username/projectsV2/3000000000/fields");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isNotEmpty();
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addFieldForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().addFieldForUser("username", 3_000_000_000L, ProjectsCatalogFixtures.addProjectFieldBasic()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addFieldForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubProjectsFieldsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addFieldForUser("username", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addFieldForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsFieldsApi api = api();
        final GitHubAddFieldForUserPayload payload = ProjectsCatalogFixtures.addProjectFieldBasic();

        final Throwable thrown = catchThrowable(() -> api.addFieldForUser(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getFieldForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProjectField.class, "project-field.json")));

        final Optional<GitHubProjectField> result = api().getFieldForUser("username", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ProjectsCatalogFixtures.projectField());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000/fields/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getFieldForUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubProjectField> result = api().getFieldForUser("username", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getFieldForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsFieldsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getFieldForUser(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
