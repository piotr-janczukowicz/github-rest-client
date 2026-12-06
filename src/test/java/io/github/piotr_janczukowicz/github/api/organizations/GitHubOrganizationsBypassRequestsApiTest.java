package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubPushRuleBypassRequest;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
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
class GitHubOrganizationsBypassRequestsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOrganizationsBypassRequestsApi api() {
        return new GitHubOrganizationsBypassRequestsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationsBypassRequestsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listPushBypassRequests_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsBypassRequestsApi otherFlavor =
                new GitHubOrganizationsBypassRequestsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listPushBypassRequests("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listPushBypassRequests_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsBypassRequestsApi otherFlavor =
                new GitHubOrganizationsBypassRequestsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listPushBypassRequests("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listPushBypassRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPushRuleBypassRequest.class, "push-rule-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubPushRuleBypassRequest> page = api().listPushBypassRequests("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pushRuleBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/bypass-requests/push-rules");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPushBypassRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPushRuleBypassRequest.class, "push-rule-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubPushRuleBypassRequest> page =
                api().listPushBypassRequests("org", OrganizationsCatalogFixtures.listPushBypassRequestsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pushRuleBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/bypass-requests/push-rules");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("repository_name", "repository_name");
        });
    }

    @Test
    void listPushBypassRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPushRuleBypassRequest.class, "push-rule-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubPushRuleBypassRequest> page =
                api().listPushBypassRequests("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pushRuleBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/bypass-requests/push-rules");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPushBypassRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPushRuleBypassRequest.class, "push-rule-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubPushRuleBypassRequest> page = api().listPushBypassRequests(
                        "org",
                        OrganizationsCatalogFixtures.listPushBypassRequestsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pushRuleBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/bypass-requests/push-rules");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("repository_name", "repository_name");
        });
    }

    @Test
    void listPushBypassRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsBypassRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listPushBypassRequests("org", (GitHubListPushBypassRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPushBypassRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsBypassRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPushBypassRequests("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPushBypassRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationsBypassRequestsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPushBypassRequests("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPushBypassRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsBypassRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPushBypassRequests(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
