package io.github.piotr_janczukowicz.github.api.generic;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.http.HttpHeaderNames;
import io.github.piotr_janczukowicz.http.HttpHeaders;
import io.github.piotr_janczukowicz.http.HttpMethod;
import io.github.piotr_janczukowicz.http.client.HttpGenericRequest;
import io.github.piotr_janczukowicz.http.client.internal.HttpGenericRequests;
import io.github.piotr_janczukowicz.http.uri.HttpUris;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

/**
 * A call to the GitHub REST API described by hand, for {@link GitHubGenericApi}.
 *
 * <p>The path is relative to the API base of the client and may contain placeholders in braces; each path variable
 * fills one placeholder in order and is percent-encoded as a single segment, so a value such as {@code a/b} or
 * {@code ..} cannot change the path. A path that is not absolute ({@code /...}), or that contains a query, fragment,
 * backslash, empty or dot segment, or an encoded separator, is refused.
 *
 * <p>The API version is fixed to {@value GitHubClient#API_VERSION} and the credentials are those of the client, so the
 * headers {@code X-GitHub-Api-Version}, {@code Authorization} and {@code Host} are refused (the framing headers
 * {@code Content-Length} and {@code Transfer-Encoding} are refused by {@link HttpHeaders} itself).
 *
 * <p>The body is sent as given and {@code Content-Type} is the one in {@code headers}. To send a JSON value, encode it
 * with {@code JsonCodec.encode}, wrap the bytes with {@link HttpBody#of(byte[])} and give the header
 * {@code Content-Type: application/json}.
 *
 * @param method HTTP method
 * @param path path template relative to the API base, starting with {@code /}
 * @param pathVariables values for the placeholders of {@code path}, in order
 * @param query query parameters
 * @param headers extra request headers
 * @param body raw body, or {@code null}
 */
public record GitHubGenericRequest(
        HttpMethod method,
        String path,
        List<String> pathVariables,
        Map<String, List<String>> query,
        HttpHeaders headers,
        @Nullable HttpBody body)
        implements HttpGenericRequest {

    private static final Set<String> RESERVED_HEADERS = Set.of(
            "x-github-api-version",
            HttpHeaderNames.AUTHORIZATION.toLowerCase(Locale.ROOT),
            HttpHeaderNames.HOST.toLowerCase(Locale.ROOT));

    public GitHubGenericRequest {
        requireNonNull(method, "method");
        requireNonNull(path, "path");
        requireNonNull(pathVariables, "pathVariables");
        requireNonNull(query, "query");
        requireNonNull(headers, "headers");
        HttpGenericRequests.requirePath(path);
        HttpGenericRequests.requireNoReservedHeaders(headers, RESERVED_HEADERS);
        pathVariables = List.copyOf(pathVariables);
        query = HttpUris.unmodifiableQueryValues(query);
    }

    /**
     * Request of any method, such as HEAD or OPTIONS.
     *
     * @param method HTTP method
     * @param path path template
     * @return request without variables, query, headers or body
     * @throws NullPointerException if an argument is {@code null}
     * @throws IllegalArgumentException if {@code path} is refused
     */
    public static GitHubGenericRequest of(final HttpMethod method, final String path) {
        return new GitHubGenericRequest(method, path, List.of(), Map.of(), HttpHeaders.empty(), null);
    }

    /**
     * GET request.
     *
     * @param path path template
     * @return request without variables, query, headers or body
     * @throws NullPointerException if {@code path} is {@code null}
     * @throws IllegalArgumentException if {@code path} is refused
     */
    public static GitHubGenericRequest get(final String path) {
        return of(HttpMethod.GET, path);
    }

    /**
     * POST request.
     *
     * @param path path template
     * @return request without variables, query, headers or body
     * @throws NullPointerException if {@code path} is {@code null}
     * @throws IllegalArgumentException if {@code path} is refused
     */
    public static GitHubGenericRequest post(final String path) {
        return of(HttpMethod.POST, path);
    }

    /**
     * PUT request.
     *
     * @param path path template
     * @return request without variables, query, headers or body
     * @throws NullPointerException if {@code path} is {@code null}
     * @throws IllegalArgumentException if {@code path} is refused
     */
    public static GitHubGenericRequest put(final String path) {
        return of(HttpMethod.PUT, path);
    }

    /**
     * PATCH request.
     *
     * @param path path template
     * @return request without variables, query, headers or body
     * @throws NullPointerException if {@code path} is {@code null}
     * @throws IllegalArgumentException if {@code path} is refused
     */
    public static GitHubGenericRequest patch(final String path) {
        return of(HttpMethod.PATCH, path);
    }

    /**
     * DELETE request.
     *
     * @param path path template
     * @return request without variables, query, headers or body
     * @throws NullPointerException if {@code path} is {@code null}
     * @throws IllegalArgumentException if {@code path} is refused
     */
    public static GitHubGenericRequest delete(final String path) {
        return of(HttpMethod.DELETE, path);
    }

    /**
     * Copy with {@code pathVariables}.
     *
     * @param pathVariables values for the placeholders, in order
     * @return new request
     * @throws NullPointerException if {@code pathVariables} is {@code null}
     */
    public GitHubGenericRequest withPathVariables(final List<String> pathVariables) {
        return new GitHubGenericRequest(method, path, pathVariables, query, headers, body);
    }

    /**
     * Copy with {@code query}.
     *
     * @param query query parameters
     * @return new request
     * @throws NullPointerException if {@code query} is {@code null}
     */
    public GitHubGenericRequest withQuery(final Map<String, List<String>> query) {
        return new GitHubGenericRequest(method, path, pathVariables, query, headers, body);
    }

    /**
     * Copy with {@code headers}.
     *
     * @param headers extra headers
     * @return new request
     * @throws NullPointerException if {@code headers} is {@code null}
     * @throws IllegalArgumentException if a header is reserved
     */
    public GitHubGenericRequest withHeaders(final HttpHeaders headers) {
        return new GitHubGenericRequest(method, path, pathVariables, query, headers, body);
    }

    /**
     * Copy with {@code body}.
     *
     * @param body raw body
     * @return new request
     */
    public GitHubGenericRequest withBody(final HttpBody body) {
        return new GitHubGenericRequest(method, path, pathVariables, query, headers, body);
    }
}
