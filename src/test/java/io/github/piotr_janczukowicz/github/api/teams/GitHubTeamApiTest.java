package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubTeamApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubTeamApi api() {
        return new GitHubTeamApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubTeamApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final GitHubPage<GitHubTeam> page = api().list("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final GitHubPage<GitHubTeam> page = api().list("org", TeamsCatalogFixtures.listTeamsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("team_type", "all");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final GitHubPage<GitHubTeam> page = api().list("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final GitHubPage<GitHubTeam> page =
                api().list("org", TeamsCatalogFixtures.listTeamsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("team_type", "all");
        });
    }

    @Test
    void list_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list("org", (GitHubListTeamsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.list("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void list_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamFull.class, "team-full.json")));

        final GitHubTeamFull result = api().create("org", TeamsCatalogFixtures.createTeamPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(TeamsCatalogFixtures.teamFull());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/teams");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void create_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().create("org", TeamsCatalogFixtures.createTeamPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void create_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.create("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void create_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();
        final GitHubCreateTeamPayload payload = TeamsCatalogFixtures.createTeamPayload();

        final Throwable thrown = catchThrowable(() -> api.create(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getByName_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamFull.class, "team-full.json")));

        final Optional<GitHubTeamFull> result = api().getByName("org", "team_slug");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TeamsCatalogFixtures.teamFull());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams/team_slug");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getByName_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubTeamFull> result = api().getByName("org", "team_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getByName_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getByName(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateInOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamFull.class, "team-full.json")));

        final GitHubTeamFull result = api().updateInOrg("org", "team_slug", TeamsCatalogFixtures.updateTeamPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(TeamsCatalogFixtures.teamFull());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/teams/team_slug");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateInOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateInOrg("org", "team_slug", TeamsCatalogFixtures.updateTeamPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateInOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateInOrg("org", "team_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();
        final GitHubUpdateTeamPayload payload = TeamsCatalogFixtures.updateTeamPayload();

        final Throwable thrown = catchThrowable(() -> api.updateInOrg(value, "team_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateInOrgWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamFull.class, "team-full.json")));

        final GitHubTeamFull result = api().updateInOrg("org", "team_slug");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(TeamsCatalogFixtures.teamFull());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/teams/team_slug");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateInOrgWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateInOrg("org", "team_slug"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateInOrgWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateInOrg(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteInOrg("org", "team_slug");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /orgs/org/teams/team_slug");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteInOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteInOrg("org", "team_slug"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteInOrg(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposInOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page = api().listReposInOrg("org", "team_slug");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams/team_slug/repos");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReposInOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listReposInOrg("org", "team_slug", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams/team_slug/repos");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReposInOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReposInOrg("org", "team_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposInOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReposInOrg("org", "team_slug", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listReposInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReposInOrg(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkPermissionsForRepoInOrg_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists = api().checkPermissionsForRepoInOrg("org", "team_slug", "owner", "repo");

        assertThat(exists).isTrue();
    }

    @Test
    void checkPermissionsForRepoInOrg_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists = api().checkPermissionsForRepoInOrg("org", "team_slug", "owner", "repo");

        assertThat(exists).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkPermissionsForRepoInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.checkPermissionsForRepoInOrg(value, "team_slug", "owner", "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkPermissionsForRepoInOrgRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamRepository.class, "team-repository.json")));

        final Optional<GitHubTeamRepository> result =
                api().checkPermissionsForRepoInOrgRepository("org", "team_slug", "owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TeamsCatalogFixtures.teamRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/teams/team_slug/repos/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.v3.repository+json");
        });
    }

    @Test
    void checkPermissionsForRepoInOrgRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubTeamRepository> result =
                api().checkPermissionsForRepoInOrgRepository("org", "team_slug", "owner", "repo");

        assertThat(result).isEmpty();
    }

    @Test
    void checkPermissionsForRepoInOrgRepository_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubTeamRepository> result =
                api().checkPermissionsForRepoInOrgRepository("org", "team_slug", "owner", "repo");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkPermissionsForRepoInOrgRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.checkPermissionsForRepoInOrgRepository(value, "team_slug", "owner", "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addOrUpdateRepoPermissionsInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addOrUpdateRepoPermissionsInOrg(
                        "org",
                        "team_slug",
                        "owner",
                        "repo",
                        TeamsCatalogFixtures.upsertTeamRepositoryPermissionPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/teams/team_slug/repos/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"permission\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addOrUpdateRepoPermissionsInOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addOrUpdateRepoPermissionsInOrg(
                        "org",
                        "team_slug",
                        "owner",
                        "repo",
                        TeamsCatalogFixtures.upsertTeamRepositoryPermissionPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addOrUpdateRepoPermissionsInOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addOrUpdateRepoPermissionsInOrg("org", "team_slug", "owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addOrUpdateRepoPermissionsInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();
        final GitHubUpsertTeamRepositoryPermissionPayload payload =
                TeamsCatalogFixtures.upsertTeamRepositoryPermissionPayload();

        final Throwable thrown =
                catchThrowable(() -> api.addOrUpdateRepoPermissionsInOrg(value, "team_slug", "owner", "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addOrUpdateRepoPermissionsInOrgWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addOrUpdateRepoPermissionsInOrg("org", "team_slug", "owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/teams/team_slug/repos/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addOrUpdateRepoPermissionsInOrgWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().addOrUpdateRepoPermissionsInOrg("org", "team_slug", "owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addOrUpdateRepoPermissionsInOrgWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addOrUpdateRepoPermissionsInOrg(value, "team_slug", "owner", "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeRepoInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeRepoInOrg("org", "team_slug", "owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/teams/team_slug/repos/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeRepoInOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeRepoInOrg("org", "team_slug", "owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeRepoInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeRepoInOrg(value, "team_slug", "owner", "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listChildInOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final GitHubPage<GitHubTeam> page = api().listChildInOrg("org", "team_slug");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams/team_slug/teams");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listChildInOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final GitHubPage<GitHubTeam> page = api().listChildInOrg("org", "team_slug", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams/team_slug/teams");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listChildInOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listChildInOrg("org", "team_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listChildInOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listChildInOrg("org", "team_slug", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listChildInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listChildInOrg(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getLegacy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamFull.class, "team-full.json")));

        final Optional<GitHubTeamFull> result = api().getLegacy(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TeamsCatalogFixtures.teamFull());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /teams/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getLegacy_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubTeamFull> result = api().getLegacy(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void updateLegacy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamFull.class, "team-full.json")));

        final GitHubTeamFull result =
                api().updateLegacy(3_000_000_000L, TeamsCatalogFixtures.updateTeamLegacyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(TeamsCatalogFixtures.teamFull());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /teams/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateLegacy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateLegacy(3_000_000_000L, TeamsCatalogFixtures.updateTeamLegacyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateLegacy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateLegacy(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteLegacy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteLegacy(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /teams/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteLegacy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteLegacy(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void listReposLegacy_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page = api().listReposLegacy(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /teams/3000000000/repos");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReposLegacy_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listReposLegacy(3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /teams/3000000000/repos");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReposLegacy_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReposLegacy(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReposLegacy_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReposLegacy(3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkPermissionsForRepoLegacy_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists = api().checkPermissionsForRepoLegacy(3_000_000_000L, "owner", "repo");

        assertThat(exists).isTrue();
    }

    @Test
    void checkPermissionsForRepoLegacy_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists = api().checkPermissionsForRepoLegacy(3_000_000_000L, "owner", "repo");

        assertThat(exists).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkPermissionsForRepoLegacy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkPermissionsForRepoLegacy(3_000_000_000L, value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkPermissionsForRepoLegacyRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamRepository.class, "team-repository.json")));

        final Optional<GitHubTeamRepository> result =
                api().checkPermissionsForRepoLegacyRepository(3_000_000_000L, "owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TeamsCatalogFixtures.teamRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /teams/3000000000/repos/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.v3.repository+json");
        });
    }

    @Test
    void checkPermissionsForRepoLegacyRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubTeamRepository> result =
                api().checkPermissionsForRepoLegacyRepository(3_000_000_000L, "owner", "repo");

        assertThat(result).isEmpty();
    }

    @Test
    void checkPermissionsForRepoLegacyRepository_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubTeamRepository> result =
                api().checkPermissionsForRepoLegacyRepository(3_000_000_000L, "owner", "repo");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkPermissionsForRepoLegacyRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.checkPermissionsForRepoLegacyRepository(3_000_000_000L, value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addOrUpdateRepoPermissionsLegacy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addOrUpdateRepoPermissionsLegacy(
                        3_000_000_000L,
                        "owner",
                        "repo",
                        TeamsCatalogFixtures.upsertTeamRepositoryPermissionLegacyPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /teams/3000000000/repos/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"permission\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addOrUpdateRepoPermissionsLegacy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addOrUpdateRepoPermissionsLegacy(
                        3_000_000_000L,
                        "owner",
                        "repo",
                        TeamsCatalogFixtures.upsertTeamRepositoryPermissionLegacyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addOrUpdateRepoPermissionsLegacy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addOrUpdateRepoPermissionsLegacy(3_000_000_000L, "owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addOrUpdateRepoPermissionsLegacy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();
        final GitHubUpsertTeamRepositoryPermissionLegacyPayload payload =
                TeamsCatalogFixtures.upsertTeamRepositoryPermissionLegacyPayload();

        final Throwable thrown =
                catchThrowable(() -> api.addOrUpdateRepoPermissionsLegacy(3_000_000_000L, value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addOrUpdateRepoPermissionsLegacyWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addOrUpdateRepoPermissionsLegacy(3_000_000_000L, "owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /teams/3000000000/repos/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addOrUpdateRepoPermissionsLegacyWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().addOrUpdateRepoPermissionsLegacy(3_000_000_000L, "owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addOrUpdateRepoPermissionsLegacyWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addOrUpdateRepoPermissionsLegacy(3_000_000_000L, value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeRepoLegacy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeRepoLegacy(3_000_000_000L, "owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /teams/3000000000/repos/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeRepoLegacy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeRepoLegacy(3_000_000_000L, "owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeRepoLegacy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeRepoLegacy(3_000_000_000L, value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listChildLegacy_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final GitHubPage<GitHubTeam> page = api().listChildLegacy(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /teams/3000000000/teams");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listChildLegacy_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final GitHubPage<GitHubTeam> page = api().listChildLegacy(3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /teams/3000000000/teams");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listChildLegacy_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listChildLegacy(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listChildLegacy_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listChildLegacy(3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeamFull.class, "team-full.json") + "]"));

        final GitHubPage<GitHubTeamFull> page = api().listForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(TeamsCatalogFixtures.teamFull());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/teams");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeamFull.class, "team-full.json") + "]"));

        final GitHubPage<GitHubTeamFull> page = api().listForAuthenticatedUser(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(TeamsCatalogFixtures.teamFull());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/teams");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listForAuthenticatedUser(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
