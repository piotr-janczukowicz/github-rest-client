package io.github.piotr_janczukowicz.github.api.generic;

import static io.github.piotr_janczukowicz.http.HttpHeaderNames.LINK;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.test.http.StubHttpServer.status;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.GitHubHeaders;
import io.github.piotr_janczukowicz.github.client.GhesVersion;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.GitHubClientConfiguration;
import io.github.piotr_janczukowicz.github.client.GitHubClients;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubSearchEnvelope;
import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.http.HttpHeaders;
import io.github.piotr_janczukowicz.http.HttpMethod;
import io.github.piotr_janczukowicz.http.client.HttpGenericApi;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.test.TestClients;
import io.github.piotr_janczukowicz.test.http.StubHttpServer.RecordedRequest;
import io.github.piotr_janczukowicz.test.http.StubHttpServer.StubResponse;
import io.github.piotr_janczukowicz.testsupport.client.AbstractGenericApiIntegrationTest;
import io.github.piotr_janczukowicz.testsupport.client.CredentialCase;
import io.github.piotr_janczukowicz.testsupport.client.WireOptions;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

class GitHubGenericApiIntegrationTest extends AbstractGenericApiIntegrationTest<GitHubClient, GitHubGenericRequest> {

    private static final String API_ROOT = "/api/v3";
    private static final String ITEMS = "/items";
    private static final String SEARCH = "/search/items";
    private static final JsonType<List<String>> STRINGS = JsonTypes.listOf(String.class);
    private static final JsonType<Wrapper> WRAPPER = JsonTypes.of(Wrapper.class);
    private static final JsonType<SearchBody> SEARCH_BODY = JsonTypes.of(SearchBody.class);

    private record Wrapper(int totalCount, List<String> items) {}

    private record SearchBody(int totalCount, boolean incompleteResults, List<String> items) {}

    @Override
    protected GitHubClient client(final URI server, final WireOptions options) {
        final GitHubClientConfiguration configuration = GitHubClientConfiguration.builder()
                .baseUri(URI.create(server + API_ROOT + "/"))
                .flavor(GitHubFlavor.GHES)
                .ghesVersion(GhesVersion.supported().getLast())
                .transport(transport -> transport
                        .maxSlotWait(options.maxSlotWait())
                        .connectTimeout(options.connectTimeout())
                        .responseTimeout(options.responseTimeout())
                        .maxResponseBytes(options.maxResponseBytes())
                        .maxConcurrentRequests(options.maxConcurrentRequests()))
                .retry(options.retry())
                .pagination(options.pagination())
                .mutationInterval(options.mutationInterval())
                .defaultHeaders(HttpHeaders.of(options.defaultHeaders()))
                .build();
        return GitHubClients.create(
                AuthenticationProviders.bearer(options.token()), TestClients.USER_AGENT, configuration);
    }

    @Override
    protected HttpGenericApi<GitHubGenericRequest> api(final GitHubClient client) {
        return new GitHubGenericApi(GitHubCaller.of(client));
    }

    @Override
    protected GitHubGenericRequest request(
            final HttpMethod method,
            final String path,
            final List<String> pathVariables,
            final Map<String, List<String>> query,
            final HttpHeaders headers,
            final @Nullable HttpBody body) {
        return new GitHubGenericRequest(method, path, pathVariables, query, headers, body);
    }

    @Override
    protected String apiRoot() {
        return API_ROOT;
    }

    @Override
    protected List<CredentialCase<GitHubClient>> credentialCases() {
        return List.of(new CredentialCase<>(
                "bearer",
                server -> client(server, WireOptions.defaults()),
                Map.of("Authorization", "Bearer " + WireOptions.defaults().token())));
    }

    @Override
    protected StubResponse rateLimitedResponse() {
        return status(429).header("Retry-After", "0");
    }

    @Override
    protected Class<GitHubNotFoundException> notFoundException() {
        return GitHubNotFoundException.class;
    }

    @Override
    protected Class<GitHubApiException> badRequestException() {
        return GitHubApiException.class;
    }

    @Test
    void fetch_shouldSendThePinnedApiVersion_whenTheRequestHasAnExtraHeader() throws Exception {
        stub(GET, ITEMS, json("[]"));
        final GitHubClient client = client();
        final GitHubGenericRequest request =
                GitHubGenericRequest.get(ITEMS).withHeaders(HttpHeaders.of("X-Custom", "1"));

        new GitHubGenericApi(GitHubCaller.of(client)).fetch(request, STRINGS);

        final RecordedRequest sent = HTTP.requests().getFirst();
        assertSoftly(softly -> {
            softly.assertThat(sent.header(GitHubHeaders.API_VERSION)).contains(GitHubClient.API_VERSION);
            softly.assertThat(sent.header("X-Custom")).contains("1");
        });
    }

