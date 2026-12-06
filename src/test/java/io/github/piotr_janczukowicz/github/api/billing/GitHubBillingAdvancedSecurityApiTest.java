package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAdvancedSecurityActiveCommitters;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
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
class GitHubBillingAdvancedSecurityApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubBillingAdvancedSecurityApi api() {
        return new GitHubBillingAdvancedSecurityApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubBillingAdvancedSecurityApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getGithubAdvancedSecurityBillingOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingAdvancedSecurityApi otherFlavor =
                new GitHubBillingAdvancedSecurityApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubAdvancedSecurityBillingOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubAdvancedSecurityBillingOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingAdvancedSecurityApi otherFlavor =
                new GitHubBillingAdvancedSecurityApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubAdvancedSecurityBillingOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubAdvancedSecurityBillingOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubAdvancedSecurityActiveCommitters.class,
                                "advanced-security-active-committers.json")));

        final GitHubAdvancedSecurityActiveCommitters result = api().getGithubAdvancedSecurityBillingOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.advancedSecurityActiveCommitters());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/settings/billing/advanced-security");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubAdvancedSecurityBillingOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubAdvancedSecurityBillingOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGithubAdvancedSecurityBillingOrg_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubAdvancedSecurityActiveCommitters.class,
                                "advanced-security-active-committers.json")));

        api().getGithubAdvancedSecurityBillingOrg(
                        "org", BillingCatalogFixtures.getGithubAdvancedSecurityBillingOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("advanced_security_product", "code_security");
    }

    @Test
    void getGithubAdvancedSecurityBillingOrg_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubAdvancedSecurityActiveCommitters.class,
                                "advanced-security-active-committers.json")));

        api().getGithubAdvancedSecurityBillingOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getGithubAdvancedSecurityBillingOrg_shouldSendThePageRequest_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubAdvancedSecurityActiveCommitters.class,
                                "advanced-security-active-committers.json")));

        api().getGithubAdvancedSecurityBillingOrg(
                        "org",
                        BillingCatalogFixtures.getGithubAdvancedSecurityBillingOrgFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getGithubAdvancedSecurityBillingOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingAdvancedSecurityApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.getGithubAdvancedSecurityBillingOrg("org", (GitHubGetGithubAdvancedSecurityBillingOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubAdvancedSecurityBillingOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubBillingAdvancedSecurityApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getGithubAdvancedSecurityBillingOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubAdvancedSecurityBillingOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubBillingAdvancedSecurityApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getGithubAdvancedSecurityBillingOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubAdvancedSecurityBillingOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBillingAdvancedSecurityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubAdvancedSecurityBillingOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
