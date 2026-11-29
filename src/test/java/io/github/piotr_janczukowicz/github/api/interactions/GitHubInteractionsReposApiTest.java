package io.github.piotr_janczukowicz.github.api.interactions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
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
class GitHubInteractionsReposApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubInteractionsReposApi api() {
        return new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubInteractionsReposApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getRestrictionsForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRestrictionsForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRestrictionsForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRestrictionsForRepo("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRestrictionsForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubInteractionLimitResponse.class, "interaction-limit-response.json")));

        final Optional<GitHubInteractionLimitResponse> result = api().getRestrictionsForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(InteractionsCatalogFixtures.interactionLimitResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/interaction-limits");
        });
    }

    @Test
    void getRestrictionsForRepo_shouldReturnEmpty_whenResponseIsTheEmptyObject() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "{}"));

        final Optional<GitHubInteractionLimitResponse> result = api().getRestrictionsForRepo("owner", "repo");

        assertThat(result).isEmpty();
    }

    @Test
    void getRestrictionsForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getRestrictionsForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRestrictionsForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubInteractionsReposApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRestrictionsForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setRestrictionsForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.setRestrictionsForRepo("owner", "repo", InteractionsCatalogFixtures.interactionLimit()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setRestrictionsForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.setRestrictionsForRepo("owner", "repo", InteractionsCatalogFixtures.interactionLimit()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setRestrictionsForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubInteractionLimitResponse.class, "interaction-limit-response.json")));

        final GitHubInteractionLimitResponse result =
                api().setRestrictionsForRepo("owner", "repo", InteractionsCatalogFixtures.interactionLimit());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(InteractionsCatalogFixtures.interactionLimitResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /repos/owner/repo/interaction-limits");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"limit\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setRestrictionsForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().setRestrictionsForRepo("owner", "repo", InteractionsCatalogFixtures.interactionLimit()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setRestrictionsForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubInteractionsReposApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setRestrictionsForRepo("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setRestrictionsForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubInteractionsReposApi api = api();
        final GitHubInteractionLimit payload = InteractionsCatalogFixtures.interactionLimit();

        final Throwable thrown = catchThrowable(() -> api.setRestrictionsForRepo(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeRestrictionsForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeRestrictionsForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeRestrictionsForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeRestrictionsForRepo("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeRestrictionsForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeRestrictionsForRepo("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/interaction-limits");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeRestrictionsForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeRestrictionsForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeRestrictionsForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubInteractionsReposApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeRestrictionsForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPullRequestBypassListForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPullRequestBypassListForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPullRequestBypassListForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPullRequestBypassListForRepo("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPullRequestBypassListForRepo_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = api().getPullRequestBypassListForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/interaction-limits/pulls/bypass-list");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPullRequestBypassListForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubInteractionsReposApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPullRequestBypassListForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setPullRequestBypassListForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setPullRequestBypassListForRepo(
                "owner", "repo", InteractionsCatalogFixtures.interactionLimitPullRequestBypassList()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setPullRequestBypassListForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setPullRequestBypassListForRepo(
                "owner", "repo", InteractionsCatalogFixtures.interactionLimitPullRequestBypassList()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setPullRequestBypassListForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setPullRequestBypassListForRepo(
                        "owner", "repo", InteractionsCatalogFixtures.interactionLimitPullRequestBypassList());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/interaction-limits/pulls/bypass-list");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"users\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setPullRequestBypassListForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setPullRequestBypassListForRepo(
                        "owner", "repo", InteractionsCatalogFixtures.interactionLimitPullRequestBypassList()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setPullRequestBypassListForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubInteractionsReposApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setPullRequestBypassListForRepo("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setPullRequestBypassListForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubInteractionsReposApi api = api();
        final GitHubInteractionLimitPullRequestBypassList payload =
                InteractionsCatalogFixtures.interactionLimitPullRequestBypassList();

        final Throwable thrown = catchThrowable(() -> api.setPullRequestBypassListForRepo(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removePullRequestBypassListForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removePullRequestBypassListForRepo(
                "owner", "repo", InteractionsCatalogFixtures.interactionLimitPullRequestBypassList()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removePullRequestBypassListForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removePullRequestBypassListForRepo(
                "owner", "repo", InteractionsCatalogFixtures.interactionLimitPullRequestBypassList()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removePullRequestBypassListForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removePullRequestBypassListForRepo(
                        "owner", "repo", InteractionsCatalogFixtures.interactionLimitPullRequestBypassList());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/interaction-limits/pulls/bypass-list");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"users\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void removePullRequestBypassListForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removePullRequestBypassListForRepo(
                        "owner", "repo", InteractionsCatalogFixtures.interactionLimitPullRequestBypassList()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void removePullRequestBypassListForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubInteractionsReposApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removePullRequestBypassListForRepo("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removePullRequestBypassListForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubInteractionsReposApi api = api();
        final GitHubInteractionLimitPullRequestBypassList payload =
                InteractionsCatalogFixtures.interactionLimitPullRequestBypassList();

        final Throwable thrown = catchThrowable(() -> api.removePullRequestBypassListForRepo(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPullRequestCreationCapForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPullRequestCreationCapForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPullRequestCreationCapForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPullRequestCreationCapForRepo("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPullRequestCreationCapForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubPullRequestCreationCap.class, "pull-request-creation-cap.json")));

        final GitHubPullRequestCreationCap result = api().getPullRequestCreationCapForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(InteractionsCatalogFixtures.pullRequestCreationCap());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/interaction-limits/pulls/creation-cap");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPullRequestCreationCapForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getPullRequestCreationCapForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPullRequestCreationCapForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubInteractionsReposApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPullRequestCreationCapForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePullRequestCreationCapForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePullRequestCreationCapForRepo(
                "owner", "repo", InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updatePullRequestCreationCapForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsReposApi otherFlavor =
                new GitHubInteractionsReposApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePullRequestCreationCapForRepo(
                "owner", "repo", InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updatePullRequestCreationCapForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubPullRequestCreationCap.class, "pull-request-creation-cap.json")));

        final GitHubPullRequestCreationCap result = api().updatePullRequestCreationCapForRepo(
                        "owner", "repo", InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(InteractionsCatalogFixtures.pullRequestCreationCap());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/interaction-limits/pulls/creation-cap");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enabled\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePullRequestCreationCapForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePullRequestCreationCapForRepo(
                        "owner", "repo", InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updatePullRequestCreationCapForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubInteractionsReposApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updatePullRequestCreationCapForRepo("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePullRequestCreationCapForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubInteractionsReposApi api = api();
        final GitHubUpdatePullRequestCreationCapForOrgPayload payload =
                InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.updatePullRequestCreationCapForRepo(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