    @Test
    void list_shouldWalkThePages_whenTheLinkIsRelativeToTheServerRoot() throws Exception {
        stub(GET, ITEMS, json("[\"a\"]").header(LINK, next(ITEMS, 2)), json("[\"b\"]"));
        final GitHubClient client = client();

        final GitHubPage<String> first = new GitHubGenericApi(GitHubCaller.of(client))
                .list(GitHubGenericRequest.get(ITEMS), GitHubPageRequest.byPage(), STRINGS);
        final Optional<GitHubPage<String>> second = first.next();

        assertSoftly(softly -> {
            softly.assertThat(first.items()).containsExactly("a");
            softly.assertThat(second).isPresent();
            softly.assertThat(second.orElseThrow().items()).containsExactly("b");
            softly.assertThat(HTTP.requests())
                    .extracting(RecordedRequest::path)
                    .containsExactly(API_ROOT + ITEMS, API_ROOT + ITEMS);
            softly.assertThat(HTTP.requests().getLast().rawQuery()).contains("page=2");
        });
    }

    @Test
    void list_shouldWalkThePages_whenTheBodyWrapsTheArray() throws Exception {
        stub(
                GET,
                ITEMS,
                json("{\"total_count\":2,\"items\":[\"a\"]}").header(LINK, next(ITEMS, 2)),
                json("{\"total_count\":2,\"items\":[\"b\"]}"));
        final GitHubClient client = client();

        final List<String> all = new GitHubGenericApi(GitHubCaller.of(client))
                .list(GitHubGenericRequest.get(ITEMS), GitHubPageRequest.byPage(), WRAPPER, Wrapper::items)
                .all();

        assertThat(all).containsExactly("a", "b");
    }

    @Test
    void search_shouldExposeTheEnvelopeAndWalkTheRelativeLink_whenAPageHasANext() throws Exception {
        stub(
                GET,
                SEARCH,
                json("{\"total_count\":3,\"incomplete_results\":true,\"items\":[\"a\",\"b\"]}")
                        .header(LINK, next(SEARCH, 2)),
                json("{\"total_count\":3,\"incomplete_results\":false,\"items\":[\"c\"]}"));
        final GitHubClient client = client();

        final GitHubPage<String> first = new GitHubGenericApi(GitHubCaller.of(client))
                .search(
                        GitHubGenericRequest.get(SEARCH),
                        GitHubPageRequest.byPage(),
                        SEARCH_BODY,
                        GitHubGenericApiIntegrationTest::envelope);
        final GitHubPage<String> second = first.next().orElseThrow();
        final Optional<GitHubPage<String>> end = second.next();

        assertSoftly(softly -> {
            softly.assertThat(first.items()).containsExactly("a", "b");
            softly.assertThat(first.isIncomplete()).isTrue();
            softly.assertThat(second.items()).containsExactly("c");
            softly.assertThat(second.isIncomplete()).isFalse();
            softly.assertThat(HTTP.requests())
                    .extracting(RecordedRequest::path)
                    .containsExactly(API_ROOT + SEARCH, API_ROOT + SEARCH);
            softly.assertThat(end).isEmpty();
        });
    }

    @Test
    void search_shouldStopAtTheResultCap_whenTheNextPageStartsPastIt() throws Exception {
        stub(
                GET,
                SEARCH,
                json("{\"total_count\":5000,\"incomplete_results\":false,\"items\":[\"a\"]}")
                        .header(LINK, next(SEARCH, 12)));
        final GitHubClient client = client();
        final GitHubPage<String> first = new GitHubGenericApi(GitHubCaller.of(client))
                .search(
                        GitHubGenericRequest.get(SEARCH),
                        GitHubPageNumberRequest.of(11, 100),
                        SEARCH_BODY,
                        GitHubGenericApiIntegrationTest::envelope);

        final Optional<GitHubPage<String>> next = first.next();

        assertSoftly(softly -> {
            softly.assertThat(next).isEmpty();
            softly.assertThat(HTTP.requests()).hasSize(1);
        });
    }

    @Test
    void list_shouldFollowTheLinkPastTheSearchCap_whenTheRequestIsNotASearch() throws Exception {
        stub(GET, ITEMS, json("[\"a\"]").header(LINK, next(ITEMS, 12)), json("[\"b\"]"));
        final GitHubClient client = client();
        final GitHubPage<String> first = new GitHubGenericApi(GitHubCaller.of(client))
                .list(GitHubGenericRequest.get(ITEMS), GitHubPageNumberRequest.of(11, 100), STRINGS);

        final Optional<GitHubPage<String>> next = first.next();

        assertSoftly(softly -> {
            softly.assertThat(next).isPresent();
            softly.assertThat(next.orElseThrow().items()).containsExactly("b");
        });
    }

    private static GitHubSearchEnvelope<String> envelope(final SearchBody body) {
        return new GitHubSearchEnvelope<>(body.totalCount(), body.incompleteResults(), body.items(), null, null);
    }

    private static String next(final String path, final int page) {
        return "<" + API_ROOT + path + "?page=" + page + "&" + TestClients.perPageQuery() + ">; rel=\"next\"";
    }
}
