package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubActionsOidcApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActionsOidcApi api() {
        return new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsOidcApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listOidcCustomPropertyInclusionsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listOidcCustomPropertyInclusionsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listOidcCustomPropertyInclusionsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listOidcCustomPropertyInclusionsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listOidcCustomPropertyInclusionsForEnterprise_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOidcCustomPropertyInclusion.class, "oidc-custom-property-inclusion.json")
                                + "]"));

        final List<GitHubOidcCustomPropertyInclusion> result =
                api().listOidcCustomPropertyInclusionsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ActionsCatalogFixtures.oidcCustomPropertyInclusion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/oidc/customization/properties/repo");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOidcCustomPropertyInclusionsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsOidcApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOidcCustomPropertyInclusionsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOidcCustomPropertyInclusionForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOidcCustomPropertyInclusionForEnterprise(
                "enterprise", ActionsCatalogFixtures.oidcCustomPropertyInclusionInput()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOidcCustomPropertyInclusionForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOidcCustomPropertyInclusionForEnterprise(
                "enterprise", ActionsCatalogFixtures.oidcCustomPropertyInclusionInput()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOidcCustomPropertyInclusionForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOidcCustomPropertyInclusion.class, "oidc-custom-property-inclusion.json")));

        final GitHubOidcCustomPropertyInclusion result = api().createOidcCustomPropertyInclusionForEnterprise(
                        "enterprise", ActionsCatalogFixtures.oidcCustomPropertyInclusionInput());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.oidcCustomPropertyInclusion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/actions/oidc/customization/properties/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"custom_property_name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOidcCustomPropertyInclusionForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOidcCustomPropertyInclusionForEnterprise(
                        "enterprise", ActionsCatalogFixtures.oidcCustomPropertyInclusionInput()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOidcCustomPropertyInclusionForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsOidcApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createOidcCustomPropertyInclusionForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOidcCustomPropertyInclusionForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsOidcApi api = api();
        final GitHubOidcCustomPropertyInclusionInput payload =
                ActionsCatalogFixtures.oidcCustomPropertyInclusionInput();

        final Throwable thrown =
                catchThrowable(() -> api.createOidcCustomPropertyInclusionForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteOidcCustomPropertyInclusionForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deleteOidcCustomPropertyInclusionForEnterprise("enterprise", "custom_property_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteOidcCustomPropertyInclusionForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deleteOidcCustomPropertyInclusionForEnterprise("enterprise", "custom_property_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteOidcCustomPropertyInclusionForEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteOidcCustomPropertyInclusionForEnterprise("enterprise", "custom_property_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /enterprises/enterprise/actions/oidc/customization/properties/repo/custom_property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteOidcCustomPropertyInclusionForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteOidcCustomPropertyInclusionForEnterprise("enterprise", "custom_property_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteOidcCustomPropertyInclusionForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsOidcApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteOidcCustomPropertyInclusionForEnterprise(value, "custom_property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOidcCustomPropertyInclusionsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOidcCustomPropertyInclusionsForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listOidcCustomPropertyInclusionsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOidcCustomPropertyInclusionsForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listOidcCustomPropertyInclusionsForOrg_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOidcCustomPropertyInclusion.class, "oidc-custom-property-inclusion.json")
                                + "]"));

        final List<GitHubOidcCustomPropertyInclusion> result = api().listOidcCustomPropertyInclusionsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ActionsCatalogFixtures.oidcCustomPropertyInclusion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/oidc/customization/properties/repo");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOidcCustomPropertyInclusionsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsOidcApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOidcCustomPropertyInclusionsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOidcCustomPropertyInclusionForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOidcCustomPropertyInclusionForOrg(
                "org", ActionsCatalogFixtures.oidcCustomPropertyInclusionInput()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOidcCustomPropertyInclusionForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOidcCustomPropertyInclusionForOrg(
                "org", ActionsCatalogFixtures.oidcCustomPropertyInclusionInput()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOidcCustomPropertyInclusionForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOidcCustomPropertyInclusion.class, "oidc-custom-property-inclusion.json")));

        final GitHubOidcCustomPropertyInclusion result = api().createOidcCustomPropertyInclusionForOrg(
                        "org", ActionsCatalogFixtures.oidcCustomPropertyInclusionInput());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.oidcCustomPropertyInclusion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/actions/oidc/customization/properties/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"custom_property_name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOidcCustomPropertyInclusionForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOidcCustomPropertyInclusionForOrg(
                        "org", ActionsCatalogFixtures.oidcCustomPropertyInclusionInput()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOidcCustomPropertyInclusionForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsOidcApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createOidcCustomPropertyInclusionForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOidcCustomPropertyInclusionForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsOidcApi api = api();
        final GitHubOidcCustomPropertyInclusionInput payload =
                ActionsCatalogFixtures.oidcCustomPropertyInclusionInput();

        final Throwable thrown = catchThrowable(() -> api.createOidcCustomPropertyInclusionForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteOidcCustomPropertyInclusionForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deleteOidcCustomPropertyInclusionForOrg("org", "custom_property_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteOidcCustomPropertyInclusionForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deleteOidcCustomPropertyInclusionForOrg("org", "custom_property_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteOidcCustomPropertyInclusionForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteOidcCustomPropertyInclusionForOrg("org", "custom_property_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/oidc/customization/properties/repo/custom_property_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteOidcCustomPropertyInclusionForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteOidcCustomPropertyInclusionForOrg("org", "custom_property_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteOidcCustomPropertyInclusionForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsOidcApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteOidcCustomPropertyInclusionForOrg(value, "custom_property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOidcCustomSubTemplateForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubOidcCustomSub.class, "oidc-custom-sub.json")));

        final GitHubOidcCustomSub result = api().getOidcCustomSubTemplateForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.oidcCustomSub());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/oidc/customization/sub");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOidcCustomSubTemplateForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getOidcCustomSubTemplateForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOidcCustomSubTemplateForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsOidcApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOidcCustomSubTemplateForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateOidcCustomSubTemplateForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateOidcCustomSubTemplateForOrg(
                        "org", ActionsCatalogFixtures.updateOidcCustomSubTemplateForOrgPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/oidc/customization/sub");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"include_claim_keys\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateOidcCustomSubTemplateForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateOidcCustomSubTemplateForOrg(
                        "org", ActionsCatalogFixtures.updateOidcCustomSubTemplateForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateOidcCustomSubTemplateForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsOidcApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateOidcCustomSubTemplateForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateOidcCustomSubTemplateForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsOidcApi api = api();
        final GitHubUpdateOidcCustomSubTemplateForOrgPayload payload =
                ActionsCatalogFixtures.updateOidcCustomSubTemplateForOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.updateOidcCustomSubTemplateForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCustomOidcSubClaimForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubOidcCustomSubRepo.class, "oidc-custom-sub-repo.json")));

        final GitHubOidcCustomSubRepo result = api().getCustomOidcSubClaimForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.oidcCustomSubRepo());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/oidc/customization/sub");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCustomOidcSubClaimForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getCustomOidcSubClaimForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCustomOidcSubClaimForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsOidcApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCustomOidcSubClaimForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setCustomOidcSubClaimForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setCustomOidcSubClaimForRepo(
                        "owner", "repo", ActionsCatalogFixtures.setCustomOidcSubClaimForRepoPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/oidc/customization/sub");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"use_default\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setCustomOidcSubClaimForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setCustomOidcSubClaimForRepo(
                        "owner", "repo", ActionsCatalogFixtures.setCustomOidcSubClaimForRepoPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setCustomOidcSubClaimForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsOidcApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setCustomOidcSubClaimForRepo("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setCustomOidcSubClaimForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsOidcApi api = api();
        final GitHubSetCustomOidcSubClaimForRepoPayload payload =
                ActionsCatalogFixtures.setCustomOidcSubClaimForRepoPayload();

        final Throwable thrown = catchThrowable(() -> api.setCustomOidcSubClaimForRepo(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setActionsOidcCustomIssuerPolicyForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsOidcCustomIssuerPolicyForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsOidcCustomIssuerPolicyForEnterprise()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setActionsOidcCustomIssuerPolicyForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsOidcApi otherFlavor =
                new GitHubActionsOidcApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsOidcCustomIssuerPolicyForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsOidcCustomIssuerPolicyForEnterprise()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setActionsOidcCustomIssuerPolicyForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setActionsOidcCustomIssuerPolicyForEnterprise(
                        "enterprise", ActionsCatalogFixtures.actionsOidcCustomIssuerPolicyForEnterprise());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/oidc/customization/issuer");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"include_enterprise_slug\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setActionsOidcCustomIssuerPolicyForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setActionsOidcCustomIssuerPolicyForEnterprise(
                        "enterprise", ActionsCatalogFixtures.actionsOidcCustomIssuerPolicyForEnterprise()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setActionsOidcCustomIssuerPolicyForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsOidcApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setActionsOidcCustomIssuerPolicyForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setActionsOidcCustomIssuerPolicyForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsOidcApi api = api();
        final GitHubActionsOidcCustomIssuerPolicyForEnterprise payload =
                ActionsCatalogFixtures.actionsOidcCustomIssuerPolicyForEnterprise();

        final Throwable thrown =
                catchThrowable(() -> api.setActionsOidcCustomIssuerPolicyForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
