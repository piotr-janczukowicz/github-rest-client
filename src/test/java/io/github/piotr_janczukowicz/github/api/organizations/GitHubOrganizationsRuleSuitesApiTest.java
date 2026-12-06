package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuite;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteListItem;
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
class GitHubOrganizationsRuleSuitesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOrganizationsRuleSuitesApi api() {
        return new GitHubOrganizationsRuleSuitesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationsRuleSuitesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getOrgRuleSuites_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRuleSuiteListItem.class, "rule-suite-list-item.json") + "]"));

        final GitHubPage<GitHubRuleSuiteListItem> page = api().getOrgRuleSuites("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.ruleSuiteListItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/rulesets/rule-suites");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getOrgRuleSuites_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRuleSuiteListItem.class, "rule-suite-list-item.json") + "]"));

        final GitHubPage<GitHubRuleSuiteListItem> page =
                api().getOrgRuleSuites("org", OrganizationsCatalogFixtures.listOrgRuleSuitesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.ruleSuiteListItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/rulesets/rule-suites");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void getOrgRuleSuites_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRuleSuiteListItem.class, "rule-suite-list-item.json") + "]"));

        final GitHubPage<GitHubRuleSuiteListItem> page = api().getOrgRuleSuites("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.ruleSuiteListItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/rulesets/rule-suites");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getOrgRuleSuites_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRuleSuiteListItem.class, "rule-suite-list-item.json") + "]"));

        final GitHubPage<GitHubRuleSuiteListItem> page = api().getOrgRuleSuites(
                        "org", OrganizationsCatalogFixtures.listOrgRuleSuitesFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.ruleSuiteListItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/rulesets/rule-suites");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void getOrgRuleSuites_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsRuleSuitesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getOrgRuleSuites("org", (GitHubListOrgRuleSuitesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgRuleSuites_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsRuleSuitesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgRuleSuites("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgRuleSuites_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationsRuleSuitesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getOrgRuleSuites("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrgRuleSuites_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsRuleSuitesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgRuleSuites(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgRuleSuite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRuleSuite.class, "rule-suite.json")));

        final Optional<GitHubRuleSuite> result = api().getOrgRuleSuite("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.ruleSuite());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/rulesets/rule-suites/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrgRuleSuite_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRuleSuite> result = api().getOrgRuleSuite("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getOrgRuleSuite_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRuleSuite.class, "rule-suite.json")));

        api().getOrgRuleSuite("org", 3_000_000_000L, OrganizationsCatalogFixtures.getOrgRuleSuiteFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("include_metadata", "true");
    }

    @Test
    void getOrgRuleSuite_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsRuleSuitesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgRuleSuite("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrgRuleSuite_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsRuleSuitesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgRuleSuite(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
