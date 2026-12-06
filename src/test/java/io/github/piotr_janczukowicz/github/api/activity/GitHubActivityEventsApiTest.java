package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubActivityEventsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActivityEventsApi api() {
        return new GitHubActivityEventsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActivityEventsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listPublicEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listPublicEvents();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPublicEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listPublicEvents(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPublicEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublicEvents(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublicEvents_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityEventsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPublicEvents(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublicEventsForRepoNetwork_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listPublicEventsForRepoNetwork("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /networks/owner/repo/events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPublicEventsForRepoNetwork_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page =
                api().listPublicEventsForRepoNetwork("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /networks/owner/repo/events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPublicEventsForRepoNetwork_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublicEventsForRepoNetwork("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublicEventsForRepoNetwork_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityEventsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPublicEventsForRepoNetwork("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPublicEventsForRepoNetwork_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublicEventsForRepoNetwork(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublicOrgEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listPublicOrgEvents("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPublicOrgEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listPublicOrgEvents("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPublicOrgEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublicOrgEvents("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublicOrgEvents_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityEventsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPublicOrgEvents("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPublicOrgEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublicOrgEvents(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listRepoEvents("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepoEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listRepoEvents("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoEvents("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoEvents_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityEventsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listRepoEvents("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoEvents(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEventsForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listEventsForAuthenticatedUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listEventsForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page =
                api().listEventsForAuthenticatedUser("username", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listEventsForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEventsForAuthenticatedUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEventsForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityEventsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listEventsForAuthenticatedUser("username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listEventsForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEventsForAuthenticatedUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgEventsForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listOrgEventsForAuthenticatedUser("username", "org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/events/orgs/org");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listOrgEventsForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page =
                api().listOrgEventsForAuthenticatedUser("username", "org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/events/orgs/org");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listOrgEventsForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgEventsForAuthenticatedUser("username", "org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgEventsForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityEventsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listOrgEventsForAuthenticatedUser("username", "org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgEventsForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgEventsForAuthenticatedUser(value, "org"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublicEventsForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listPublicEventsForUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/events/public");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPublicEventsForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listPublicEventsForUser("username", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/events/public");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPublicEventsForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublicEventsForUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublicEventsForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityEventsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPublicEventsForUser("username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPublicEventsForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublicEventsForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReceivedEventsForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listReceivedEventsForUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/received_events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReceivedEventsForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listReceivedEventsForUser("username", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/received_events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReceivedEventsForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReceivedEventsForUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReceivedEventsForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityEventsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReceivedEventsForUser("username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listReceivedEventsForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReceivedEventsForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReceivedPublicEventsForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page = api().listReceivedPublicEventsForUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/received_events/public");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReceivedPublicEventsForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubEvent.class, "event.json") + "]"));

        final GitHubPage<GitHubEvent> page =
                api().listReceivedPublicEventsForUser("username", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ActivityCatalogFixtures.event());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/received_events/public");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReceivedPublicEventsForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReceivedPublicEventsForUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReceivedPublicEventsForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActivityEventsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReceivedPublicEventsForUser("username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listReceivedPublicEventsForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActivityEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReceivedPublicEventsForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
