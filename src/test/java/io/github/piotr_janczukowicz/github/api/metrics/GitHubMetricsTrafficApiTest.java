package io.github.piotr_janczukowicz.github.api.metrics;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubMetricsTrafficApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubMetricsTrafficApi api() {
        return new GitHubMetricsTrafficApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubMetricsTrafficApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getClones_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMetricsTrafficApi otherFlavor =
                new GitHubMetricsTrafficApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getClones("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getClones_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMetricsTrafficApi otherFlavor =
                new GitHubMetricsTrafficApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getClones("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getClones_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCloneTraffic.class, "clone-traffic.json")));

        final GitHubCloneTraffic result = api().getClones("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MetricsCatalogFixtures.cloneTraffic());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/traffic/clones");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getClones_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getClones("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getClones_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCloneTraffic.class, "clone-traffic.json")));

        api().getClones("owner", "repo", MetricsCatalogFixtures.getClonesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("per", "day");
    }

    @Test
    void getClones_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubMetricsTrafficApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getClones("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getClones_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMetricsTrafficApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getClones(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getTopPaths_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMetricsTrafficApi otherFlavor =
                new GitHubMetricsTrafficApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTopPaths("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getTopPaths_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMetricsTrafficApi otherFlavor =
                new GitHubMetricsTrafficApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTopPaths("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getTopPaths_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubContentTraffic.class, "content-traffic.json") + "]"));

        final List<GitHubContentTraffic> result = api().getTopPaths("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(MetricsCatalogFixtures.contentTraffic());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/traffic/popular/paths");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getTopPaths_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMetricsTrafficApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getTopPaths(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getTopReferrers_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMetricsTrafficApi otherFlavor =
                new GitHubMetricsTrafficApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTopReferrers("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getTopReferrers_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMetricsTrafficApi otherFlavor =
                new GitHubMetricsTrafficApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTopReferrers("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getTopReferrers_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubReferrerTraffic.class, "referrer-traffic.json") + "]"));

        final List<GitHubReferrerTraffic> result = api().getTopReferrers("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(MetricsCatalogFixtures.referrerTraffic());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/traffic/popular/referrers");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getTopReferrers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMetricsTrafficApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getTopReferrers(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getViews_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMetricsTrafficApi otherFlavor =
                new GitHubMetricsTrafficApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getViews("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getViews_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMetricsTrafficApi otherFlavor =
                new GitHubMetricsTrafficApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getViews("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getViews_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubViewTraffic.class, "view-traffic.json")));

        final GitHubViewTraffic result = api().getViews("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MetricsCatalogFixtures.viewTraffic());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/traffic/views");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getViews_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getViews("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getViews_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubViewTraffic.class, "view-traffic.json")));

        api().getViews("owner", "repo", MetricsCatalogFixtures.getClonesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("per", "day");
    }

    @Test
    void getViews_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubMetricsTrafficApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getViews("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getViews_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMetricsTrafficApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getViews(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
