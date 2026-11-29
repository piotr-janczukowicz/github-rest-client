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

@UnitTest
class GitHubInteractionsUserApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubInteractionsUserApi api() {
        return new GitHubInteractionsUserApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubInteractionsUserApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getRestrictionsForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsUserApi otherFlavor =
                new GitHubInteractionsUserApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::getRestrictionsForAuthenticatedUser);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRestrictionsForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsUserApi otherFlavor =
                new GitHubInteractionsUserApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::getRestrictionsForAuthenticatedUser);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRestrictionsForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubInteractionLimitResponse.class, "interaction-limit-response.json")));

        final Optional<GitHubInteractionLimitResponse> result = api().getRestrictionsForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(InteractionsCatalogFixtures.interactionLimitResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/interaction-limits");
        });
    }

    @Test
    void getRestrictionsForAuthenticatedUser_shouldReturnEmpty_whenResponseIsTheEmptyObject() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "{}"));

        final Optional<GitHubInteractionLimitResponse> result = api().getRestrictionsForAuthenticatedUser();

        assertThat(result).isEmpty();
    }

    @Test
    void getRestrictionsForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getRestrictionsForAuthenticatedUser());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setRestrictionsForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsUserApi otherFlavor =
                new GitHubInteractionsUserApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.setRestrictionsForAuthenticatedUser(InteractionsCatalogFixtures.interactionLimit()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setRestrictionsForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsUserApi otherFlavor =
                new GitHubInteractionsUserApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.setRestrictionsForAuthenticatedUser(InteractionsCatalogFixtures.interactionLimit()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setRestrictionsForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubInteractionLimitResponse.class, "interaction-limit-response.json")));

        final GitHubInteractionLimitResponse result =
                api().setRestrictionsForAuthenticatedUser(InteractionsCatalogFixtures.interactionLimit());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(InteractionsCatalogFixtures.interactionLimitResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /user/interaction-limits");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"limit\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setRestrictionsForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().setRestrictionsForAuthenticatedUser(InteractionsCatalogFixtures.interactionLimit()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setRestrictionsForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubInteractionsUserApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setRestrictionsForAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeRestrictionsForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubInteractionsUserApi otherFlavor =
                new GitHubInteractionsUserApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::removeRestrictionsForAuthenticatedUser);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeRestrictionsForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubInteractionsUserApi otherFlavor =
                new GitHubInteractionsUserApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::removeRestrictionsForAuthenticatedUser);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeRestrictionsForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeRestrictionsForAuthenticatedUser();

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /user/interaction-limits");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeRestrictionsForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeRestrictionsForAuthenticatedUser());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }
}
