package io.github.piotr_janczukowicz.github.api.interactions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
class GitHubInteractionsOrgsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubInteractionsOrgsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubInteractionsOrgsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubInteractionsOrgsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubInteractionsOrgsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getRestrictionsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/interaction-limits",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubInteractionLimitResponse.class, "interaction-limit-response.json")));

        final Optional<GitHubInteractionLimitResponse> result = call(api -> api.getRestrictionsForOrg("org"));

        assertThat(result).contains(InteractionsCatalogFixtures.interactionLimitResponse());
        HTTP.verifyRequested(GET, "/orgs/org/interaction-limits");
        HTTP.verifyAbsentBody(GET, "/orgs/org/interaction-limits");
    }

    @Test
    void getRestrictionsForOrg_shouldReturnEmpty_whenResponseIsTheEmptyObject() throws Exception {
        HTTP.stub(GET, "/orgs/org/interaction-limits", GitHubApiStubSupport.okJson("{}"));

        final Optional<GitHubInteractionLimitResponse> result = call(api -> api.getRestrictionsForOrg("org"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/interaction-limits");
        HTTP.verifyAbsentBody(GET, "/orgs/org/interaction-limits");
    }

    @Test
    void getRestrictionsForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/interaction-limits", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubInteractionsOrgsApi, Object> request = api -> api.getRestrictionsForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/interaction-limits");
    }

    @Test
    void setRestrictionsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/interaction-limits",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubInteractionLimitResponse.class, "interaction-limit-response.json")));

        final GitHubInteractionLimitResponse result =
                call(api -> api.setRestrictionsForOrg("org", InteractionsCatalogFixtures.interactionLimit()));

        assertThat(result).isEqualTo(InteractionsCatalogFixtures.interactionLimitResponse());
        HTTP.verifyRequested(PUT, "/orgs/org/interaction-limits");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/interaction-limits",
                GitHubApiStubSupport.json(InteractionsCatalogFixtures.interactionLimit()));
        HTTP.verifyHeader(PUT, "/orgs/org/interaction-limits", "Content-Type", "application/json");
    }

    @Test
    void setRestrictionsForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/interaction-limits", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubInteractionsOrgsApi, Object> request =
                api -> api.setRestrictionsForOrg("org", InteractionsCatalogFixtures.interactionLimit());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/interaction-limits");
    }

    @Test
    void removeRestrictionsForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/interaction-limits", GitHubApiStubSupport.noContent());

        run(api -> api.removeRestrictionsForOrg("org"));

        HTTP.verifyRequested(DELETE, "/orgs/org/interaction-limits");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/interaction-limits");
    }

    @Test
    void removeRestrictionsForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/interaction-limits", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubInteractionsOrgsApi> request = api -> api.removeRestrictionsForOrg("org");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/interaction-limits");
    }

    @Test
    void getPullRequestCreationCapForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/interaction-limits/pulls/creation-cap",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestCreationCap.class, "pull-request-creation-cap.json")));

        final GitHubPullRequestCreationCap result = call(api -> api.getPullRequestCreationCapForOrg("org"));

        assertThat(result).isEqualTo(InteractionsCatalogFixtures.pullRequestCreationCap());
        HTTP.verifyRequested(GET, "/orgs/org/interaction-limits/pulls/creation-cap");
        HTTP.verifyAbsentBody(GET, "/orgs/org/interaction-limits/pulls/creation-cap");
    }

    @Test
    void getPullRequestCreationCapForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/interaction-limits/pulls/creation-cap", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubInteractionsOrgsApi, Object> request = api -> api.getPullRequestCreationCapForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/interaction-limits/pulls/creation-cap");
    }

    @Test
    void updatePullRequestCreationCapForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/interaction-limits/pulls/creation-cap",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestCreationCap.class, "pull-request-creation-cap.json")));

        final GitHubPullRequestCreationCap result = call(api -> api.updatePullRequestCreationCapForOrg(
                "org", InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload()));

        assertThat(result).isEqualTo(InteractionsCatalogFixtures.pullRequestCreationCap());
        HTTP.verifyRequested(PATCH, "/orgs/org/interaction-limits/pulls/creation-cap");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/interaction-limits/pulls/creation-cap",
                GitHubApiStubSupport.json(InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/interaction-limits/pulls/creation-cap", "Content-Type", "application/json");
    }

    @Test
    void updatePullRequestCreationCapForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/interaction-limits/pulls/creation-cap", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubInteractionsOrgsApi, Object> request = api -> api.updatePullRequestCreationCapForOrg(
                "org", InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/interaction-limits/pulls/creation-cap");
    }
}
