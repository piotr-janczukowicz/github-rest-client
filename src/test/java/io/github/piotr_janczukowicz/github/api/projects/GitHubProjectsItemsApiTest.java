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
class GitHubProjectsItemsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubProjectsItemsApi api() {
        return new GitHubProjectsItemsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubProjectsItemsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listItemsForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page = api().listItemsForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/projectsV2/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listItemsForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page =
                api().listItemsForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.listProjectItemsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/projectsV2/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listItemsForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page =
                api().listItemsForOrg("org", 3_000_000_000L, GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/projectsV2/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listItemsForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page = api().listItemsForOrg(
                        "org",
                        3_000_000_000L,
                        ProjectsCatalogFixtures.listProjectItemsFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/projectsV2/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listItemsForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listItemsForOrg("org", 3_000_000_000L, (GitHubListProjectItemsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listItemsForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listItemsForOrg("org", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listItemsForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubProjectsItemsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listItemsForOrg("org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listItemsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listItemsForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addItemForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubProjectItemSimple.class, "project-item-simple.json")));

        final GitHubProjectItemSimple result =
                api().addItemForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.addProjectItemPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectItemSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/projectsV2/3000000000/items");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addItemForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().addItemForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.addProjectItemPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addItemForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addItemForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addItemForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsItemsApi api = api();
        final GitHubAddProjectItemPayload payload = ProjectsCatalogFixtures.addProjectItemPayload();

        final Throwable thrown = catchThrowable(() -> api.addItemForOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProjectItem.class, "project-item.json")));

        final Optional<GitHubProjectItem> result = api().getOrgItem("org", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/projectsV2/3000000000/items/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrgItem_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubProjectItem> result = api().getOrgItem("org", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getOrgItem_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProjectItem.class, "project-item.json")));

        api().getOrgItem("org", 3_000_000_000L, 3_000_000_000L, ProjectsCatalogFixtures.listProjectViewItemsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("fields", "text");
    }

    @Test
    void getOrgItem_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgItem("org", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrgItem_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgItem(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateItemForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProjectItem.class, "project-item.json")));

        final GitHubProjectItem result = api().updateItemForOrg(
                        "org", 3_000_000_000L, 3_000_000_000L, ProjectsCatalogFixtures.updateProjectItemPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/projectsV2/3000000000/items/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"fields\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateItemForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateItemForOrg(
                        "org", 3_000_000_000L, 3_000_000_000L, ProjectsCatalogFixtures.updateProjectItemPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateItemForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateItemForOrg("org", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateItemForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsItemsApi api = api();
        final GitHubUpdateProjectItemPayload payload = ProjectsCatalogFixtures.updateProjectItemPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateItemForOrg(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteItemForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteItemForOrg("org", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/projectsV2/3000000000/items/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteItemForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteItemForOrg("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteItemForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteItemForOrg(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listViewItemsForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page = api().listViewItemsForOrg("org", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/projectsV2/3000000000/views/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listViewItemsForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page = api().listViewItemsForOrg(
                        "org", 3_000_000_000L, 3_000_000_000L, ProjectsCatalogFixtures.listProjectViewItemsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/projectsV2/3000000000/views/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("fields", "text");
        });
    }

    @Test
    void listViewItemsForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page =
                api().listViewItemsForOrg("org", 3_000_000_000L, 3_000_000_000L, GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/projectsV2/3000000000/views/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listViewItemsForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page = api().listViewItemsForOrg(
                        "org",
                        3_000_000_000L,
                        3_000_000_000L,
                        ProjectsCatalogFixtures.listProjectViewItemsFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/projectsV2/3000000000/views/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("fields", "text");
        });
    }

    @Test
    void listViewItemsForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listViewItemsForOrg(
                "org", 3_000_000_000L, 3_000_000_000L, (GitHubListProjectViewItemsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listViewItemsForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listViewItemsForOrg("org", 3_000_000_000L, 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listViewItemsForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubProjectsItemsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown =
                catchThrowable(() -> api.listViewItemsForOrg("org", 3_000_000_000L, 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listViewItemsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listViewItemsForOrg(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listItemsForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page = api().listItemsForUser("username", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listItemsForUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page =
                api().listItemsForUser("username", 3_000_000_000L, ProjectsCatalogFixtures.listProjectItemsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listItemsForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page =
                api().listItemsForUser("username", 3_000_000_000L, GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listItemsForUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page = api().listItemsForUser(
                        "username",
                        3_000_000_000L,
                        ProjectsCatalogFixtures.listProjectItemsFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listItemsForUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listItemsForUser("username", 3_000_000_000L, (GitHubListProjectItemsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listItemsForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listItemsForUser("username", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listItemsForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubProjectsItemsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listItemsForUser("username", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listItemsForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listItemsForUser(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addItemForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubProjectItemSimple.class, "project-item-simple.json")));

        final GitHubProjectItemSimple result =
                api().addItemForUser("username", 3_000_000_000L, ProjectsCatalogFixtures.addProjectItemPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectItemSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /users/username/projectsV2/3000000000/items");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addItemForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().addItemForUser("username", 3_000_000_000L, ProjectsCatalogFixtures.addProjectItemPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addItemForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addItemForUser("username", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addItemForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsItemsApi api = api();
        final GitHubAddProjectItemPayload payload = ProjectsCatalogFixtures.addProjectItemPayload();

        final Throwable thrown = catchThrowable(() -> api.addItemForUser(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUserItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProjectItem.class, "project-item.json")));

        final Optional<GitHubProjectItem> result = api().getUserItem("username", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000/items/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getUserItem_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubProjectItem> result = api().getUserItem("username", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getUserItem_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProjectItem.class, "project-item.json")));

        api().getUserItem(
                        "username",
                        3_000_000_000L,
                        3_000_000_000L,
                        ProjectsCatalogFixtures.listProjectViewItemsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("fields", "text");
    }

    @Test
    void getUserItem_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getUserItem("username", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getUserItem_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getUserItem(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateItemForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProjectItem.class, "project-item.json")));

        final GitHubProjectItem result = api().updateItemForUser(
                        "username", 3_000_000_000L, 3_000_000_000L, ProjectsCatalogFixtures.updateProjectItemPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /users/username/projectsV2/3000000000/items/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"fields\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateItemForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateItemForUser(
                        "username",
                        3_000_000_000L,
                        3_000_000_000L,
                        ProjectsCatalogFixtures.updateProjectItemPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateItemForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateItemForUser("username", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateItemForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsItemsApi api = api();
        final GitHubUpdateProjectItemPayload payload = ProjectsCatalogFixtures.updateProjectItemPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateItemForUser(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteItemForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteItemForUser("username", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /users/username/projectsV2/3000000000/items/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteItemForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteItemForUser("username", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteItemForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteItemForUser(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listViewItemsForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page =
                api().listViewItemsForUser("username", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000/views/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listViewItemsForUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page = api().listViewItemsForUser(
                        "username",
                        3_000_000_000L,
                        3_000_000_000L,
                        ProjectsCatalogFixtures.listProjectViewItemsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000/views/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("fields", "text");
        });
    }

    @Test
    void listViewItemsForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page =
                api().listViewItemsForUser("username", 3_000_000_000L, 3_000_000_000L, GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000/views/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listViewItemsForUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final GitHubPage<GitHubProjectItem> page = api().listViewItemsForUser(
                        "username",
                        3_000_000_000L,
                        3_000_000_000L,
                        ProjectsCatalogFixtures.listProjectViewItemsFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/projectsV2/3000000000/views/3000000000/items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("fields", "text");
        });
    }

    @Test
    void listViewItemsForUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listViewItemsForUser(
                "username", 3_000_000_000L, 3_000_000_000L, (GitHubListProjectViewItemsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listViewItemsForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listViewItemsForUser("username", 3_000_000_000L, 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listViewItemsForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubProjectsItemsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown =
                catchThrowable(() -> api.listViewItemsForUser("username", 3_000_000_000L, 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listViewItemsForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listViewItemsForUser(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
