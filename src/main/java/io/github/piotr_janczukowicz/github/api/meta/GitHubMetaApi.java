package io.github.piotr_janczukowicz.github.api.meta;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public final class GitHubMetaApi extends GitHubResourceApi {
    private static final PathTemplate ROOT = PathTemplate.of("/");
    private static final PathTemplate GET = PathTemplate.of("/meta");
    private static final PathTemplate GET_OCTOCAT = PathTemplate.of("/octocat");
    private static final PathTemplate GET_ALL_VERSIONS = PathTemplate.of("/versions");
    private static final PathTemplate GET_ZEN = PathTemplate.of("/zen");
    private static final JsonType<List<LocalDate>> LOCAL_DATE_LIST_TYPE = JsonTypes.listOf(LocalDate.class);

    public GitHubMetaApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Root ({@code GET /}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubApiRoot root() throws IOException {
        return caller.fetch(get(ROOT), GitHubApiRoot.class);
    }

    /**
     * Get ({@code GET /meta}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubApiOverview get() throws IOException {
        return caller.fetch(get(GET), GitHubApiOverview.class);
    }

    /**
     * Get octocat ({@code GET /octocat}).
     *
     * @return the text of the body
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public String getOctocat() throws IOException {
        return getOctocat(GitHubGetOctocatFilter.empty());
    }

    /**
     * Get octocat ({@code GET /octocat}).
     *
     * @param filter the optional query parameters
     * @return the text of the body
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public String getOctocat(final GitHubGetOctocatFilter filter) throws IOException {
        requireNonNull(filter, "filter");
        return fetchText(get(GET_OCTOCAT)
                .withQuery(filter.toQueryParameters())
                .withHeader("Accept", "application/octocat-stream, */*;q=0.1"));
    }

    /**
     * Get all versions ({@code GET /versions}).
     *
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<LocalDate> getAllVersions() throws IOException {
        requireFlavor("meta/get-all-versions", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        return caller.fetch(get(GET_ALL_VERSIONS), LOCAL_DATE_LIST_TYPE);
    }

    /**
     * Get zen ({@code GET /zen}).
     *
     * @return the text of the body
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public String getZen() throws IOException {
        return fetchText(get(GET_ZEN).withHeader("Accept", "text/plain, */*;q=0.1"));
    }
}
