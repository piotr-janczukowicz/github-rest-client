package io.github.piotr_janczukowicz.github.api.interactions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubInteractionsReposApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubInteractionsReposApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubInteractionsReposApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubInteractionsReposApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubInteractionsReposApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getRestrictionsForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/interaction-limits",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubInteractionLimitResponse.class, "interaction-limit-response.json")));

        final Optional<GitHubInteractionLimitResponse> result =
                call(api -> api.getRestrictionsForRepo("owner", "repo"));

        assertThat(result).contains(InteractionsCatalogFixtures.interactionLimitResponse());
        HTTP.verifyRequested(GET, "/repos/owner/repo/interaction-limits");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/interaction-limits");
    }

    @Test
    void getRestrictionsForRepo_shouldReturnEmpty_whenResponseIsTheEmptyObject() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/interaction-limits", GitHubApiStubSupport.okJson("{}"));

        final Optional<GitHubInteractionLimitResponse> result =
                call(api -> api.getRestrictionsForRepo("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/interaction-limits");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/interaction-limits");
    }

    @Test
    void getRestrictionsForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/interaction-limits", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubInteractionsReposApi, Object> request =
                api -> api.getRestrictionsForRepo("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/interaction-limits");
    }

    @Test
    void setRestrictionsForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/interaction-limits",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubInteractionLimitResponse.class, "interaction-limit-response.json")));

        final GitHubInteractionLimitResponse result = call(
                api -> api.setRestrictionsForRepo("owner", "repo", InteractionsCatalogFixtures.interactionLimit()));

        assertThat(result).isEqualTo(InteractionsCatalogFixtures.interactionLimitResponse());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/interaction-limits");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/interaction-limits",
                GitHubApiStubSupport.json(InteractionsCatalogFixtures.interactionLimit()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/interaction-limits", "Content-Type", "application/json");
    }

    @Test
    void setRestrictionsForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/interaction-limits", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubInteractionsReposApi, Object> request =
                api -> api.setRestrictionsForRepo("owner", "repo", InteractionsCatalogFixtures.interactionLimit());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/interaction-limits");
    }

    @Test
    void removeRestrictionsForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/interaction-limits", GitHubApiStubSupport.noContent());

        run(api -> api.removeRestrictionsForRepo("owner", "repo"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/interaction-limits");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/interaction-limits");
    }

    @Test
    void removeRestrictionsForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/interaction-limits", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubInteractionsReposApi> request = api -> api.removeRestrictionsForRepo("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/interaction-limits");
    }

    @Test
    void getPullRequestBypassListForRepo_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/interaction-limits/pulls/bypass-list",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = call(api -> api.getPullRequestBypassListForRepo("owner", "repo"));

        assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/repos/owner/repo/interaction-limits/pulls/bypass-list");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/interaction-limits/pulls/bypass-list");
    }

    @Test
    void setPullRequestBypassListForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/interaction-limits/pulls/bypass-list", GitHubApiStubSupport.noContent());

        run(api -> api.setPullRequestBypassListForRepo(
                "owner", "repo", InteractionsCatalogFixtures.interactionLimitPullRequestBypassList()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/interaction-limits/pulls/bypass-list");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/interaction-limits/pulls/bypass-list",
                GitHubApiStubSupport.json(InteractionsCatalogFixtures.interactionLimitPullRequestBypassList()));
        HTTP.verifyHeader(
                PUT, "/repos/owner/repo/interaction-limits/pulls/bypass-list", "Content-Type", "application/json");
    }

    @Test
    void setPullRequestBypassListForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/interaction-limits/pulls/bypass-list", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubInteractionsReposApi> request = api -> api.setPullRequestBypassListForRepo(
                "owner", "repo", InteractionsCatalogFixtures.interactionLimitPullRequestBypassList());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/interaction-limits/pulls/bypass-list");
    }

    @Test
    void removePullRequestBypassListForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/interaction-limits/pulls/bypass-list", GitHubApiStubSupport.noContent());

        run(api -> api.removePullRequestBypassListForRepo(
                "owner", "repo", InteractionsCatalogFixtures.interactionLimitPullRequestBypassList()));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/interaction-limits/pulls/bypass-list");
        HTTP.verifyBody(
                DELETE,
                "/repos/owner/repo/interaction-limits/pulls/bypass-list",
                GitHubApiStubSupport.json(InteractionsCatalogFixtures.interactionLimitPullRequestBypassList()));
        HTTP.verifyHeader(
                DELETE, "/repos/owner/repo/interaction-limits/pulls/bypass-list", "Content-Type", "application/json");
    }

    @Test
    void removePullRequestBypassListForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/interaction-limits/pulls/bypass-list", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubInteractionsReposApi> request = api -> api.removePullRequestBypassListForRepo(
                "owner", "repo", InteractionsCatalogFixtures.interactionLimitPullRequestBypassList());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/interaction-limits/pulls/bypass-list");
    }

    @Test
    void getPullRequestCreationCapForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/interaction-limits/pulls/creation-cap",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestCreationCap.class, "pull-request-creation-cap.json")));

        final GitHubPullRequestCreationCap result = call(api -> api.getPullRequestCreationCapForRepo("owner", "repo"));

        assertThat(result).isEqualTo(InteractionsCatalogFixtures.pullRequestCreationCap());
        HTTP.verifyRequested(GET, "/repos/owner/repo/interaction-limits/pulls/creation-cap");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/interaction-limits/pulls/creation-cap");
    }

    @Test
    void getPullRequestCreationCapForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/interaction-limits/pulls/creation-cap", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubInteractionsReposApi, Object> request =
                api -> api.getPullRequestCreationCapForRepo("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/interaction-limits/pulls/creation-cap");
    }

    @Test
    void updatePullRequestCreationCapForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/interaction-limits/pulls/creation-cap",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestCreationCap.class, "pull-request-creation-cap.json")));

        final GitHubPullRequestCreationCap result = call(api -> api.updatePullRequestCreationCapForRepo(
                "owner", "repo", InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload()));

        assertThat(result).isEqualTo(InteractionsCatalogFixtures.pullRequestCreationCap());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/interaction-limits/pulls/creation-cap");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/interaction-limits/pulls/creation-cap",
                GitHubApiStubSupport.json(InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload()));
        HTTP.verifyHeader(
                PATCH, "/repos/owner/repo/interaction-limits/pulls/creation-cap", "Content-Type", "application/json");
    }

    @Test
    void updatePullRequestCreationCapForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/interaction-limits/pulls/creation-cap", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubInteractionsReposApi, Object> request = api -> api.updatePullRequestCreationCapForRepo(
                "owner", "repo", InteractionsCatalogFixtures.updatePullRequestCreationCapForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/interaction-limits/pulls/creation-cap");
    }
}
