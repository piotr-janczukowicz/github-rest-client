package io.github.piotr_janczukowicz.github.api.meta;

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
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMetaApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubMetaApi api() {
        return new GitHubMetaApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubMetaApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void root_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubApiRoot.class, "api-root.json")));

        final GitHubApiRoot result = api().root();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MetaCatalogFixtures.apiRoot());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void root_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().root());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubApiOverview.class, "api-overview.json")));

        final GitHubApiOverview result = api().get();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MetaCatalogFixtures.apiOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /meta");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().get());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getOctocat_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getOctocat();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /octocat");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("application/octocat-stream, */*;q=0.1");
        });
    }

    @Test
    void getOctocat_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubMetaApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOctocat(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllVersions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubMetaApi otherFlavor = new GitHubMetaApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::getAllVersions);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAllVersions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubMetaApi otherFlavor = new GitHubMetaApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::getAllVersions);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAllVersions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "[\"2026-01-01\"]"));

        final List<LocalDate> result = api().getAllVersions();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(LocalDate.parse("2026-01-01"));
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /versions");
        });
    }

    @Test
    void getZen_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getZen();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /zen");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("text/plain, */*;q=0.1");
        });
    }
}
