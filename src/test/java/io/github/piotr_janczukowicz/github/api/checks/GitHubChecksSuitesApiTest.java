package io.github.piotr_janczukowicz.github.api.checks;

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
class GitHubChecksSuitesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubChecksSuitesApi api() {
        return new GitHubChecksSuitesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubChecksSuitesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createSuite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCheckSuite.class, "check-suite.json")));

        final GitHubCheckSuite result = api().createSuite("owner", "repo", ChecksCatalogFixtures.createSuitePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ChecksCatalogFixtures.checkSuite());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/check-suites");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"head_sha\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSuite_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createSuite("owner", "repo", ChecksCatalogFixtures.createSuitePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createSuite_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubChecksSuitesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createSuite("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSuite_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubChecksSuitesApi api = api();
        final GitHubCreateSuitePayload payload = ChecksCatalogFixtures.createSuitePayload();

        final Throwable thrown = catchThrowable(() -> api.createSuite(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setSuitesPreferences_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCheckSuitePreference.class, "check-suite-preference.json")));

        final GitHubCheckSuitePreference result =
                api().setSuitesPreferences("owner", "repo", ChecksCatalogFixtures.setCheckSuitePreferencesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ChecksCatalogFixtures.checkSuitePreference());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/check-suites/preferences");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"auto_trigger_checks\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setSuitesPreferences_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().setSuitesPreferences("owner", "repo", ChecksCatalogFixtures.setCheckSuitePreferencesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setSuitesPreferences_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubChecksSuitesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setSuitesPreferences("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setSuitesPreferences_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubChecksSuitesApi api = api();
        final GitHubSetCheckSuitePreferencesPayload payload = ChecksCatalogFixtures.setCheckSuitePreferencesPayload();

        final Throwable thrown = catchThrowable(() -> api.setSuitesPreferences(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSuite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCheckSuite.class, "check-suite.json")));

        final Optional<GitHubCheckSuite> result = api().getSuite("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ChecksCatalogFixtures.checkSuite());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/check-suites/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSuite_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCheckSuite> result = api().getSuite("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSuite_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubChecksSuitesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSuite(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void rerequestSuite_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().rerequestSuite("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/check-suites/3000000000/rerequest");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void rerequestSuite_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().rerequestSuite("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void rerequestSuite_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubChecksSuitesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.rerequestSuite(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSuitesForRef_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCheckSuitesPage.class, "check-suites-page.json")));

        final GitHubPage<GitHubCheckSuite> page = api().listSuitesForRef("owner", "repo", "ref");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ChecksCatalogFixtures.checkSuitesPage().checkSuites());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/commits/ref/check-suites");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSuitesForRef_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCheckSuitesPage.class, "check-suites-page.json")));

        final GitHubPage<GitHubCheckSuite> page =
                api().listSuitesForRef("owner", "repo", "ref", ChecksCatalogFixtures.listSuitesForRefFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ChecksCatalogFixtures.checkSuitesPage().checkSuites());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/commits/ref/check-suites");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("app_id", "3000000000");
        });
    }

    @Test
    void listSuitesForRef_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCheckSuitesPage.class, "check-suites-page.json")));

        final GitHubPage<GitHubCheckSuite> page =
                api().listSuitesForRef("owner", "repo", "ref", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ChecksCatalogFixtures.checkSuitesPage().checkSuites());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/commits/ref/check-suites");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSuitesForRef_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCheckSuitesPage.class, "check-suites-page.json")));

        final GitHubPage<GitHubCheckSuite> page = api().listSuitesForRef(
                        "owner",
                        "repo",
                        "ref",
                        ChecksCatalogFixtures.listSuitesForRefFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ChecksCatalogFixtures.checkSuitesPage().checkSuites());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/commits/ref/check-suites");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("app_id", "3000000000");
        });
    }

    @Test
    void listSuitesForRef_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubChecksSuitesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSuitesForRef("owner", "repo", "ref", (GitHubListSuitesForRefFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSuitesForRef_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubChecksSuitesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSuitesForRef("owner", "repo", "ref", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSuitesForRef_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubChecksSuitesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listSuitesForRef("owner", "repo", "ref", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSuitesForRef_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubChecksSuitesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSuitesForRef(value, "repo", "ref"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
