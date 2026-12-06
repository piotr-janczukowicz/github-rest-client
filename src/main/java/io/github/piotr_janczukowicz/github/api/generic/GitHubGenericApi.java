package io.github.piotr_janczukowicz.github.api.generic;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.github.pagination.GitHubSearchEnvelope;
import io.github.piotr_janczukowicz.http.client.HttpCall;
import io.github.piotr_janczukowicz.http.client.HttpGenericApi;
import io.github.piotr_janczukowicz.json.JsonType;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/**
 * Sends calls to the GitHub REST API that the typed APIs do not cover, or cover incorrectly. <strong>A last
 * resort:</strong> use the typed APIs where they exist. A generic call has no models, no validation and no check of the
 * GitHub flavor or Enterprise Server version; the caller owns its correctness and compatibility.
 *
 * <p>A call goes through the same client as the typed APIs, so it gets the conditional cache, retry and rate-limit
 * handling, mutation pacing, error mapping and credential renewal. The API version stays fixed to
 * {@value GitHubClient#API_VERSION}: {@link GitHubGenericRequest} refuses the headers that would change it or the
 * credentials, and refuses paths that could leave the API base.
 *
 * <p>Any request can be sent with {@code fetch} (decoded body), {@code send} (raw response) or {@code findText}; a list
 * is walked with {@code list} and a Search API result with {@code search}.
 *
 * <p>Unsuccessful statuses become {@link GitHubApiException} or a subtype; transport failures are {@link IOException}.
 */
public final class GitHubGenericApi extends HttpGenericApi<GitHubGenericRequest> {

    private static final Set<GitHubPageRequestKind> LINK_KINDS = Set.of(
            GitHubPageRequestKind.PAGE,
            GitHubPageRequestKind.SINCE,
            GitHubPageRequestKind.CURSOR,
            GitHubPageRequestKind.DELIVERY_CURSOR);

    private static final String PARAM_TYPE = "type";

    private final GitHubCaller caller;

    /**
     * Generic resource over {@code caller}.
     *
     * @param caller executes and decodes the calls of this resource
     * @throws NullPointerException if {@code caller} is {@code null}
     */
    public GitHubGenericApi(final GitHubCaller caller) {
        super(caller);
        this.caller = caller;
    }

    /**
     * Sends a GET list {@code request} whose body is a JSON array and returns the first page; the page walks the
     * {@code Link} headers of the response. {@code page} binds its query parameters, for example {@code page} and
     * {@code per_page}. Every kind of page request that GitHub pages by {@code Link} is accepted: none, by page, by
     * {@code since}, by cursor and by delivery cursor. A request by start index is refused, because its next page comes
     * from the body; read such a list with {@code fetch}.
     *
     * @param request GET call without body
     * @param page page token, for example {@link GitHubPageRequest#byPage()}
     * @param type type of the list in the response body
     * @param <T> item type
     * @return first page
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws NullPointerException if an argument is {@code null}
     * @throws IllegalArgumentException if {@code request} is not a GET or has a body, {@code page} is a request by
     *     start index, or the query already holds a parameter that {@code page} sets
     */
    public <T> GitHubPage<T> list(
            final GitHubGenericRequest request, final GitHubPageRequest page, final JsonType<List<T>> type)
            throws IOException {
        requireNonNull(type, PARAM_TYPE);
        return caller.list(callOf(request), page, GitHubListSpec.array(LINK_KINDS, type));
    }

    /**
     * Sends a GET list {@code request} whose body is a JSON object that holds the items as one array, for example
     * {@code {"total_count": 2, "workflow_runs": [...]}}, and returns the first page. The walk and the accepted kinds
     * of {@code page} are those of {@link #list(GitHubGenericRequest, GitHubPageRequest, JsonType)}. The page reports
     * no total.
     *
     * @param request GET call without body
     * @param page page token, for example {@link GitHubPageRequest#byPage()}
     * @param type type of the JSON object in the response body
     * @param items takes the array out of the object; {@code null} stands for an empty list
     * @param <W> type of the object
     * @param <T> item type
     * @return first page
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws NullPointerException if an argument is {@code null}
     * @throws IllegalArgumentException if {@code request} is not a GET or has a body, {@code page} is a request by
     *     start index, or the query already holds a parameter that {@code page} sets
     */
    public <W, T> GitHubPage<T> list(
            final GitHubGenericRequest request,
            final GitHubPageRequest page,
            final JsonType<W> type,
            final Function<W, @Nullable List<T>> items)
            throws IOException {
        requireNonNull(type, PARAM_TYPE);
        return caller.list(callOf(request), page, GitHubListSpec.wrapped(LINK_KINDS, type, items));
    }

    /**
     * Sends a GET search {@code request} whose response body is decoded as {@code type} and mapped to a page envelope.
     * The walk stops at the result cap of the Search API, which GitHub applies to its search endpoints only.
     *
     * @param request GET call without body
     * @param page page token, for example {@link GitHubPageRequest#byPage()}
     * @param type type of the response body, including type arguments
     * @param envelope maps the decoded body to the page envelope
     * @param <R> response body type
     * @param <T> item type
     * @return first page
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws NullPointerException if an argument is {@code null}
     * @throws IllegalArgumentException if {@code request} is not a GET or has a body, or its query already holds a
     *     parameter that {@code page} sets
     */
    public <R, T> GitHubPage<T> search(
            final GitHubGenericRequest request,
            final GitHubPageRequest page,
            final JsonType<R> type,
            final Function<R, GitHubSearchEnvelope<T>> envelope)
            throws IOException {
        return caller.list(callOf(request), page, GitHubListSpec.search(type, envelope));
    }

    private static HttpCall callOf(final GitHubGenericRequest request) {
        return requireNonNull(request, "request").toCall();
    }
}
