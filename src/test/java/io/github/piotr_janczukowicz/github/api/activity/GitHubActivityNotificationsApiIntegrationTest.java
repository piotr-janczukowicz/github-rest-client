package io.github.piotr_janczukowicz.github.api.activity;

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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubActivityNotificationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActivityNotificationsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActivityNotificationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActivityNotificationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActivityNotificationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listNotificationsForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/notifications",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubThread.class, "thread.json") + "]")
                        .header("Link", "<" + base + "/notifications?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubThread.class, "thread.json") + "]"));

        final List<GitHubThread> items =
                call(api -> api.listNotificationsForAuthenticatedUser().all());

        assertThat(items).containsExactly(ActivityCatalogFixtures.thread(), ActivityCatalogFixtures.thread());
        HTTP.verifyRequested(GET, "/notifications", 2);
    }

    @Test
    void markNotificationsAsRead_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/notifications",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubMarkNotificationsAsReadResponse.class, "mark-notifications-as-read-response.json")));

        final Optional<GitHubMarkNotificationsAsReadResponse> result =
                call(api -> api.markNotificationsAsRead(ActivityCatalogFixtures.markNotificationsAsReadPayload()));

        assertThat(result).contains(ActivityCatalogFixtures.markNotificationsAsReadResponse());
        HTTP.verifyRequested(PUT, "/notifications");
        HTTP.verifyBody(
                PUT,
                "/notifications",
                GitHubApiStubSupport.json(ActivityCatalogFixtures.markNotificationsAsReadPayload()));
        HTTP.verifyHeader(PUT, "/notifications", "Content-Type", "application/json");
    }

    @Test
    void markNotificationsAsRead_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/notifications", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActivityNotificationsApi, Object> request =
                api -> api.markNotificationsAsRead(ActivityCatalogFixtures.markNotificationsAsReadPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/notifications");
    }

    @Test
    void markNotificationsAsRead_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/notifications", GitHubApiStubSupport.noContent());

        final Optional<GitHubMarkNotificationsAsReadResponse> result =
                call(api -> api.markNotificationsAsRead(ActivityCatalogFixtures.markNotificationsAsReadPayload()));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(PUT, "/notifications");
        HTTP.verifyBody(
                PUT,
                "/notifications",
                GitHubApiStubSupport.json(ActivityCatalogFixtures.markNotificationsAsReadPayload()));
        HTTP.verifyHeader(PUT, "/notifications", "Content-Type", "application/json");
    }

    @Test
    void markNotificationsAsReadWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/notifications",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubMarkNotificationsAsReadResponse.class, "mark-notifications-as-read-response.json")));

        final Optional<GitHubMarkNotificationsAsReadResponse> result =
                call(GitHubActivityNotificationsApi::markNotificationsAsRead);

        assertThat(result).contains(ActivityCatalogFixtures.markNotificationsAsReadResponse());
        HTTP.verifyRequested(PUT, "/notifications");
        HTTP.verifyAbsentBody(PUT, "/notifications");
    }

    @Test
    void markNotificationsAsReadWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/notifications", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActivityNotificationsApi, Object> request =
                GitHubActivityNotificationsApi::markNotificationsAsRead;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/notifications");
    }

    @Test
    void markNotificationsAsReadWithoutBody_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/notifications", GitHubApiStubSupport.noContent());

        final Optional<GitHubMarkNotificationsAsReadResponse> result =
                call(GitHubActivityNotificationsApi::markNotificationsAsRead);

        assertThat(result).isEmpty();
        HTTP.verifyRequested(PUT, "/notifications");
        HTTP.verifyAbsentBody(PUT, "/notifications");
    }

    @Test
    void getThread_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/notifications/threads/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubThread.class, "thread.json")));

        final Optional<GitHubThread> result = call(api -> api.getThread(3_000_000_000L));

        assertThat(result).contains(ActivityCatalogFixtures.thread());
        HTTP.verifyRequested(GET, "/notifications/threads/3000000000");
        HTTP.verifyAbsentBody(GET, "/notifications/threads/3000000000");
    }

    @Test
    void getThread_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/notifications/threads/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubThread> result = call(api -> api.getThread(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/notifications/threads/3000000000");
    }

    @Test
    void markThreadAsRead_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/notifications/threads/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.markThreadAsRead(3_000_000_000L));

        HTTP.verifyRequested(PATCH, "/notifications/threads/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/notifications/threads/3000000000");
    }

    @Test
    void markThreadAsRead_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/notifications/threads/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActivityNotificationsApi> request = api -> api.markThreadAsRead(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/notifications/threads/3000000000");
    }

    @Test
    void markThreadAsDone_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/notifications/threads/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.markThreadAsDone(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/notifications/threads/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/notifications/threads/3000000000");
    }

    @Test
    void markThreadAsDone_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/notifications/threads/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActivityNotificationsApi> request = api -> api.markThreadAsDone(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/notifications/threads/3000000000");
    }

    @Test
    void getThreadSubscriptionForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/notifications/threads/3000000000/subscription",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubThreadSubscription.class, "thread-subscription.json")));

        final Optional<GitHubThreadSubscription> result =
                call(api -> api.getThreadSubscriptionForAuthenticatedUser(3_000_000_000L));

        assertThat(result).contains(ActivityCatalogFixtures.threadSubscription());
        HTTP.verifyRequested(GET, "/notifications/threads/3000000000/subscription");
        HTTP.verifyAbsentBody(GET, "/notifications/threads/3000000000/subscription");
    }

    @Test
    void getThreadSubscriptionForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/notifications/threads/3000000000/subscription", GitHubApiStubSupport.notFound());

        final Optional<GitHubThreadSubscription> result =
                call(api -> api.getThreadSubscriptionForAuthenticatedUser(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/notifications/threads/3000000000/subscription");
    }

    @Test
    void setThreadSubscription_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/notifications/threads/3000000000/subscription",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubThreadSubscription.class, "thread-subscription.json")));

        final GitHubThreadSubscription result = call(api ->
                api.setThreadSubscription(3_000_000_000L, ActivityCatalogFixtures.setThreadSubscriptionPayload()));

        assertThat(result).isEqualTo(ActivityCatalogFixtures.threadSubscription());
        HTTP.verifyRequested(PUT, "/notifications/threads/3000000000/subscription");
        HTTP.verifyBody(
                PUT,
                "/notifications/threads/3000000000/subscription",
                GitHubApiStubSupport.json(ActivityCatalogFixtures.setThreadSubscriptionPayload()));
        HTTP.verifyHeader(PUT, "/notifications/threads/3000000000/subscription", "Content-Type", "application/json");
    }

    @Test
    void setThreadSubscription_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/notifications/threads/3000000000/subscription", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActivityNotificationsApi, Object> request = api ->
                api.setThreadSubscription(3_000_000_000L, ActivityCatalogFixtures.setThreadSubscriptionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/notifications/threads/3000000000/subscription");
    }

    @Test
    void setThreadSubscriptionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/notifications/threads/3000000000/subscription",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubThreadSubscription.class, "thread-subscription.json")));

        final GitHubThreadSubscription result = call(api -> api.setThreadSubscription(3_000_000_000L));

        assertThat(result).isEqualTo(ActivityCatalogFixtures.threadSubscription());
        HTTP.verifyRequested(PUT, "/notifications/threads/3000000000/subscription");
        HTTP.verifyAbsentBody(PUT, "/notifications/threads/3000000000/subscription");
    }

    @Test
    void setThreadSubscriptionWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/notifications/threads/3000000000/subscription", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActivityNotificationsApi, Object> request =
                api -> api.setThreadSubscription(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/notifications/threads/3000000000/subscription");
    }

    @Test
    void deleteThreadSubscription_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/notifications/threads/3000000000/subscription", GitHubApiStubSupport.noContent());

        run(api -> api.deleteThreadSubscription(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/notifications/threads/3000000000/subscription");
        HTTP.verifyAbsentBody(DELETE, "/notifications/threads/3000000000/subscription");
    }

    @Test
    void deleteThreadSubscription_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/notifications/threads/3000000000/subscription", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActivityNotificationsApi> request = api -> api.deleteThreadSubscription(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/notifications/threads/3000000000/subscription");
    }

    @Test
    void listRepoNotificationsForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/notifications",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubThread.class, "thread.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/notifications?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubThread.class, "thread.json") + "]"));

        final List<GitHubThread> items = call(api ->
                api.listRepoNotificationsForAuthenticatedUser("owner", "repo").all());

        assertThat(items).containsExactly(ActivityCatalogFixtures.thread(), ActivityCatalogFixtures.thread());
        HTTP.verifyRequested(GET, "/repos/owner/repo/notifications", 2);
    }

    @Test
    void markRepoNotificationsAsRead_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/notifications",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubMarkRepoNotificationsAsReadResponse.class,
                        "mark-repo-notifications-as-read-response.json")));

        final Optional<GitHubMarkRepoNotificationsAsReadResponse> result = call(api -> api.markRepoNotificationsAsRead(
                "owner", "repo", ActivityCatalogFixtures.markRepoNotificationsAsReadPayload()));

        assertThat(result).contains(ActivityCatalogFixtures.markRepoNotificationsAsReadResponse());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/notifications");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/notifications",
                GitHubApiStubSupport.json(ActivityCatalogFixtures.markRepoNotificationsAsReadPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/notifications", "Content-Type", "application/json");
    }

    @Test
    void markRepoNotificationsAsRead_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/notifications", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActivityNotificationsApi, Object> request = api -> api.markRepoNotificationsAsRead(
                "owner", "repo", ActivityCatalogFixtures.markRepoNotificationsAsReadPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/notifications");
    }

    @Test
    void markRepoNotificationsAsRead_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/notifications", GitHubApiStubSupport.noContent());

        final Optional<GitHubMarkRepoNotificationsAsReadResponse> result = call(api -> api.markRepoNotificationsAsRead(
                "owner", "repo", ActivityCatalogFixtures.markRepoNotificationsAsReadPayload()));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(PUT, "/repos/owner/repo/notifications");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/notifications",
                GitHubApiStubSupport.json(ActivityCatalogFixtures.markRepoNotificationsAsReadPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/notifications", "Content-Type", "application/json");
    }

    @Test
    void markRepoNotificationsAsReadWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/notifications",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubMarkRepoNotificationsAsReadResponse.class,
                        "mark-repo-notifications-as-read-response.json")));

        final Optional<GitHubMarkRepoNotificationsAsReadResponse> result =
                call(api -> api.markRepoNotificationsAsRead("owner", "repo"));

        assertThat(result).contains(ActivityCatalogFixtures.markRepoNotificationsAsReadResponse());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/notifications");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/notifications");
    }

    @Test
    void markRepoNotificationsAsReadWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/notifications", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActivityNotificationsApi, Object> request =
                api -> api.markRepoNotificationsAsRead("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/notifications");
    }

    @Test
    void markRepoNotificationsAsReadWithoutBody_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/notifications", GitHubApiStubSupport.noContent());

        final Optional<GitHubMarkRepoNotificationsAsReadResponse> result =
                call(api -> api.markRepoNotificationsAsRead("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(PUT, "/repos/owner/repo/notifications");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/notifications");
    }
}
