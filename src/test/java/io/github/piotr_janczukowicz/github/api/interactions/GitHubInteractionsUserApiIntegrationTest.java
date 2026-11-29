package io.github.piotr_janczukowicz.github.api.interactions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubInteractionsUserApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubInteractionsUserApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubInteractionsUserApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubInteractionsUserApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubInteractionsUserApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getRestrictionsForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/interaction-limits",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubInteractionLimitResponse.class, "interaction-limit-response.json")));

        final Optional<GitHubInteractionLimitResponse> result =
                call(GitHubInteractionsUserApi::getRestrictionsForAuthenticatedUser);

        assertThat(result).contains(InteractionsCatalogFixtures.interactionLimitResponse());
        HTTP.verifyRequested(GET, "/user/interaction-limits");
        HTTP.verifyAbsentBody(GET, "/user/interaction-limits");
    }

    @Test
    void getRestrictionsForAuthenticatedUser_shouldReturnEmpty_whenResponseIsTheEmptyObject() throws Exception {
        HTTP.stub(GET, "/user/interaction-limits", GitHubApiStubSupport.okJson("{}"));

        final Optional<GitHubInteractionLimitResponse> result =
                call(GitHubInteractionsUserApi::getRestrictionsForAuthenticatedUser);

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/user/interaction-limits");
        HTTP.verifyAbsentBody(GET, "/user/interaction-limits");
    }

    @Test
    void getRestrictionsForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/user/interaction-limits", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubInteractionsUserApi, Object> request =
                GitHubInteractionsUserApi::getRestrictionsForAuthenticatedUser;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/user/interaction-limits");
    }

    @Test
    void setRestrictionsForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/user/interaction-limits",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubInteractionLimitResponse.class, "interaction-limit-response.json")));

        final GitHubInteractionLimitResponse result =
                call(api -> api.setRestrictionsForAuthenticatedUser(InteractionsCatalogFixtures.interactionLimit()));

        assertThat(result).isEqualTo(InteractionsCatalogFixtures.interactionLimitResponse());
        HTTP.verifyRequested(PUT, "/user/interaction-limits");
        HTTP.verifyBody(
                PUT,
                "/user/interaction-limits",
                GitHubApiStubSupport.json(InteractionsCatalogFixtures.interactionLimit()));
        HTTP.verifyHeader(PUT, "/user/interaction-limits", "Content-Type", "application/json");
    }

    @Test
    void setRestrictionsForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/user/interaction-limits", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubInteractionsUserApi, Object> request =
                api -> api.setRestrictionsForAuthenticatedUser(InteractionsCatalogFixtures.interactionLimit());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/user/interaction-limits");
    }

    @Test
    void removeRestrictionsForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/interaction-limits", GitHubApiStubSupport.noContent());

        run(GitHubInteractionsUserApi::removeRestrictionsForAuthenticatedUser);

        HTTP.verifyRequested(DELETE, "/user/interaction-limits");
        HTTP.verifyAbsentBody(DELETE, "/user/interaction-limits");
    }

    @Test
    void removeRestrictionsForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/interaction-limits", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubInteractionsUserApi> request =
                GitHubInteractionsUserApi::removeRestrictionsForAuthenticatedUser;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/interaction-limits");
    }
}
