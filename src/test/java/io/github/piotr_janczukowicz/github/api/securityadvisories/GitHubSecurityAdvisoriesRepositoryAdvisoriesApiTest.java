package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubFullRepository;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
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
class GitHubSecurityAdvisoriesRepositoryAdvisoriesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api() {
        return new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listOrgRepositoryAdvisories_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgRepositoryAdvisories("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listOrgRepositoryAdvisories_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgRepositoryAdvisories("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listOrgRepositoryAdvisories_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json") + "]"));

        final GitHubPage<GitHubRepositoryAdvisory> page = api().listOrgRepositoryAdvisories("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/security-advisories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listOrgRepositoryAdvisories_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json") + "]"));

        final GitHubPage<GitHubRepositoryAdvisory> page = api().listOrgRepositoryAdvisories(
                        "org", SecurityAdvisoriesCatalogFixtures.listRepositoryAdvisoriesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/security-advisories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listOrgRepositoryAdvisories_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json") + "]"));

        final GitHubPage<GitHubRepositoryAdvisory> page =
                api().listOrgRepositoryAdvisories("org", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/security-advisories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listOrgRepositoryAdvisories_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json") + "]"));

        final GitHubPage<GitHubRepositoryAdvisory> page = api().listOrgRepositoryAdvisories(
                        "org",
                        SecurityAdvisoriesCatalogFixtures.listRepositoryAdvisoriesFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/security-advisories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listOrgRepositoryAdvisories_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listOrgRepositoryAdvisories("org", (GitHubListRepositoryAdvisoriesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgRepositoryAdvisories_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgRepositoryAdvisories("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgRepositoryAdvisories_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listOrgRepositoryAdvisories("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgRepositoryAdvisories_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgRepositoryAdvisories(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryAdvisories_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepositoryAdvisories("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRepositoryAdvisories_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepositoryAdvisories("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRepositoryAdvisories_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json") + "]"));

        final GitHubPage<GitHubRepositoryAdvisory> page = api().listRepositoryAdvisories("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/security-advisories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepositoryAdvisories_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json") + "]"));

        final GitHubPage<GitHubRepositoryAdvisory> page = api().listRepositoryAdvisories(
                        "owner", "repo", SecurityAdvisoriesCatalogFixtures.listRepositoryAdvisoriesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/security-advisories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listRepositoryAdvisories_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json") + "]"));

        final GitHubPage<GitHubRepositoryAdvisory> page =
                api().listRepositoryAdvisories("owner", "repo", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/security-advisories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listRepositoryAdvisories_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json") + "]"));

        final GitHubPage<GitHubRepositoryAdvisory> page = api().listRepositoryAdvisories(
                        "owner",
                        "repo",
                        SecurityAdvisoriesCatalogFixtures.listRepositoryAdvisoriesFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/security-advisories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listRepositoryAdvisories_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepositoryAdvisories("owner", "repo", (GitHubListRepositoryAdvisoriesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryAdvisories_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepositoryAdvisories("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryAdvisories_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryAdvisories("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryAdvisories_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryAdvisories(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryAdvisory_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createRepositoryAdvisory(
                "owner", "repo", SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createRepositoryAdvisory_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createRepositoryAdvisory(
                "owner", "repo", SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createRepositoryAdvisory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json")));

        final GitHubRepositoryAdvisory result = api().createRepositoryAdvisory(
                        "owner", "repo", SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/security-advisories");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"summary\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositoryAdvisory_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryAdvisory(
                        "owner", "repo", SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createRepositoryAdvisory_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryAdvisory("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryAdvisory_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();
        final GitHubCreateRepositoryAdvisoryPayload payload =
                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryAdvisory(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPrivateVulnerabilityReport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createPrivateVulnerabilityReport(
                "owner", "repo", SecurityAdvisoriesCatalogFixtures.createPrivateVulnerabilityReportPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createPrivateVulnerabilityReport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createPrivateVulnerabilityReport(
                "owner", "repo", SecurityAdvisoriesCatalogFixtures.createPrivateVulnerabilityReportPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createPrivateVulnerabilityReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json")));

        final GitHubRepositoryAdvisory result = api().createPrivateVulnerabilityReport(
                        "owner", "repo", SecurityAdvisoriesCatalogFixtures.createPrivateVulnerabilityReportPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/security-advisories/reports");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"summary\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPrivateVulnerabilityReport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPrivateVulnerabilityReport(
                        "owner", "repo", SecurityAdvisoriesCatalogFixtures.createPrivateVulnerabilityReportPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createPrivateVulnerabilityReport_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPrivateVulnerabilityReport("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPrivateVulnerabilityReport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();
        final GitHubCreatePrivateVulnerabilityReportPayload payload =
                SecurityAdvisoriesCatalogFixtures.createPrivateVulnerabilityReportPayload();

        final Throwable thrown = catchThrowable(() -> api.createPrivateVulnerabilityReport(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryAdvisory_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepositoryAdvisory("owner", "repo", "ghsa_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRepositoryAdvisory_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepositoryAdvisory("owner", "repo", "ghsa_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRepositoryAdvisory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json")));

        final Optional<GitHubRepositoryAdvisory> result = api().getRepositoryAdvisory("owner", "repo", "ghsa_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/security-advisories/ghsa_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryAdvisory_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRepositoryAdvisory> result = api().getRepositoryAdvisory("owner", "repo", "ghsa_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryAdvisory_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositoryAdvisory(value, "repo", "ghsa_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryAdvisory_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateRepositoryAdvisory(
                "owner", "repo", "ghsa_id", SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateRepositoryAdvisory_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateRepositoryAdvisory(
                "owner", "repo", "ghsa_id", SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateRepositoryAdvisory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json")));

        final GitHubRepositoryAdvisory result = api().updateRepositoryAdvisory(
                        "owner",
                        "repo",
                        "ghsa_id",
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/security-advisories/ghsa_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"summary\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryAdvisory_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryAdvisory(
                        "owner",
                        "repo",
                        "ghsa_id",
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateRepositoryAdvisory_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryAdvisory("owner", "repo", "ghsa_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryAdvisory_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();
        final GitHubUpdateRepositoryAdvisoryPayload payload =
                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryAdvisory(value, "repo", "ghsa_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryAdvisoryComments_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listRepositoryAdvisoryComments("owner", "repo", "ghsa_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRepositoryAdvisoryComments_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listRepositoryAdvisoryComments("owner", "repo", "ghsa_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRepositoryAdvisoryComments_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubRepositoryAdvisoryComment.class, "repository-advisory-comment.json")
                                + "]"));

        final GitHubPage<GitHubRepositoryAdvisoryComment> page =
                api().listRepositoryAdvisoryComments("owner", "repo", "ghsa_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/security-advisories/ghsa_id/comments");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepositoryAdvisoryComments_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubRepositoryAdvisoryComment.class, "repository-advisory-comment.json")
                                + "]"));

        final GitHubPage<GitHubRepositoryAdvisoryComment> page = api().listRepositoryAdvisoryComments(
                        "owner",
                        "repo",
                        "ghsa_id",
                        SecurityAdvisoriesCatalogFixtures.listRepositoryAdvisoryCommentsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/security-advisories/ghsa_id/comments");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("since", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void listRepositoryAdvisoryComments_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubRepositoryAdvisoryComment.class, "repository-advisory-comment.json")
                                + "]"));

        final GitHubPage<GitHubRepositoryAdvisoryComment> page =
                api().listRepositoryAdvisoryComments("owner", "repo", "ghsa_id", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/security-advisories/ghsa_id/comments");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepositoryAdvisoryComments_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubRepositoryAdvisoryComment.class, "repository-advisory-comment.json")
                                + "]"));

        final GitHubPage<GitHubRepositoryAdvisoryComment> page = api().listRepositoryAdvisoryComments(
                        "owner",
                        "repo",
                        "ghsa_id",
                        SecurityAdvisoriesCatalogFixtures.listRepositoryAdvisoryCommentsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/security-advisories/ghsa_id/comments");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("since", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void listRepositoryAdvisoryComments_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryAdvisoryComments(
                "owner", "repo", "ghsa_id", (GitHubListRepositoryAdvisoryCommentsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryAdvisoryComments_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepositoryAdvisoryComments("owner", "repo", "ghsa_id", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryAdvisoryComments_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listRepositoryAdvisoryComments("owner", "repo", "ghsa_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryAdvisoryComments_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryAdvisoryComments(value, "repo", "ghsa_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryAdvisoryComment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createRepositoryAdvisoryComment(
                "owner",
                "repo",
                "ghsa_id",
                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryCommentPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createRepositoryAdvisoryComment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createRepositoryAdvisoryComment(
                "owner",
                "repo",
                "ghsa_id",
                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryCommentPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createRepositoryAdvisoryComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepositoryAdvisoryComment.class, "repository-advisory-comment.json")));

        final GitHubRepositoryAdvisoryComment result = api().createRepositoryAdvisoryComment(
                        "owner",
                        "repo",
                        "ghsa_id",
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryCommentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/security-advisories/ghsa_id/comments");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositoryAdvisoryComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryAdvisoryComment(
                        "owner",
                        "repo",
                        "ghsa_id",
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryCommentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createRepositoryAdvisoryComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createRepositoryAdvisoryComment("owner", "repo", "ghsa_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryAdvisoryComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();
        final GitHubCreateRepositoryAdvisoryCommentPayload payload =
                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryCommentPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createRepositoryAdvisoryComment(value, "repo", "ghsa_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryAdvisoryComment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getRepositoryAdvisoryComment("owner", "repo", "ghsa_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRepositoryAdvisoryComment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getRepositoryAdvisoryComment("owner", "repo", "ghsa_id", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRepositoryAdvisoryComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepositoryAdvisoryComment.class, "repository-advisory-comment.json")));

        final Optional<GitHubRepositoryAdvisoryComment> result =
                api().getRepositoryAdvisoryComment("owner", "repo", "ghsa_id", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/security-advisories/ghsa_id/comments/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryAdvisoryComment_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRepositoryAdvisoryComment> result =
                api().getRepositoryAdvisoryComment("owner", "repo", "ghsa_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryAdvisoryComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getRepositoryAdvisoryComment(value, "repo", "ghsa_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryAdvisoryComment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateRepositoryAdvisoryComment(
                "owner",
                "repo",
                "ghsa_id",
                3_000_000_000L,
                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryCommentPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateRepositoryAdvisoryComment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateRepositoryAdvisoryComment(
                "owner",
                "repo",
                "ghsa_id",
                3_000_000_000L,
                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryCommentPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateRepositoryAdvisoryComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepositoryAdvisoryComment.class, "repository-advisory-comment.json")));

        final GitHubRepositoryAdvisoryComment result = api().updateRepositoryAdvisoryComment(
                        "owner",
                        "repo",
                        "ghsa_id",
                        3_000_000_000L,
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryCommentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/security-advisories/ghsa_id/comments/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryAdvisoryComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryAdvisoryComment(
                        "owner",
                        "repo",
                        "ghsa_id",
                        3_000_000_000L,
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryCommentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateRepositoryAdvisoryComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateRepositoryAdvisoryComment("owner", "repo", "ghsa_id", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryAdvisoryComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();
        final GitHubUpdateRepositoryAdvisoryCommentPayload payload =
                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryCommentPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateRepositoryAdvisoryComment(value, "repo", "ghsa_id", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryAdvisoryCveRequest_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.createRepositoryAdvisoryCveRequest("owner", "repo", "ghsa_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createRepositoryAdvisoryCveRequest_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.createRepositoryAdvisoryCveRequest("owner", "repo", "ghsa_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createRepositoryAdvisoryCveRequest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createRepositoryAdvisoryCveRequest("owner", "repo", "ghsa_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/security-advisories/ghsa_id/cve");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createRepositoryAdvisoryCveRequest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createRepositoryAdvisoryCveRequest("owner", "repo", "ghsa_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryAdvisoryCveRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryAdvisoryCveRequest(value, "repo", "ghsa_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createFork_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createFork("owner", "repo", "ghsa_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createFork_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi otherFlavor =
                new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createFork("owner", "repo", "ghsa_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createFork_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result = api().createFork("owner", "repo", "ghsa_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/security-advisories/ghsa_id/forks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createFork_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createFork("owner", "repo", "ghsa_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createFork_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesRepositoryAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createFork(value, "repo", "ghsa_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
