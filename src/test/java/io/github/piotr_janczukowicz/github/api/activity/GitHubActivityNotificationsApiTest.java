package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubActivityNotificationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActivityNotificationsApi api() {
        return new GitHubActivityNotificationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActivityNotificationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listNotificationsForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubThread.class, "thread.json") + "]"));

        final GitHubPage<GitHubThread> page = api().listNotificationsForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.thread());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /notifications");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNotificationsForAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubThread.class, "thread.json") + "]"));

        final GitHubPage<GitHubThread> page = api().listNotificationsForAuthenticatedUser(
                        ActivityCatalogFixtures.listNotificationsForAuthenticatedUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.thread());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /notifications");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("all", "true");
        });
    }

    @Test
    void listNotificationsForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubThread.class, "thread.json") + "]"));

        final GitHubPage<GitHubThread> page =
                api().listNotificationsForAuthenticatedUser(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.thread());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /notifications");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNotificationsForAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubThread.class, "thread.json") + "]"));

        final GitHubPage<GitHubThread> page = api().listNotificationsForAuthenticatedUser(
                        ActivityCatalogFixtures.listNotificationsForAuthenticatedUserFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.thread());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /notifications");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("all", "true");
        });
    }

    @Test
    void listNotificationsForAuthenticatedUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActivityNotificationsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listNotificationsForAuthenticatedUser((GitHubListNotificationsForAuthenticatedUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNotificationsForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityNotificationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listNotificationsForAuthenticatedUser((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNotificationsForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityNotificationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listNotificationsForAuthenticatedUser(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void markNotificationsAsRead_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubMarkNotificationsAsReadResponse.class,
                                "mark-notifications-as-read-response.json")));

        final Optional<GitHubMarkNotificationsAsReadResponse> result =
                api().markNotificationsAsRead(ActivityCatalogFixtures.markNotificationsAsReadPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActivityCatalogFixtures.markNotificationsAsReadResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /notifications");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"last_read_at\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void markNotificationsAsRead_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().markNotificationsAsRead(ActivityCatalogFixtures.markNotificationsAsReadPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void markNotificationsAsRead_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubMarkNotificationsAsReadResponse> result =
                api().markNotificationsAsRead(ActivityCatalogFixtures.markNotificationsAsReadPayload());

        assertThat(result).isEmpty();
    }

    @Test
    void markNotificationsAsRead_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActivityNotificationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.markNotificationsAsRead(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void markNotificationsAsReadWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubMarkNotificationsAsReadResponse.class,
                                "mark-notifications-as-read-response.json")));

        final Optional<GitHubMarkNotificationsAsReadResponse> result = api().markNotificationsAsRead();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActivityCatalogFixtures.markNotificationsAsReadResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /notifications");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void markNotificationsAsReadWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().markNotificationsAsRead());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void markNotificationsAsReadWithoutBody_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubMarkNotificationsAsReadResponse> result = api().markNotificationsAsRead();

        assertThat(result).isEmpty();
    }

    @Test
    void getThread_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubThread.class, "thread.json")));

        final Optional<GitHubThread> result = api().getThread(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActivityCatalogFixtures.thread());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /notifications/threads/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getThread_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubThread> result = api().getThread(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void markThreadAsRead_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().markThreadAsRead(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /notifications/threads/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void markThreadAsRead_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().markThreadAsRead(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void markThreadAsDone_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().markThreadAsDone(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /notifications/threads/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void markThreadAsDone_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().markThreadAsDone(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getThreadSubscriptionForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubThreadSubscription.class, "thread-subscription.json")));

        final Optional<GitHubThreadSubscription> result =
                api().getThreadSubscriptionForAuthenticatedUser(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActivityCatalogFixtures.threadSubscription());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /notifications/threads/3000000000/subscription");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getThreadSubscriptionForAuthenticatedUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubThreadSubscription> result =
                api().getThreadSubscriptionForAuthenticatedUser(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void setThreadSubscription_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubThreadSubscription.class, "thread-subscription.json")));

        final GitHubThreadSubscription result =
                api().setThreadSubscription(3_000_000_000L, ActivityCatalogFixtures.setThreadSubscriptionPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActivityCatalogFixtures.threadSubscription());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /notifications/threads/3000000000/subscription");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"ignored\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setThreadSubscription_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().setThreadSubscription(3_000_000_000L, ActivityCatalogFixtures.setThreadSubscriptionPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setThreadSubscription_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActivityNotificationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setThreadSubscription(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setThreadSubscriptionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubThreadSubscription.class, "thread-subscription.json")));

        final GitHubThreadSubscription result = api().setThreadSubscription(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActivityCatalogFixtures.threadSubscription());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /notifications/threads/3000000000/subscription");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void setThreadSubscriptionWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setThreadSubscription(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void deleteThreadSubscription_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteThreadSubscription(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /notifications/threads/3000000000/subscription");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteThreadSubscription_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteThreadSubscription(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void listRepoNotificationsForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubThread.class, "thread.json") + "]"));

        final GitHubPage<GitHubThread> page = api().listRepoNotificationsForAuthenticatedUser("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.thread());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/notifications");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepoNotificationsForAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubThread.class, "thread.json") + "]"));

        final GitHubPage<GitHubThread> page = api().listRepoNotificationsForAuthenticatedUser(
                        "owner", "repo", ActivityCatalogFixtures.listRepoNotificationsForAuthenticatedUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.thread());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/notifications");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("all", "true");
        });
    }

    @Test
    void listRepoNotificationsForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubThread.class, "thread.json") + "]"));

        final GitHubPage<GitHubThread> page =
                api().listRepoNotificationsForAuthenticatedUser("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.thread());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/notifications");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoNotificationsForAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubThread.class, "thread.json") + "]"));

        final GitHubPage<GitHubThread> page = api().listRepoNotificationsForAuthenticatedUser(
                        "owner",
                        "repo",
                        ActivityCatalogFixtures.listRepoNotificationsForAuthenticatedUserFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.thread());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/notifications");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("all", "true");
        });
    }

    @Test
    void listRepoNotificationsForAuthenticatedUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActivityNotificationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoNotificationsForAuthenticatedUser(
                "owner", "repo", (GitHubListRepoNotificationsForAuthenticatedUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoNotificationsForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityNotificationsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepoNotificationsForAuthenticatedUser("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoNotificationsForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityNotificationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listRepoNotificationsForAuthenticatedUser("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoNotificationsForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActivityNotificationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoNotificationsForAuthenticatedUser(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void markRepoNotificationsAsRead_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubMarkRepoNotificationsAsReadResponse.class,
                                "mark-repo-notifications-as-read-response.json")));

        final Optional<GitHubMarkRepoNotificationsAsReadResponse> result = api().markRepoNotificationsAsRead(
                        "owner", "repo", ActivityCatalogFixtures.markRepoNotificationsAsReadPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActivityCatalogFixtures.markRepoNotificationsAsReadResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /repos/owner/repo/notifications");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"last_read_at\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void markRepoNotificationsAsRead_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().markRepoNotificationsAsRead(
                        "owner", "repo", ActivityCatalogFixtures.markRepoNotificationsAsReadPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void markRepoNotificationsAsRead_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubMarkRepoNotificationsAsReadResponse> result = api().markRepoNotificationsAsRead(
                        "owner", "repo", ActivityCatalogFixtures.markRepoNotificationsAsReadPayload());

        assertThat(result).isEmpty();
    }

    @Test
    void markRepoNotificationsAsRead_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActivityNotificationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.markRepoNotificationsAsRead("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void markRepoNotificationsAsRead_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityNotificationsApi api = api();
        final GitHubMarkRepoNotificationsAsReadPayload payload =
                ActivityCatalogFixtures.markRepoNotificationsAsReadPayload();

        final Throwable thrown = catchThrowable(() -> api.markRepoNotificationsAsRead(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void markRepoNotificationsAsReadWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubMarkRepoNotificationsAsReadResponse.class,
                                "mark-repo-notifications-as-read-response.json")));

        final Optional<GitHubMarkRepoNotificationsAsReadResponse> result =
                api().markRepoNotificationsAsRead("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActivityCatalogFixtures.markRepoNotificationsAsReadResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /repos/owner/repo/notifications");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void markRepoNotificationsAsReadWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().markRepoNotificationsAsRead("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void markRepoNotificationsAsReadWithoutBody_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubMarkRepoNotificationsAsReadResponse> result =
                api().markRepoNotificationsAsRead("owner", "repo");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void markRepoNotificationsAsReadWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActivityNotificationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.markRepoNotificationsAsRead(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
