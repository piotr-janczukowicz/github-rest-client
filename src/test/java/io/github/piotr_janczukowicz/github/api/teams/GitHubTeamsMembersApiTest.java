package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationInvitation;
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
class GitHubTeamsMembersApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubTeamsMembersApi api() {
        return new GitHubTeamsMembersApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubTeamsMembersApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listPendingInvitationsInOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubTeamsMembersApi otherFlavor =
                new GitHubTeamsMembersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listPendingInvitationsInOrg("org", "team_slug"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listPendingInvitationsInOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubTeamsMembersApi otherFlavor =
                new GitHubTeamsMembersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listPendingInvitationsInOrg("org", "team_slug"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listPendingInvitationsInOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationInvitation.class, "organization-invitation.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationInvitation> page = api().listPendingInvitationsInOrg("org", "team_slug");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.organizationInvitation());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/teams/team_slug/invitations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPendingInvitationsInOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationInvitation.class, "organization-invitation.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationInvitation> page =
                api().listPendingInvitationsInOrg("org", "team_slug", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.organizationInvitation());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/teams/team_slug/invitations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPendingInvitationsInOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPendingInvitationsInOrg("org", "team_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPendingInvitationsInOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamsMembersApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPendingInvitationsInOrg("org", "team_slug", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPendingInvitationsInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPendingInvitationsInOrg(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMembersInOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubTeamMember.class, "team-member.json") + "]"));

        final GitHubPage<GitHubTeamMember> page = api().listMembersInOrg("org", "team_slug");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(TeamsCatalogFixtures.teamMember());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams/team_slug/members");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listMembersInOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubTeamMember.class, "team-member.json") + "]"));

        final GitHubPage<GitHubTeamMember> page =
                api().listMembersInOrg("org", "team_slug", TeamsCatalogFixtures.listTeamMembersFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(TeamsCatalogFixtures.teamMember());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams/team_slug/members");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("role", "member");
        });
    }

    @Test
    void listMembersInOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubTeamMember.class, "team-member.json") + "]"));

        final GitHubPage<GitHubTeamMember> page =
                api().listMembersInOrg("org", "team_slug", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(TeamsCatalogFixtures.teamMember());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams/team_slug/members");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listMembersInOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubTeamMember.class, "team-member.json") + "]"));

        final GitHubPage<GitHubTeamMember> page = api().listMembersInOrg(
                        "org",
                        "team_slug",
                        TeamsCatalogFixtures.listTeamMembersFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(TeamsCatalogFixtures.teamMember());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/teams/team_slug/members");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("role", "member");
        });
    }

    @Test
    void listMembersInOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listMembersInOrg("org", "team_slug", (GitHubListTeamMembersFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMembersInOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listMembersInOrg("org", "team_slug", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMembersInOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamsMembersApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listMembersInOrg("org", "team_slug", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listMembersInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listMembersInOrg(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMembershipForUserInOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamMembership.class, "team-membership.json")));

        final Optional<GitHubTeamMembership> result = api().getMembershipForUserInOrg("org", "team_slug", "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TeamsCatalogFixtures.teamMembership());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/teams/team_slug/memberships/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMembershipForUserInOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubTeamMembership> result = api().getMembershipForUserInOrg("org", "team_slug", "username");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMembershipForUserInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMembershipForUserInOrg(value, "team_slug", "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addOrUpdateMembershipForUserInOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamMembership.class, "team-membership.json")));

        final GitHubTeamMembership result = api().addOrUpdateMembershipForUserInOrg(
                        "org", "team_slug", "username", TeamsCatalogFixtures.upsertTeamMembershipPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(TeamsCatalogFixtures.teamMembership());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/teams/team_slug/memberships/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"role\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addOrUpdateMembershipForUserInOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addOrUpdateMembershipForUserInOrg(
                        "org", "team_slug", "username", TeamsCatalogFixtures.upsertTeamMembershipPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addOrUpdateMembershipForUserInOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addOrUpdateMembershipForUserInOrg("org", "team_slug", "username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addOrUpdateMembershipForUserInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsMembersApi api = api();
        final GitHubUpsertTeamMembershipPayload payload = TeamsCatalogFixtures.upsertTeamMembershipPayload();

        final Throwable thrown =
                catchThrowable(() -> api.addOrUpdateMembershipForUserInOrg(value, "team_slug", "username", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addOrUpdateMembershipForUserInOrgWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamMembership.class, "team-membership.json")));

        final GitHubTeamMembership result = api().addOrUpdateMembershipForUserInOrg("org", "team_slug", "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(TeamsCatalogFixtures.teamMembership());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/teams/team_slug/memberships/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addOrUpdateMembershipForUserInOrgWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().addOrUpdateMembershipForUserInOrg("org", "team_slug", "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addOrUpdateMembershipForUserInOrgWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addOrUpdateMembershipForUserInOrg(value, "team_slug", "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeMembershipForUserInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeMembershipForUserInOrg("org", "team_slug", "username");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/teams/team_slug/memberships/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeMembershipForUserInOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().removeMembershipForUserInOrg("org", "team_slug", "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeMembershipForUserInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeMembershipForUserInOrg(value, "team_slug", "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPendingInvitationsLegacy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubTeamsMembersApi otherFlavor =
                new GitHubTeamsMembersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listPendingInvitationsLegacy(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listPendingInvitationsLegacy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubTeamsMembersApi otherFlavor =
                new GitHubTeamsMembersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listPendingInvitationsLegacy(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listPendingInvitationsLegacy_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationInvitation.class, "organization-invitation.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationInvitation> page = api().listPendingInvitationsLegacy(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.organizationInvitation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /teams/3000000000/invitations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPendingInvitationsLegacy_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationInvitation.class, "organization-invitation.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationInvitation> page =
                api().listPendingInvitationsLegacy(3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.organizationInvitation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /teams/3000000000/invitations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPendingInvitationsLegacy_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPendingInvitationsLegacy(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPendingInvitationsLegacy_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamsMembersApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPendingInvitationsLegacy(3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMembersLegacy_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubTeamMember.class, "team-member.json") + "]"));

        final GitHubPage<GitHubTeamMember> page = api().listMembersLegacy(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(TeamsCatalogFixtures.teamMember());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /teams/3000000000/members");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listMembersLegacy_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubTeamMember.class, "team-member.json") + "]"));

        final GitHubPage<GitHubTeamMember> page =
                api().listMembersLegacy(3_000_000_000L, TeamsCatalogFixtures.listTeamMembersFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(TeamsCatalogFixtures.teamMember());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /teams/3000000000/members");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("role", "member");
        });
    }

    @Test
    void listMembersLegacy_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubTeamMember.class, "team-member.json") + "]"));

        final GitHubPage<GitHubTeamMember> page =
                api().listMembersLegacy(3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(TeamsCatalogFixtures.teamMember());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /teams/3000000000/members");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listMembersLegacy_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubTeamMember.class, "team-member.json") + "]"));

        final GitHubPage<GitHubTeamMember> page = api().listMembersLegacy(
                        3_000_000_000L, TeamsCatalogFixtures.listTeamMembersFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(TeamsCatalogFixtures.teamMember());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /teams/3000000000/members");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("role", "member");
        });
    }

    @Test
    void listMembersLegacy_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listMembersLegacy(3_000_000_000L, (GitHubListTeamMembersFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMembersLegacy_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listMembersLegacy(3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMembersLegacy_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamsMembersApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listMembersLegacy(3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMemberLegacy_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists = api().getMemberLegacy(3_000_000_000L, "username");

        assertThat(exists).isTrue();
    }

    @Test
    void getMemberLegacy_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists = api().getMemberLegacy(3_000_000_000L, "username");

        assertThat(exists).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMemberLegacy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMemberLegacy(3_000_000_000L, value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addMemberLegacy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addMemberLegacy(3_000_000_000L, "username");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /teams/3000000000/members/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addMemberLegacy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addMemberLegacy(3_000_000_000L, "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addMemberLegacy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addMemberLegacy(3_000_000_000L, value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeMemberLegacy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeMemberLegacy(3_000_000_000L, "username");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /teams/3000000000/members/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeMemberLegacy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeMemberLegacy(3_000_000_000L, "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeMemberLegacy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeMemberLegacy(3_000_000_000L, value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMembershipForUserLegacy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamMembership.class, "team-membership.json")));

        final Optional<GitHubTeamMembership> result = api().getMembershipForUserLegacy(3_000_000_000L, "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TeamsCatalogFixtures.teamMembership());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /teams/3000000000/memberships/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMembershipForUserLegacy_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubTeamMembership> result = api().getMembershipForUserLegacy(3_000_000_000L, "username");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMembershipForUserLegacy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMembershipForUserLegacy(3_000_000_000L, value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addOrUpdateMembershipForUserLegacy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamMembership.class, "team-membership.json")));

        final GitHubTeamMembership result = api().addOrUpdateMembershipForUserLegacy(
                        3_000_000_000L, "username", TeamsCatalogFixtures.upsertTeamMembershipPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(TeamsCatalogFixtures.teamMembership());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /teams/3000000000/memberships/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"role\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addOrUpdateMembershipForUserLegacy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addOrUpdateMembershipForUserLegacy(
                        3_000_000_000L, "username", TeamsCatalogFixtures.upsertTeamMembershipPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addOrUpdateMembershipForUserLegacy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addOrUpdateMembershipForUserLegacy(3_000_000_000L, "username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addOrUpdateMembershipForUserLegacy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsMembersApi api = api();
        final GitHubUpsertTeamMembershipPayload payload = TeamsCatalogFixtures.upsertTeamMembershipPayload();

        final Throwable thrown =
                catchThrowable(() -> api.addOrUpdateMembershipForUserLegacy(3_000_000_000L, value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addOrUpdateMembershipForUserLegacyWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubTeamMembership.class, "team-membership.json")));

        final GitHubTeamMembership result = api().addOrUpdateMembershipForUserLegacy(3_000_000_000L, "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(TeamsCatalogFixtures.teamMembership());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /teams/3000000000/memberships/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addOrUpdateMembershipForUserLegacyWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().addOrUpdateMembershipForUserLegacy(3_000_000_000L, "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addOrUpdateMembershipForUserLegacyWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addOrUpdateMembershipForUserLegacy(3_000_000_000L, value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeMembershipForUserLegacy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeMembershipForUserLegacy(3_000_000_000L, "username");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /teams/3000000000/memberships/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeMembershipForUserLegacy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeMembershipForUserLegacy(3_000_000_000L, "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeMembershipForUserLegacy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeMembershipForUserLegacy(3_000_000_000L, value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
