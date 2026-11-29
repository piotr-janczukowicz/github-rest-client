package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseTeam;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GhesVersion;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubEnterpriseTeamsEnterpriseTeamMembersApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseTeamsEnterpriseTeamMembersApi api() {
        return new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listTeamsForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listTeamsForUser("enterprise", "username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listTeamsForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listTeamsForUser("enterprise", "username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listTeamsForUser_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi oldGhes = new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.listTeamsForUser("enterprise", "username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listTeamsForUser_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi oldGhes = new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.listTeamsForUser("enterprise", "username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listTeamsForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubEnterpriseTeam.class, "enterprise-team.json") + "]"));

        final GitHubPage<GitHubEnterpriseTeam> page = api().listTeamsForUser("enterprise", "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.enterpriseTeam());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/members/username/teams");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listTeamsForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubEnterpriseTeam.class, "enterprise-team.json") + "]"));

        final GitHubPage<GitHubEnterpriseTeam> page =
                api().listTeamsForUser("enterprise", "username", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.enterpriseTeam());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/members/username/teams");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listTeamsForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTeamsForUser("enterprise", "username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTeamsForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listTeamsForUser("enterprise", "username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listTeamsForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTeamsForUser(value, "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.list("enterprise", "enterprise-team"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void list_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.list("enterprise", "enterprise-team"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final GitHubPage<GitHubSimpleUser> page = api().list("enterprise", "enterprise-team");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/teams/enterprise-team/memberships");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final GitHubPage<GitHubSimpleUser> page =
                api().list("enterprise", "enterprise-team", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/teams/enterprise-team/memberships");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list("enterprise", "enterprise-team", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.list("enterprise", "enterprise-team", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void list_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(value, "enterprise-team"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkAdd_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkAdd(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamMembershipsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkAdd_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkAdd(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamMembershipsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkAdd_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = api().bulkAdd(
                        "enterprise",
                        "enterprise-team",
                        EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamMembershipsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/teams/enterprise-team/memberships/add");
        });
    }

    @Test
    void bulkAdd_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkAdd("enterprise", "enterprise-team", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkAdd_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();
        final GitHubBulkAddEnterpriseTeamMembershipsPayload payload =
                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamMembershipsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkAdd(value, "enterprise-team", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkRemove_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkRemove(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamMembershipsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkRemove_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkRemove(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamMembershipsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkRemove_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = api().bulkRemove(
                        "enterprise",
                        "enterprise-team",
                        EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamMembershipsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/teams/enterprise-team/memberships/remove");
        });
    }

    @Test
    void bulkRemove_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkRemove("enterprise", "enterprise-team", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkRemove_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();
        final GitHubBulkRemoveEnterpriseTeamMembershipsPayload payload =
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamMembershipsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkRemove(value, "enterprise-team", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.get("enterprise", "enterprise-team", "username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void get_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.get("enterprise", "enterprise-team", "username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubSimpleUser.class, "simple-user.json")));

        final Optional<GitHubSimpleUser> result = api().get("enterprise", "enterprise-team", "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/teams/enterprise-team/memberships/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubSimpleUser> result = api().get("enterprise", "enterprise-team", "username");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value, "enterprise-team", "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void add_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.add("enterprise", "enterprise-team", "username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void add_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.add("enterprise", "enterprise-team", "username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void add_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubSimpleUser.class, "simple-user.json")));

        final GitHubSimpleUser result = api().add("enterprise", "enterprise-team", "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/teams/enterprise-team/memberships/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void add_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().add("enterprise", "enterprise-team", "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void add_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.add(value, "enterprise-team", "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void remove_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.remove("enterprise", "enterprise-team", "username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void remove_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi otherFlavor =
                new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.remove("enterprise", "enterprise-team", "username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void remove_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().remove("enterprise", "enterprise-team", "username");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/teams/enterprise-team/memberships/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void remove_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().remove("enterprise", "enterprise-team", "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void remove_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseTeamsEnterpriseTeamMembersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.remove(value, "enterprise-team", "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
