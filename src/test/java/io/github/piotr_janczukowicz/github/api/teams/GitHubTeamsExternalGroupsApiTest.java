package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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
class GitHubTeamsExternalGroupsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubTeamsExternalGroupsApi api() {
        return new GitHubTeamsExternalGroupsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubTeamsExternalGroupsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void externalIdpGroupInfoForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubTeamsExternalGroupsApi otherFlavor =
                new GitHubTeamsExternalGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.externalIdpGroupInfoForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void externalIdpGroupInfoForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubTeamsExternalGroupsApi otherFlavor =
                new GitHubTeamsExternalGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.externalIdpGroupInfoForOrg("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void externalIdpGroupInfoForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubExternalGroup.class, "external-group.json")));

        final Optional<GitHubExternalGroup> result = api().externalIdpGroupInfoForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TeamsCatalogFixtures.externalGroup());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/external-group/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void externalIdpGroupInfoForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubExternalGroup> result = api().externalIdpGroupInfoForOrg("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void externalIdpGroupInfoForOrg_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubExternalGroup.class, "external-group.json")));

        api().externalIdpGroupInfoForOrg("org", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void externalIdpGroupInfoForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamsExternalGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.externalIdpGroupInfoForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void externalIdpGroupInfoForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamsExternalGroupsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.externalIdpGroupInfoForOrg("org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void externalIdpGroupInfoForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsExternalGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.externalIdpGroupInfoForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listExternalIdpGroupsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubTeamsExternalGroupsApi otherFlavor =
                new GitHubTeamsExternalGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listExternalIdpGroupsForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listExternalIdpGroupsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubTeamsExternalGroupsApi otherFlavor =
                new GitHubTeamsExternalGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listExternalIdpGroupsForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listExternalIdpGroupsForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubExternalGroups.class, "external-groups.json")));

        final GitHubPage<GitHubExternalGroupsGroup> page = api().listExternalIdpGroupsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            TeamsCatalogFixtures.externalGroups().groups());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/external-groups");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listExternalIdpGroupsForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubExternalGroups.class, "external-groups.json")));

        final GitHubPage<GitHubExternalGroupsGroup> page =
                api().listExternalIdpGroupsForOrg("org", TeamsCatalogFixtures.listExternalIdpGroupsForOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            TeamsCatalogFixtures.externalGroups().groups());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/external-groups");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("display_name", "display_name");
        });
    }

    @Test
    void listExternalIdpGroupsForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubExternalGroups.class, "external-groups.json")));

        final GitHubPage<GitHubExternalGroupsGroup> page =
                api().listExternalIdpGroupsForOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            TeamsCatalogFixtures.externalGroups().groups());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/external-groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listExternalIdpGroupsForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubExternalGroups.class, "external-groups.json")));

        final GitHubPage<GitHubExternalGroupsGroup> page = api().listExternalIdpGroupsForOrg(
                        "org", TeamsCatalogFixtures.listExternalIdpGroupsForOrgFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            TeamsCatalogFixtures.externalGroups().groups());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/external-groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("display_name", "display_name");
        });
    }

    @Test
    void listExternalIdpGroupsForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubTeamsExternalGroupsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listExternalIdpGroupsForOrg("org", (GitHubListExternalIdpGroupsForOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listExternalIdpGroupsForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamsExternalGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listExternalIdpGroupsForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listExternalIdpGroupsForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamsExternalGroupsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listExternalIdpGroupsForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listExternalIdpGroupsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsExternalGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listExternalIdpGroupsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listLinkedExternalIdpGroupsToTeamForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubTeamsExternalGroupsApi otherFlavor =
                new GitHubTeamsExternalGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listLinkedExternalIdpGroupsToTeamForOrg("org", "team_slug"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listLinkedExternalIdpGroupsToTeamForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubTeamsExternalGroupsApi otherFlavor =
                new GitHubTeamsExternalGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listLinkedExternalIdpGroupsToTeamForOrg("org", "team_slug"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listLinkedExternalIdpGroupsToTeamForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubExternalGroups.class, "external-groups.json")));

        final Optional<GitHubExternalGroups> result = api().listLinkedExternalIdpGroupsToTeamForOrg("org", "team_slug");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TeamsCatalogFixtures.externalGroups());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/teams/team_slug/external-groups");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listLinkedExternalIdpGroupsToTeamForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubExternalGroups> result = api().listLinkedExternalIdpGroupsToTeamForOrg("org", "team_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listLinkedExternalIdpGroupsToTeamForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubTeamsExternalGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listLinkedExternalIdpGroupsToTeamForOrg(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void linkExternalIdpGroupToTeamForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubTeamsExternalGroupsApi otherFlavor =
                new GitHubTeamsExternalGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.linkExternalIdpGroupToTeamForOrg(
                "org", "team_slug", TeamsCatalogFixtures.linkExternalIdpGroupToTeamForOrgPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void linkExternalIdpGroupToTeamForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubTeamsExternalGroupsApi otherFlavor =
                new GitHubTeamsExternalGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.linkExternalIdpGroupToTeamForOrg(
                "org", "team_slug", TeamsCatalogFixtures.linkExternalIdpGroupToTeamForOrgPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void linkExternalIdpGroupToTeamForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubExternalGroup.class, "external-group.json")));

        final GitHubExternalGroup result = api().linkExternalIdpGroupToTeamForOrg(
                        "org", "team_slug", TeamsCatalogFixtures.linkExternalIdpGroupToTeamForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(TeamsCatalogFixtures.externalGroup());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/teams/team_slug/external-groups");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"group_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void linkExternalIdpGroupToTeamForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().linkExternalIdpGroupToTeamForOrg(
                        "org", "team_slug", TeamsCatalogFixtures.linkExternalIdpGroupToTeamForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void linkExternalIdpGroupToTeamForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubTeamsExternalGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.linkExternalIdpGroupToTeamForOrg("org", "team_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void linkExternalIdpGroupToTeamForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsExternalGroupsApi api = api();
        final GitHubLinkExternalIdpGroupToTeamForOrgPayload payload =
                TeamsCatalogFixtures.linkExternalIdpGroupToTeamForOrgPayload();

        final Throwable thrown =
                catchThrowable(() -> api.linkExternalIdpGroupToTeamForOrg(value, "team_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void unlinkExternalIdpGroupFromTeamForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubTeamsExternalGroupsApi otherFlavor =
                new GitHubTeamsExternalGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.unlinkExternalIdpGroupFromTeamForOrg("org", "team_slug"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void unlinkExternalIdpGroupFromTeamForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubTeamsExternalGroupsApi otherFlavor =
                new GitHubTeamsExternalGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.unlinkExternalIdpGroupFromTeamForOrg("org", "team_slug"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void unlinkExternalIdpGroupFromTeamForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().unlinkExternalIdpGroupFromTeamForOrg("org", "team_slug");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/teams/team_slug/external-groups");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void unlinkExternalIdpGroupFromTeamForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().unlinkExternalIdpGroupFromTeamForOrg("org", "team_slug"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void unlinkExternalIdpGroupFromTeamForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubTeamsExternalGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.unlinkExternalIdpGroupFromTeamForOrg(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
