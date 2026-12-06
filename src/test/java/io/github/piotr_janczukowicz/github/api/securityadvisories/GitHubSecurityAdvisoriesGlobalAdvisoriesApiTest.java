package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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
class GitHubSecurityAdvisoriesGlobalAdvisoriesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubSecurityAdvisoriesGlobalAdvisoriesApi api() {
        return new GitHubSecurityAdvisoriesGlobalAdvisoriesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubSecurityAdvisoriesGlobalAdvisoriesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listGlobalAdvisories_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubGlobalAdvisory.class, "global-advisory.json") + "]"));

        final GitHubPage<GitHubGlobalAdvisory> page = api().listGlobalAdvisories();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecurityAdvisoriesCatalogFixtures.globalAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /advisories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listGlobalAdvisories_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubGlobalAdvisory.class, "global-advisory.json") + "]"));

        final GitHubPage<GitHubGlobalAdvisory> page =
                api().listGlobalAdvisories(SecurityAdvisoriesCatalogFixtures.listGlobalAdvisoriesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecurityAdvisoriesCatalogFixtures.globalAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /advisories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("ghsa_id", "ghsa_id");
        });
    }

    @Test
    void listGlobalAdvisories_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubGlobalAdvisory.class, "global-advisory.json") + "]"));

        final GitHubPage<GitHubGlobalAdvisory> page = api().listGlobalAdvisories(GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecurityAdvisoriesCatalogFixtures.globalAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /advisories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listGlobalAdvisories_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubGlobalAdvisory.class, "global-advisory.json") + "]"));

        final GitHubPage<GitHubGlobalAdvisory> page = api().listGlobalAdvisories(
                        SecurityAdvisoriesCatalogFixtures.listGlobalAdvisoriesFilter(), GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecurityAdvisoriesCatalogFixtures.globalAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /advisories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("ghsa_id", "ghsa_id");
        });
    }

    @Test
    void listGlobalAdvisories_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecurityAdvisoriesGlobalAdvisoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listGlobalAdvisories((GitHubListGlobalAdvisoriesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listGlobalAdvisories_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecurityAdvisoriesGlobalAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listGlobalAdvisories((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listGlobalAdvisories_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecurityAdvisoriesGlobalAdvisoriesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listGlobalAdvisories(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGlobalAdvisory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGlobalAdvisory.class, "global-advisory.json")));

        final Optional<GitHubGlobalAdvisory> result = api().getGlobalAdvisory("ghsa_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(SecurityAdvisoriesCatalogFixtures.globalAdvisory());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /advisories/ghsa_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGlobalAdvisory_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGlobalAdvisory> result = api().getGlobalAdvisory("ghsa_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGlobalAdvisory_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecurityAdvisoriesGlobalAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGlobalAdvisory(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("ghsaId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
