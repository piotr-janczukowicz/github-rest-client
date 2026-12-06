package io.github.piotr_janczukowicz.github.api.generic;

import static io.github.piotr_janczukowicz.http.HttpHeaderNames.ACCEPT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.http.HttpHeaders;
import io.github.piotr_janczukowicz.http.HttpMethod;
import io.github.piotr_janczukowicz.http.client.HttpCall;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubGenericRequestTest {

    @ParameterizedTest
    @ValueSource(
            strings = {
                "repos",
                "https://evil.example/repos",
                "//evil.example/repos",
                "/repos?per_page=1",
                "/repos#top",
                "/repos/../admin",
                "/repos/./x",
                "/repos/%2e%2e/admin",
                "/repos\\admin",
                "/repos%2Fadmin",
                "/repos/%5cadmin"
            })
    void constructor_shouldThrow_whenPathIsAmbiguous(final String path) {
        final Throwable thrown = catchThrowable(() -> GitHubGenericRequest.get(path));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("path");
    }

    @ParameterizedTest
    @ValueSource(strings = {"Authorization", "authorization", "X-GitHub-Api-Version", "X-GITHUB-API-VERSION", "Host"})
    void constructor_shouldThrow_whenHeaderIsReserved(final String name) {
        final HttpHeaders headers = HttpHeaders.of(ACCEPT, "application/json", name, "x");
        final GitHubGenericRequest request = GitHubGenericRequest.get("/zen");

        final Throwable thrown = catchThrowable(() -> request.withHeaders(headers));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining(name);
    }

    @Test
    void constructor_shouldThrow_whenPathNull() {
        final Throwable thrown = catchThrowable(() -> GitHubGenericRequest.get(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }

    @Test
    void get_shouldReturnGetRequestWithoutBody_whenPathGiven() {
        final GitHubGenericRequest request = GitHubGenericRequest.get("/zen");

        assertSoftly(softly -> {
            softly.assertThat(request.method()).isEqualTo(HttpMethod.GET);
            softly.assertThat(request.path()).isEqualTo("/zen");
            softly.assertThat(request.pathVariables()).isEmpty();
            softly.assertThat(request.query()).isEmpty();
            softly.assertThat(request.headers().isEmpty()).isTrue();
            softly.assertThat(request.body()).isNull();
        });
    }

    @Test
    void constructor_shouldCopyQueryValues_whenCallerMutatesListLater() {
        final List<String> values = new ArrayList<>(List.of("1"));
        final GitHubGenericRequest request = GitHubGenericRequest.get("/x").withQuery(Map.of("k", values));

        values.add("2");

        assertThat(request.query()).containsEntry("k", List.of("1"));
    }

    @Test
    void constructor_shouldKeepQueryOrder_whenQueryIsOrdered() {
        final Map<String, List<String>> ordered = new LinkedHashMap<>();
        ordered.put("a", List.of("1"));
        ordered.put("b", List.of("1"));
        ordered.put("z", List.of("1"));
        ordered.put("m", List.of("1"));

        final GitHubGenericRequest request = GitHubGenericRequest.get("/x").withQuery(ordered);

        assertThat(request.query().keySet()).containsExactly("a", "b", "z", "m");
    }

    @ParameterizedTest
    @EnumSource(HttpMethod.class)
    void of_shouldReturnRequestOfMethod_whenMethodGiven(final HttpMethod method) {
        final GitHubGenericRequest request = GitHubGenericRequest.of(method, "/x");

        assertSoftly(softly -> {
            softly.assertThat(request.method()).isEqualTo(method);
            softly.assertThat(request.path()).isEqualTo("/x");
            softly.assertThat(request.body()).isNull();
        });
    }

    @Test
    void of_shouldThrow_whenMethodNull() {
        final Throwable thrown = catchThrowable(() -> GitHubGenericRequest.of(null, "/x"));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("method");
    }

    @Test
    void of_shouldThrow_whenPathIsAmbiguous() {
        final Throwable thrown = catchThrowable(() -> GitHubGenericRequest.of(HttpMethod.HEAD, "/a/../b"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("path");
    }

    @Test
    void put_shouldReturnPutRequest_whenPathGiven() {
        final GitHubGenericRequest request = GitHubGenericRequest.put("/x");

        assertThat(request.method()).isEqualTo(HttpMethod.PUT);
    }

    @Test
    void patch_shouldReturnPatchRequest_whenPathGiven() {
        final GitHubGenericRequest request = GitHubGenericRequest.patch("/x");

        assertThat(request.method()).isEqualTo(HttpMethod.PATCH);
    }

    @Test
    void delete_shouldReturnDeleteRequest_whenPathGiven() {
        final GitHubGenericRequest request = GitHubGenericRequest.delete("/x");

        assertThat(request.method()).isEqualTo(HttpMethod.DELETE);
    }

    @Test
    void toCall_shouldSetRawBody_whenBodySet() {
        final HttpBody body = HttpBody.of(new byte[] {1, 2});
        final GitHubGenericRequest request = GitHubGenericRequest.put("/x").withBody(body);

        final HttpCall call = request.toCall();

        assertThat(call.body()).isEqualTo(body);
    }

    @Test
    void toCall_shouldEncodeVariableAsOneSegment_whenValueContainsSlashDotsAndQuestionMark() {
        final GitHubGenericRequest request =
                GitHubGenericRequest.get("/repos/{owner}/{repo}").withPathVariables(List.of("a/b", "..?x"));

        final HttpCall call = request.toCall();
        final String path = call.requirePath();

        assertSoftly(softly -> {
            softly.assertThat(path).startsWith("/repos/");
            softly.assertThat(path.substring("/repos/".length()).split("/")).hasSize(2);
            softly.assertThat(path).doesNotContain("?").doesNotContain("/../");
        });
    }

    @Test
    void toCall_shouldKeepQueryAndAllowedHeaders_whenSet() {
        final GitHubGenericRequest request = GitHubGenericRequest.get("/zen")
                .withQuery(Map.of("q", List.of("a", "b")))
                .withHeaders(HttpHeaders.of(ACCEPT, "text/plain", "X-Custom", "1"));

        final HttpCall call = request.toCall();

        assertSoftly(softly -> {
            softly.assertThat(call.query()).containsEntry("q", List.of("a", "b"));
            softly.assertThat(call.headers().get(ACCEPT)).contains("text/plain");
            softly.assertThat(call.headers().get("X-Custom")).contains("1");
        });
    }
}
