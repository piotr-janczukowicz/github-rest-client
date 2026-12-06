package io.github.piotr_janczukowicz.github.api.scim;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubStartIndexRequest;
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
class GitHubScimApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubScimApi api() {
        return new GitHubScimApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubScimApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listProvisionedIdentities_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubScimApi otherFlavor = new GitHubScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listProvisionedIdentities("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listProvisionedIdentities_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubScimApi otherFlavor = new GitHubScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listProvisionedIdentities("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listProvisionedIdentities_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubScimUserList.class, "scim-user-list.json")));

        final GitHubPage<GitHubScimUser> page = api().listProvisionedIdentities("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ScimCatalogFixtures.scimUserList().resources());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /scim/v2/organizations/org/Users");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
            softly.assertThat(request.uri()).hasParameter("startIndex", "1");
        });
    }

    @Test
    void listProvisionedIdentities_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubScimUserList.class, "scim-user-list.json")));

        final GitHubPage<GitHubScimUser> page =
                api().listProvisionedIdentities("org", ScimCatalogFixtures.listProvisionedIdentitiesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ScimCatalogFixtures.scimUserList().resources());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /scim/v2/organizations/org/Users");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
            softly.assertThat(request.uri()).hasParameter("startIndex", "1");
            softly.assertThat(request.uri()).hasParameter("filter", "filter");
        });
    }

    @Test
    void listProvisionedIdentities_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubScimUserList.class, "scim-user-list.json")));

        final GitHubPage<GitHubScimUser> page = api().listProvisionedIdentities("org", GitHubStartIndexRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ScimCatalogFixtures.scimUserList().resources());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /scim/v2/organizations/org/Users");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
            softly.assertThat(request.uri()).hasParameter("startIndex", "2");
        });
    }

    @Test
    void listProvisionedIdentities_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubScimUserList.class, "scim-user-list.json")));

        final GitHubPage<GitHubScimUser> page = api().listProvisionedIdentities(
                        "org", ScimCatalogFixtures.listProvisionedIdentitiesFilter(), GitHubStartIndexRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ScimCatalogFixtures.scimUserList().resources());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /scim/v2/organizations/org/Users");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
            softly.assertThat(request.uri()).hasParameter("startIndex", "2");
            softly.assertThat(request.uri()).hasParameter("filter", "filter");
        });
    }

    @Test
    void listProvisionedIdentities_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubScimApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listProvisionedIdentities("org", (GitHubListProvisionedIdentitiesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listProvisionedIdentities_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listProvisionedIdentities("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listProvisionedIdentities_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubScimApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listProvisionedIdentities("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listProvisionedIdentities_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listProvisionedIdentities(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void provisionAndInviteUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubScimApi otherFlavor = new GitHubScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.provisionAndInviteUser("org", ScimCatalogFixtures.provisionAndInviteUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void provisionAndInviteUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubScimApi otherFlavor = new GitHubScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.provisionAndInviteUser("org", ScimCatalogFixtures.provisionAndInviteUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void provisionAndInviteUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubScimUser.class, "scim-user.json")));

        final GitHubScimUser result =
                api().provisionAndInviteUser("org", ScimCatalogFixtures.provisionAndInviteUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ScimCatalogFixtures.scimUser());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /scim/v2/organizations/org/Users");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"userName\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
        });
    }

    @Test
    void provisionAndInviteUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().provisionAndInviteUser("org", ScimCatalogFixtures.provisionAndInviteUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void provisionAndInviteUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.provisionAndInviteUser("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void provisionAndInviteUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubScimApi api = api();
        final GitHubProvisionAndInviteUserPayload payload = ScimCatalogFixtures.provisionAndInviteUserPayload();

        final Throwable thrown = catchThrowable(() -> api.provisionAndInviteUser(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getProvisioningInformationForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubScimApi otherFlavor = new GitHubScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getProvisioningInformationForUser("org", "scim_user_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getProvisioningInformationForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubScimApi otherFlavor = new GitHubScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getProvisioningInformationForUser("org", "scim_user_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getProvisioningInformationForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubScimUser.class, "scim-user.json")));

        final Optional<GitHubScimUser> result = api().getProvisioningInformationForUser("org", "scim_user_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ScimCatalogFixtures.scimUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /scim/v2/organizations/org/Users/scim_user_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
        });
    }

    @Test
    void getProvisioningInformationForUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubScimUser> result = api().getProvisioningInformationForUser("org", "scim_user_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getProvisioningInformationForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getProvisioningInformationForUser(value, "scim_user_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setInformationForProvisionedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubScimApi otherFlavor = new GitHubScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setInformationForProvisionedUser(
                "org", "scim_user_id", ScimCatalogFixtures.setInformationForProvisionedUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setInformationForProvisionedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubScimApi otherFlavor = new GitHubScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setInformationForProvisionedUser(
                "org", "scim_user_id", ScimCatalogFixtures.setInformationForProvisionedUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setInformationForProvisionedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubScimUser.class, "scim-user.json")));

        final GitHubScimUser result = api().setInformationForProvisionedUser(
                        "org", "scim_user_id", ScimCatalogFixtures.setInformationForProvisionedUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ScimCatalogFixtures.scimUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /scim/v2/organizations/org/Users/scim_user_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"schemas\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
        });
    }

    @Test
    void setInformationForProvisionedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setInformationForProvisionedUser(
                        "org", "scim_user_id", ScimCatalogFixtures.setInformationForProvisionedUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setInformationForProvisionedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubScimApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setInformationForProvisionedUser("org", "scim_user_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setInformationForProvisionedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubScimApi api = api();
        final GitHubSetInformationForProvisionedUserPayload payload =
                ScimCatalogFixtures.setInformationForProvisionedUserPayload();

        final Throwable thrown =
                catchThrowable(() -> api.setInformationForProvisionedUser(value, "scim_user_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateAttributeForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubScimApi otherFlavor = new GitHubScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAttributeForUser(
                "org", "scim_user_id", ScimCatalogFixtures.updateAttributeForUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateAttributeForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubScimApi otherFlavor = new GitHubScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAttributeForUser(
                "org", "scim_user_id", ScimCatalogFixtures.updateAttributeForUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateAttributeForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubScimUser.class, "scim-user.json")));

        final GitHubScimUser result = api().updateAttributeForUser(
                        "org", "scim_user_id", ScimCatalogFixtures.updateAttributeForUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ScimCatalogFixtures.scimUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /scim/v2/organizations/org/Users/scim_user_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"schemas\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
        });
    }

    @Test
    void updateAttributeForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateAttributeForUser(
                        "org", "scim_user_id", ScimCatalogFixtures.updateAttributeForUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateAttributeForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateAttributeForUser("org", "scim_user_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateAttributeForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubScimApi api = api();
        final GitHubUpdateAttributeForUserPayload payload = ScimCatalogFixtures.updateAttributeForUserPayload();

        final Throwable thrown = catchThrowable(() -> api.updateAttributeForUser(value, "scim_user_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteUserFromOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubScimApi otherFlavor = new GitHubScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteUserFromOrg("org", "scim_user_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteUserFromOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubScimApi otherFlavor = new GitHubScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteUserFromOrg("org", "scim_user_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteUserFromOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteUserFromOrg("org", "scim_user_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /scim/v2/organizations/org/Users/scim_user_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteUserFromOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteUserFromOrg("org", "scim_user_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteUserFromOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteUserFromOrg(value, "scim_user_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
