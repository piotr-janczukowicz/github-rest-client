package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubActionsSelfHostedRunnerGroupsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActionsSelfHostedRunnerGroupsApi api() {
        return new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsSelfHostedRunnerGroupsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listSelfHostedRunnerGroupsForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerGroups.class, "runner-groups.json")));

        final GitHubPage<GitHubRunnerGroupsOrg> page = api().listSelfHostedRunnerGroupsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroups().runnerGroups());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/runner-groups");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelfHostedRunnerGroupsForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerGroups.class, "runner-groups.json")));

        final GitHubPage<GitHubRunnerGroupsOrg> page = api().listSelfHostedRunnerGroupsForOrg(
                        "org", ActionsCatalogFixtures.listSelfHostedRunnerGroupsForOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroups().runnerGroups());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/runner-groups");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("visible_to_repository", "visible_to_repository");
        });
    }

    @Test
    void listSelfHostedRunnerGroupsForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerGroups.class, "runner-groups.json")));

        final GitHubPage<GitHubRunnerGroupsOrg> page =
                api().listSelfHostedRunnerGroupsForOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroups().runnerGroups());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/runner-groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelfHostedRunnerGroupsForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerGroups.class, "runner-groups.json")));

        final GitHubPage<GitHubRunnerGroupsOrg> page = api().listSelfHostedRunnerGroupsForOrg(
                        "org",
                        ActionsCatalogFixtures.listSelfHostedRunnerGroupsForOrgFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroups().runnerGroups());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/runner-groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("visible_to_repository", "visible_to_repository");
        });
    }

    @Test
    void listSelfHostedRunnerGroupsForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listSelfHostedRunnerGroupsForOrg("org", (GitHubListSelfHostedRunnerGroupsForOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnerGroupsForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSelfHostedRunnerGroupsForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnerGroupsForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnerGroupsForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSelfHostedRunnerGroupsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnerGroupsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSelfHostedRunnerGroupForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerGroupsOrg.class, "runner-groups-org.json")));

        final GitHubRunnerGroupsOrg result = api().createSelfHostedRunnerGroupForOrg(
                        "org", ActionsCatalogFixtures.createSelfHostedRunnerGroupForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerGroupsOrg());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/actions/runner-groups");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSelfHostedRunnerGroupForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSelfHostedRunnerGroupForOrg(
                        "org", ActionsCatalogFixtures.createSelfHostedRunnerGroupForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createSelfHostedRunnerGroupForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createSelfHostedRunnerGroupForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSelfHostedRunnerGroupForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubCreateSelfHostedRunnerGroupForOrgPayload payload =
                ActionsCatalogFixtures.createSelfHostedRunnerGroupForOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.createSelfHostedRunnerGroupForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSelfHostedRunnerGroupForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerGroupsOrg.class, "runner-groups-org.json")));

        final Optional<GitHubRunnerGroupsOrg> result = api().getSelfHostedRunnerGroupForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.runnerGroupsOrg());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/runner-groups/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSelfHostedRunnerGroupForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRunnerGroupsOrg> result = api().getSelfHostedRunnerGroupForOrg("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSelfHostedRunnerGroupForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSelfHostedRunnerGroupForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSelfHostedRunnerGroupForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerGroupsOrg.class, "runner-groups-org.json")));

        final GitHubRunnerGroupsOrg result = api().updateSelfHostedRunnerGroupForOrg(
                        "org", 3_000_000_000L, ActionsCatalogFixtures.updateSelfHostedRunnerGroupForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerGroupsOrg());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/actions/runner-groups/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateSelfHostedRunnerGroupForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateSelfHostedRunnerGroupForOrg(
                        "org", 3_000_000_000L, ActionsCatalogFixtures.updateSelfHostedRunnerGroupForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateSelfHostedRunnerGroupForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateSelfHostedRunnerGroupForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSelfHostedRunnerGroupForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubUpdateSelfHostedRunnerGroupForOrgPayload payload =
                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForOrgPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateSelfHostedRunnerGroupForOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSelfHostedRunnerGroupFromOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteSelfHostedRunnerGroupFromOrg("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/runner-groups/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSelfHostedRunnerGroupFromOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteSelfHostedRunnerGroupFromOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSelfHostedRunnerGroupFromOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteSelfHostedRunnerGroupFromOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listGithubHostedRunnersInGroupForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listGithubHostedRunnersInGroupForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listGithubHostedRunnersInGroupForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listGithubHostedRunnersInGroupForOrg("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listGithubHostedRunnersInGroupForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerGroupHostedRunners.class, "runner-group-hosted-runners.json")));

        final GitHubPage<GitHubActionsHostedRunner> page =
                api().listGithubHostedRunnersInGroupForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroupHostedRunners().runners());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/runner-groups/3000000000/hosted-runners");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listGithubHostedRunnersInGroupForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerGroupHostedRunners.class, "runner-group-hosted-runners.json")));

        final GitHubPage<GitHubActionsHostedRunner> page =
                api().listGithubHostedRunnersInGroupForOrg("org", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroupHostedRunners().runners());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/runner-groups/3000000000/hosted-runners");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listGithubHostedRunnersInGroupForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listGithubHostedRunnersInGroupForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listGithubHostedRunnersInGroupForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listGithubHostedRunnersInGroupForOrg("org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listGithubHostedRunnersInGroupForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listGithubHostedRunnersInGroupForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoAccessToSelfHostedRunnerGroupInOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubRunnerGroupRepositories.class, "runner-group-repositories.json")));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroupRepositories().repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/runner-groups/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepoAccessToSelfHostedRunnerGroupInOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubRunnerGroupRepositories.class, "runner-group-repositories.json")));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroupRepositories().repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/runner-groups/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoAccessToSelfHostedRunnerGroupInOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoAccessToSelfHostedRunnerGroupInOrg_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoAccessToSelfHostedRunnerGroupInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepoAccessToSelfHostedRunnerGroupInOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setRepoAccessToSelfHostedRunnerGroupInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setRepoAccessToSelfHostedRunnerGroupInOrg(
                        "org",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setRepoAccessToSelfHostedRunnerGroupInOrgPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/runner-groups/3000000000/repositories");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_repository_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setRepoAccessToSelfHostedRunnerGroupInOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setRepoAccessToSelfHostedRunnerGroupInOrg(
                        "org",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setRepoAccessToSelfHostedRunnerGroupInOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setRepoAccessToSelfHostedRunnerGroupInOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setRepoAccessToSelfHostedRunnerGroupInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayload payload =
                ActionsCatalogFixtures.setRepoAccessToSelfHostedRunnerGroupInOrgPayload();

        final Throwable thrown =
                catchThrowable(() -> api.setRepoAccessToSelfHostedRunnerGroupInOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addRepoAccessToSelfHostedRunnerGroupInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/runner-groups/3000000000/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addRepoAccessToSelfHostedRunnerGroupInOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().addRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addRepoAccessToSelfHostedRunnerGroupInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.addRepoAccessToSelfHostedRunnerGroupInOrg(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeRepoAccessToSelfHostedRunnerGroupInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/runner-groups/3000000000/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeRepoAccessToSelfHostedRunnerGroupInOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().removeRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeRepoAccessToSelfHostedRunnerGroupInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.removeRepoAccessToSelfHostedRunnerGroupInOrg(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnersInGroupForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRunnerGroupRunners.class, "runner-group-runners.json")));

        final GitHubPage<GitHubRunner> page = api().listSelfHostedRunnersInGroupForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroupRunners().runners());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/runner-groups/3000000000/runners");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelfHostedRunnersInGroupForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRunnerGroupRunners.class, "runner-group-runners.json")));

        final GitHubPage<GitHubRunner> page =
                api().listSelfHostedRunnersInGroupForOrg("org", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroupRunners().runners());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/runner-groups/3000000000/runners");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelfHostedRunnersInGroupForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSelfHostedRunnersInGroupForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnersInGroupForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listSelfHostedRunnersInGroupForOrg("org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSelfHostedRunnersInGroupForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnersInGroupForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setSelfHostedRunnersInGroupForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setSelfHostedRunnersInGroupForOrg(
                        "org", 3_000_000_000L, ActionsCatalogFixtures.setSelfHostedRunnersInGroupForOrgPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/runner-groups/3000000000/runners");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"runners\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setSelfHostedRunnersInGroupForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setSelfHostedRunnersInGroupForOrg(
                        "org", 3_000_000_000L, ActionsCatalogFixtures.setSelfHostedRunnersInGroupForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setSelfHostedRunnersInGroupForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setSelfHostedRunnersInGroupForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setSelfHostedRunnersInGroupForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubSetSelfHostedRunnersInGroupForOrgPayload payload =
                ActionsCatalogFixtures.setSelfHostedRunnersInGroupForOrgPayload();

        final Throwable thrown =
                catchThrowable(() -> api.setSelfHostedRunnersInGroupForOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addSelfHostedRunnerToGroupForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addSelfHostedRunnerToGroupForOrg("org", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/runner-groups/3000000000/runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addSelfHostedRunnerToGroupForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().addSelfHostedRunnerToGroupForOrg("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addSelfHostedRunnerToGroupForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addSelfHostedRunnerToGroupForOrg(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeSelfHostedRunnerFromGroupForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeSelfHostedRunnerFromGroupForOrg("org", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/runner-groups/3000000000/runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeSelfHostedRunnerFromGroupForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().removeSelfHostedRunnerFromGroupForOrg("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeSelfHostedRunnerFromGroupForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeSelfHostedRunnerFromGroupForOrg(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnerGroupsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listSelfHostedRunnerGroupsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listSelfHostedRunnerGroupsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listSelfHostedRunnerGroupsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listSelfHostedRunnerGroupsForEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerGroupsForEnterprise.class, "runner-groups-for-enterprise.json")));

        final GitHubPage<GitHubRunnerGroupsEnterprise> page =
                api().listSelfHostedRunnerGroupsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroupsForEnterprise().runnerGroups());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runner-groups");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelfHostedRunnerGroupsForEnterprise_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerGroupsForEnterprise.class, "runner-groups-for-enterprise.json")));

        final GitHubPage<GitHubRunnerGroupsEnterprise> page = api().listSelfHostedRunnerGroupsForEnterprise(
                        "enterprise", ActionsCatalogFixtures.listSelfHostedRunnerGroupsForEnterpriseFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroupsForEnterprise().runnerGroups());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runner-groups");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("visible_to_organization", "visible_to_organization");
        });
    }

    @Test
    void listSelfHostedRunnerGroupsForEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerGroupsForEnterprise.class, "runner-groups-for-enterprise.json")));

        final GitHubPage<GitHubRunnerGroupsEnterprise> page =
                api().listSelfHostedRunnerGroupsForEnterprise("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroupsForEnterprise().runnerGroups());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runner-groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelfHostedRunnerGroupsForEnterprise_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerGroupsForEnterprise.class, "runner-groups-for-enterprise.json")));

        final GitHubPage<GitHubRunnerGroupsEnterprise> page = api().listSelfHostedRunnerGroupsForEnterprise(
                        "enterprise",
                        ActionsCatalogFixtures.listSelfHostedRunnerGroupsForEnterpriseFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnerGroupsForEnterprise().runnerGroups());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runner-groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("visible_to_organization", "visible_to_organization");
        });
    }

    @Test
    void listSelfHostedRunnerGroupsForEnterprise_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnerGroupsForEnterprise(
                "enterprise", (GitHubListSelfHostedRunnerGroupsForEnterpriseFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnerGroupsForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listSelfHostedRunnerGroupsForEnterprise("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnerGroupsForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listSelfHostedRunnerGroupsForEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSelfHostedRunnerGroupsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnerGroupsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSelfHostedRunnerGroupForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createSelfHostedRunnerGroupForEnterprise(
                "enterprise", ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createSelfHostedRunnerGroupForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createSelfHostedRunnerGroupForEnterprise(
                "enterprise", ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createSelfHostedRunnerGroupForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubRunnerGroupsEnterprise.class, "runner-groups-enterprise.json")));

        final GitHubRunnerGroupsEnterprise result = api().createSelfHostedRunnerGroupForEnterprise(
                        "enterprise", ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerGroupsEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/actions/runner-groups");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSelfHostedRunnerGroupForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSelfHostedRunnerGroupForEnterprise(
                        "enterprise", ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createSelfHostedRunnerGroupForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createSelfHostedRunnerGroupForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSelfHostedRunnerGroupForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubCreateSelfHostedRunnerGroupForEnterprisePayload payload =
                ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload();

        final Throwable thrown = catchThrowable(() -> api.createSelfHostedRunnerGroupForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSelfHostedRunnerGroupForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSelfHostedRunnerGroupForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSelfHostedRunnerGroupForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubRunnerGroupsEnterprise.class, "runner-groups-enterprise.json")));

        final Optional<GitHubRunnerGroupsEnterprise> result =
                api().getSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.runnerGroupsEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runner-groups/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSelfHostedRunnerGroupForEnterprise_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRunnerGroupsEnterprise> result =
                api().getSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSelfHostedRunnerGroupForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSelfHostedRunnerGroupForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateSelfHostedRunnerGroupForEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateSelfHostedRunnerGroupForEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubRunnerGroupsEnterprise.class, "runner-groups-enterprise.json")));

        final GitHubRunnerGroupsEnterprise result = api().updateSelfHostedRunnerGroupForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.updateSelfHostedRunnerGroupForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerGroupsEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/actions/runner-groups/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateSelfHostedRunnerGroupForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.updateSelfHostedRunnerGroupForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSelfHostedRunnerGroupForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubUpdateSelfHostedRunnerGroupForEnterprisePayload payload =
                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForEnterprisePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateSelfHostedRunnerGroupForEnterprise(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterpriseWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updateSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterpriseWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updateSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterpriseWithoutBody_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubRunnerGroupsEnterprise.class, "runner-groups-enterprise.json")));

        final GitHubRunnerGroupsEnterprise result =
                api().updateSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerGroupsEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/actions/runner-groups/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterpriseWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSelfHostedRunnerGroupForEnterpriseWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateSelfHostedRunnerGroupForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSelfHostedRunnerGroupFromEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deleteSelfHostedRunnerGroupFromEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteSelfHostedRunnerGroupFromEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deleteSelfHostedRunnerGroupFromEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteSelfHostedRunnerGroupFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteSelfHostedRunnerGroupFromEnterprise("enterprise", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/actions/runner-groups/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSelfHostedRunnerGroupFromEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteSelfHostedRunnerGroupFromEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSelfHostedRunnerGroupFromEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteSelfHostedRunnerGroupFromEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.listOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.listOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerGroupOrganizationsForEnterprise.class,
                                "runner-group-organizations-for-enterprise.json")));

        final GitHubPage<GitHubOrganizationSimple> page =
                api().listOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.runnerGroupOrganizationsForEnterprise()
                            .organizations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runner-groups/3000000000/organizations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerGroupOrganizationsForEnterprise.class,
                                "runner-group-organizations-for-enterprise.json")));

        final GitHubPage<GitHubOrganizationSimple> page = api().listOrgAccessToSelfHostedRunnerGroupInEnterprise(
                        "enterprise", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.runnerGroupOrganizationsForEnterprise()
                            .organizations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runner-groups/3000000000/organizations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(
                () -> api.listOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listOrgAccessToSelfHostedRunnerGroupInEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setOrgAccessToSelfHostedRunnerGroupInEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.setOrgAccessToSelfHostedRunnerGroupInEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setOrgAccessToSelfHostedRunnerGroupInEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.setOrgAccessToSelfHostedRunnerGroupInEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setOrgAccessToSelfHostedRunnerGroupInEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setOrgAccessToSelfHostedRunnerGroupInEnterprisePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/runner-groups/3000000000/organizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_organization_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setOrgAccessToSelfHostedRunnerGroupInEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setOrgAccessToSelfHostedRunnerGroupInEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.setOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayload payload =
                ActionsCatalogFixtures.setOrgAccessToSelfHostedRunnerGroupInEnterprisePayload();

        final Throwable thrown = catchThrowable(
                () -> api.setOrgAccessToSelfHostedRunnerGroupInEnterprise(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addOrgAccessToSelfHostedRunnerGroupInEnterprise(
                "enterprise", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addOrgAccessToSelfHostedRunnerGroupInEnterprise(
                "enterprise", 3_000_000_000L, 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/runner-groups/3000000000/organizations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().addOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.addOrgAccessToSelfHostedRunnerGroupInEnterprise(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeOrgAccessToSelfHostedRunnerGroupInEnterprise(
                "enterprise", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeOrgAccessToSelfHostedRunnerGroupInEnterprise(
                "enterprise", 3_000_000_000L, 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /enterprises/enterprise/actions/runner-groups/3000000000/organizations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().removeOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.removeOrgAccessToSelfHostedRunnerGroupInEnterprise(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnersInGroupForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.listSelfHostedRunnersInGroupForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listSelfHostedRunnersInGroupForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.listSelfHostedRunnersInGroupForEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listSelfHostedRunnersInGroupForEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerGroupRunnersForEnterprise.class,
                                "runner-group-runners-for-enterprise.json")));

        final GitHubPage<GitHubRunner> page =
                api().listSelfHostedRunnersInGroupForEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.runnerGroupRunnersForEnterprise()
                            .runners());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runner-groups/3000000000/runners");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelfHostedRunnersInGroupForEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerGroupRunnersForEnterprise.class,
                                "runner-group-runners-for-enterprise.json")));

        final GitHubPage<GitHubRunner> page = api().listSelfHostedRunnersInGroupForEnterprise(
                        "enterprise", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.runnerGroupRunnersForEnterprise()
                            .runners());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runner-groups/3000000000/runners");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelfHostedRunnersInGroupForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSelfHostedRunnersInGroupForEnterprise("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnersInGroupForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(
                () -> api.listSelfHostedRunnersInGroupForEnterprise("enterprise", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSelfHostedRunnersInGroupForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSelfHostedRunnersInGroupForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setSelfHostedRunnersInGroupForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setSelfHostedRunnersInGroupForEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.setSelfHostedRunnersInGroupForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setSelfHostedRunnersInGroupForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setSelfHostedRunnersInGroupForEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.setSelfHostedRunnersInGroupForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setSelfHostedRunnersInGroupForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setSelfHostedRunnersInGroupForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setSelfHostedRunnersInGroupForEnterprisePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/runner-groups/3000000000/runners");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"runners\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setSelfHostedRunnersInGroupForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setSelfHostedRunnersInGroupForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setSelfHostedRunnersInGroupForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setSelfHostedRunnersInGroupForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setSelfHostedRunnersInGroupForEnterprise("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setSelfHostedRunnersInGroupForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();
        final GitHubSetSelfHostedRunnersInGroupForEnterprisePayload payload =
                ActionsCatalogFixtures.setSelfHostedRunnersInGroupForEnterprisePayload();

        final Throwable thrown =
                catchThrowable(() -> api.setSelfHostedRunnersInGroupForEnterprise(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addSelfHostedRunnerToGroupForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.addSelfHostedRunnerToGroupForEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addSelfHostedRunnerToGroupForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.addSelfHostedRunnerToGroupForEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addSelfHostedRunnerToGroupForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addSelfHostedRunnerToGroupForEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/runner-groups/3000000000/runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addSelfHostedRunnerToGroupForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().addSelfHostedRunnerToGroupForEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addSelfHostedRunnerToGroupForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.addSelfHostedRunnerToGroupForEnterprise(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeSelfHostedRunnerFromGroupForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.removeSelfHostedRunnerFromGroupForEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeSelfHostedRunnerFromGroupForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi otherFlavor =
                new GitHubActionsSelfHostedRunnerGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.removeSelfHostedRunnerFromGroupForEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeSelfHostedRunnerFromGroupForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeSelfHostedRunnerFromGroupForEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/actions/runner-groups/3000000000/runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeSelfHostedRunnerFromGroupForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().removeSelfHostedRunnerFromGroupForEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeSelfHostedRunnerFromGroupForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnerGroupsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.removeSelfHostedRunnerFromGroupForEnterprise(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
