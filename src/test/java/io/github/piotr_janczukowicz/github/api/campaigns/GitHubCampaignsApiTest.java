package io.github.piotr_janczukowicz.github.api.campaigns;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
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
class GitHubCampaignsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCampaignsApi api() {
        return new GitHubCampaignsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCampaignsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listOrgCampaigns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCampaignsApi otherFlavor =
                new GitHubCampaignsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgCampaigns("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listOrgCampaigns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCampaignsApi otherFlavor =
                new GitHubCampaignsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgCampaigns("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listOrgCampaigns_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCampaignSummary.class, "campaign-summary.json") + "]"));

        final GitHubPage<GitHubCampaignSummary> page = api().listOrgCampaigns("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CampaignsCatalogFixtures.campaignSummary());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/campaigns");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listOrgCampaigns_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCampaignSummary.class, "campaign-summary.json") + "]"));

        final GitHubPage<GitHubCampaignSummary> page =
                api().listOrgCampaigns("org", CampaignsCatalogFixtures.listOrgCampaignsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CampaignsCatalogFixtures.campaignSummary());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/campaigns");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listOrgCampaigns_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCampaignSummary.class, "campaign-summary.json") + "]"));

        final GitHubPage<GitHubCampaignSummary> page = api().listOrgCampaigns("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CampaignsCatalogFixtures.campaignSummary());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/campaigns");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listOrgCampaigns_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCampaignSummary.class, "campaign-summary.json") + "]"));

        final GitHubPage<GitHubCampaignSummary> page = api().listOrgCampaigns(
                        "org", CampaignsCatalogFixtures.listOrgCampaignsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CampaignsCatalogFixtures.campaignSummary());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/campaigns");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listOrgCampaigns_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCampaignsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgCampaigns("org", (GitHubListOrgCampaignsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgCampaigns_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCampaignsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgCampaigns("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgCampaigns_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCampaignsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listOrgCampaigns("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgCampaigns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCampaignsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgCampaigns(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCampaign_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCampaignsApi otherFlavor =
                new GitHubCampaignsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createCampaign("org", CampaignsCatalogFixtures.createCampaignPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createCampaign_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCampaignsApi otherFlavor =
                new GitHubCampaignsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createCampaign("org", CampaignsCatalogFixtures.createCampaignPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createCampaign_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCampaignSummary.class, "campaign-summary.json")));

        final GitHubCampaignSummary result =
                api().createCampaign("org", CampaignsCatalogFixtures.createCampaignPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CampaignsCatalogFixtures.campaignSummary());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/campaigns");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createCampaign_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createCampaign("org", CampaignsCatalogFixtures.createCampaignPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createCampaign_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCampaignsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCampaign("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCampaign_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCampaignsApi api = api();
        final GitHubCreateCampaignPayload payload = CampaignsCatalogFixtures.createCampaignPayload();

        final Throwable thrown = catchThrowable(() -> api.createCampaign(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCampaignSummary_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCampaignsApi otherFlavor =
                new GitHubCampaignsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCampaignSummary("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCampaignSummary_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCampaignsApi otherFlavor =
                new GitHubCampaignsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCampaignSummary("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCampaignSummary_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCampaignSummary.class, "campaign-summary.json")));

        final Optional<GitHubCampaignSummary> result = api().getCampaignSummary("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CampaignsCatalogFixtures.campaignSummary());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/campaigns/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCampaignSummary_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCampaignSummary> result = api().getCampaignSummary("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCampaignSummary_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCampaignsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCampaignSummary(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateCampaign_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCampaignsApi otherFlavor =
                new GitHubCampaignsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.updateCampaign("org", 3_000_000_000L, CampaignsCatalogFixtures.updateCampaignPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateCampaign_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCampaignsApi otherFlavor =
                new GitHubCampaignsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.updateCampaign("org", 3_000_000_000L, CampaignsCatalogFixtures.updateCampaignPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateCampaign_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCampaignSummary.class, "campaign-summary.json")));

        final GitHubCampaignSummary result =
                api().updateCampaign("org", 3_000_000_000L, CampaignsCatalogFixtures.updateCampaignPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CampaignsCatalogFixtures.campaignSummary());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/campaigns/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateCampaign_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateCampaign("org", 3_000_000_000L, CampaignsCatalogFixtures.updateCampaignPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateCampaign_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCampaignsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateCampaign("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateCampaign_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCampaignsApi api = api();
        final GitHubUpdateCampaignPayload payload = CampaignsCatalogFixtures.updateCampaignPayload();

        final Throwable thrown = catchThrowable(() -> api.updateCampaign(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCampaign_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCampaignsApi otherFlavor =
                new GitHubCampaignsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCampaign("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCampaign_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCampaignsApi otherFlavor =
                new GitHubCampaignsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCampaign("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCampaign_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCampaign("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /orgs/org/campaigns/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCampaign_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteCampaign("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCampaign_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCampaignsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCampaign(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
