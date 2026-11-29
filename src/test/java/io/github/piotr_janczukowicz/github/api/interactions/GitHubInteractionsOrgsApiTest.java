package io.github.piotr_janczukowicz.github.api.interactions;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubInteractionsOrgsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubInteractionsOrgsApi api() {
        return new GitHubInteractionsOrgsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubInteractionsOrgsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getRestrictionsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsOrgsApi otherFlavor =
                new GitHubInteractionsOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRestrictionsForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRestrictionsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsOrgsApi otherFlavor =
                new GitHubInteractionsOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRestrictionsForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRestrictionsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubInteractionLimitResponse.class, "interaction-limit-response.json")));

        final Optional<GitHubInteractionLimitResponse> result = api().getRestrictionsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(InteractionsCatalogFixtures.interactionLimitResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/interaction-limits");
        });
    }

    @Test
    void getRestrictionsForOrg_shouldReturnEmpty_whenResponseIsTheEmptyObject() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "{}"));

        final Optional<GitHubInteractionLimitResponse> result = api().getRestrictionsForOrg("org");

        assertThat(result).isEmpty();
    }

    @Test
    void getRestrictionsForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getRestrictionsForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRestrictionsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubInteractionsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRestrictionsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setRestrictionsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsOrgsApi otherFlavor =
                new GitHubInteractionsOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.setRestrictionsForOrg("org", InteractionsCatalogFixtures.interactionLimit()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setRestrictionsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsOrgsApi otherFlavor =
                new GitHubInteractionsOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.setRestrictionsForOrg("org", InteractionsCatalogFixtures.interactionLimit()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setRestrictionsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubInteractionLimitResponse.class, "interaction-limit-response.json")));

        final GitHubInteractionLimitResponse result =
                api().setRestrictionsForOrg("org", InteractionsCatalogFixtures.interactionLimit());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(InteractionsCatalogFixtures.interactionLimitResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /orgs/org/interaction-limits");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"limit\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setRestrictionsForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().setRestrictionsForOrg("org", InteractionsCatalogFixtures.interactionLimit()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setRestrictionsForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubInteractionsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setRestrictionsForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setRestrictionsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubInteractionsOrgsApi api = api();
        final GitHubInteractionLimit payload = InteractionsCatalogFixtures.interactionLimit();

        final Throwable thrown = catchThrowable(() -> api.setRestrictionsForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeRestrictionsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsOrgsApi otherFlavor =
                new GitHubInteractionsOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeRestrictionsForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeRestrictionsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsOrgsApi otherFlavor =
                new GitHubInteractionsOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeRestrictionsForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeRestrictionsForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeRestrictionsForOrg("org");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /orgs/org/interaction-limits");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeRestrictionsForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeRestrictionsForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeRestrictionsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubInteractionsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeRestrictionsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPullRequestCreationCapForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsOrgsApi otherFlavor =
                new GitHubInteractionsOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPullRequestCreationCapForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPullRequestCreationCapForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsOrgsApi otherFlavor =
                new GitHubInteractionsOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPullRequestCreationCapForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPullRequestCreationCapForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubPullRequestCreationCap.class, "pull-request-creation-cap.json")));

        final GitHubPullRequestCreationCap result = api().getPullRequestCreationCapForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(InteractionsCatalogFixtures.pullRequestCreationCap());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/interaction-limits/pulls/creation-cap");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPullRequestCreationCapForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getPullRequestCreationCapForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPullRequestCreationCapForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubInteractionsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPullRequestCreationCapForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePullRequestCreationCapForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsOrgsApi otherFlavor =
                new GitHubInteractionsOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePullRequestCreationCapForOrg(
                "org", InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updatePullRequestCreationCapForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsOrgsApi otherFlavor =
                new GitHubInteractionsOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePullRequestCreationCapForOrg(
                "org", InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updatePullRequestCreationCapForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubPullRequestCreationCap.class, "pull-request-creation-cap.json")));

        final GitHubPullRequestCreationCap result = api().updatePullRequestCreationCapForOrg(
                        "org", InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(InteractionsCatalogFixtures.pullRequestCreationCap());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/interaction-limits/pulls/creation-cap");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enabled\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePullRequestCreationCapForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePullRequestCreationCapForOrg(
                        "org", InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updatePullRequestCreationCapForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubInteractionsOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updatePullRequestCreationCapForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePullRequestCreationCapForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubInteractionsOrgsApi api = api();
        final GitHubUpdatePullRequestCreationCapForOrgPayload payload =
                InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.updatePullRequestCreationCapForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
