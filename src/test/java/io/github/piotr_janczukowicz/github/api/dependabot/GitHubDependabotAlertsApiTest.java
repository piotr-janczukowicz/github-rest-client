package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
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
class GitHubDependabotAlertsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubDependabotAlertsApi api() {
        return new GitHubDependabotAlertsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDependabotAlertsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listAlertsForEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotAlertWithRepository.class,
                                        "dependabot-alert-with-repository.json")
                                + "]"));

        final GitHubPage<GitHubDependabotAlertWithRepository> page = api().listAlertsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotAlertWithRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/dependabot/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAlertsForEnterprise_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotAlertWithRepository.class,
                                        "dependabot-alert-with-repository.json")
                                + "]"));

        final GitHubPage<GitHubDependabotAlertWithRepository> page =
                api().listAlertsForEnterprise("enterprise", DependabotCatalogFixtures.listAlertsForEnterpriseFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotAlertWithRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/dependabot/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("classification", "classification");
        });
    }

    @Test
    void listAlertsForEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotAlertWithRepository.class,
                                        "dependabot-alert-with-repository.json")
                                + "]"));

        final GitHubPage<GitHubDependabotAlertWithRepository> page =
                api().listAlertsForEnterprise("enterprise", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotAlertWithRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/dependabot/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listAlertsForEnterprise_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotAlertWithRepository.class,
                                        "dependabot-alert-with-repository.json")
                                + "]"));

        final GitHubPage<GitHubDependabotAlertWithRepository> page = api().listAlertsForEnterprise(
                        "enterprise",
                        DependabotCatalogFixtures.listAlertsForEnterpriseFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotAlertWithRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/dependabot/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("classification", "classification");
        });
    }

    @Test
    void listAlertsForEnterprise_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubDependabotAlertsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAlertsForEnterprise("enterprise", (GitHubListAlertsForEnterpriseFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubDependabotAlertsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAlertsForEnterprise("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubDependabotAlertsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAlertsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotAlertWithRepository.class,
                                        "dependabot-alert-with-repository.json")
                                + "]"));

        final GitHubPage<GitHubDependabotAlertWithRepository> page = api().listAlertsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotAlertWithRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/dependabot/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAlertsForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotAlertWithRepository.class,
                                        "dependabot-alert-with-repository.json")
                                + "]"));

        final GitHubPage<GitHubDependabotAlertWithRepository> page =
                api().listAlertsForOrg("org", DependabotCatalogFixtures.listAlertsForOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotAlertWithRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/dependabot/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("classification", "classification");
        });
    }

    @Test
    void listAlertsForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotAlertWithRepository.class,
                                        "dependabot-alert-with-repository.json")
                                + "]"));

        final GitHubPage<GitHubDependabotAlertWithRepository> page =
                api().listAlertsForOrg("org", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotAlertWithRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/dependabot/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listAlertsForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotAlertWithRepository.class,
                                        "dependabot-alert-with-repository.json")
                                + "]"));

        final GitHubPage<GitHubDependabotAlertWithRepository> page = api().listAlertsForOrg(
                        "org", DependabotCatalogFixtures.listAlertsForOrgFilter(), GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotAlertWithRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/dependabot/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("classification", "classification");
        });
    }

    @Test
    void listAlertsForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubDependabotAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForOrg("org", (GitHubListAlertsForOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubDependabotAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubDependabotAlertsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAlertsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForRepo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubDependabotAlert.class, "dependabot-alert.json") + "]"));

        final GitHubPage<GitHubDependabotAlert> page = api().listAlertsForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotAlert());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/dependabot/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAlertsForRepo_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubDependabotAlert.class, "dependabot-alert.json") + "]"));

        final GitHubPage<GitHubDependabotAlert> page =
                api().listAlertsForRepo("owner", "repo", DependabotCatalogFixtures.listDependabotAlertsForRepoFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotAlert());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/dependabot/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("classification", "classification");
        });
    }

    @Test
    void listAlertsForRepo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubDependabotAlert.class, "dependabot-alert.json") + "]"));

        final GitHubPage<GitHubDependabotAlert> page =
                api().listAlertsForRepo("owner", "repo", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotAlert());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/dependabot/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listAlertsForRepo_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubDependabotAlert.class, "dependabot-alert.json") + "]"));

        final GitHubPage<GitHubDependabotAlert> page = api().listAlertsForRepo(
                        "owner",
                        "repo",
                        DependabotCatalogFixtures.listDependabotAlertsForRepoFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotAlert());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/dependabot/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("classification", "classification");
        });
    }

    @Test
    void listAlertsForRepo_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubDependabotAlertsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAlertsForRepo("owner", "repo", (GitHubListDependabotAlertsForRepoFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubDependabotAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForRepo("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubDependabotAlertsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForRepo("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAlertsForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAlert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubDependabotAlert.class, "dependabot-alert.json")));

        final Optional<GitHubDependabotAlert> result = api().getAlert("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DependabotCatalogFixtures.dependabotAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dependabot/alerts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAlert_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubDependabotAlert> result = api().getAlert("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAlert_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAlert(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateAlert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubDependabotAlert.class, "dependabot-alert.json")));

        final GitHubDependabotAlert result =
                api().updateAlert("owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.updateAlertPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/dependabot/alerts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateAlert_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateAlert("owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.updateAlertPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateAlert_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDependabotAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateAlert("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateAlert_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotAlertsApi api = api();
        final GitHubUpdateAlertPayload payload = DependabotCatalogFixtures.updateAlertPayload();

        final Throwable thrown = catchThrowable(() -> api.updateAlert(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
