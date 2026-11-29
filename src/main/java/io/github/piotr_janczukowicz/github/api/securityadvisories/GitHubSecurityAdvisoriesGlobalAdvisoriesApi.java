package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitHubSecurityAdvisoriesGlobalAdvisoriesApi extends GitHubResourceApi {
    private static final PathTemplate LIST_GLOBAL_ADVISORIES = PathTemplate.of("/advisories");
    private static final PathTemplate GET_GLOBAL_ADVISORY = PathTemplate.of("/advisories/{ghsa_id}");
    private static final JsonType<List<GitHubGlobalAdvisory>> GLOBAL_ADVISORY_LIST_TYPE =
            JsonTypes.listOf(GitHubGlobalAdvisory.class);
    private static final GitHubListSpec<GitHubGlobalAdvisory> GLOBAL_ADVISORY_CURSOR_SPEC =
            GitHubListSpec.array(GitHubPageRequestKindValidators.CURSOR, GLOBAL_ADVISORY_LIST_TYPE);

    public GitHubSecurityAdvisoriesGlobalAdvisoriesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List global advisories ({@code GET /advisories}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGlobalAdvisory> listGlobalAdvisories() throws IOException {
        return listGlobalAdvisories(GitHubListGlobalAdvisoriesFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List global advisories ({@code GET /advisories}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGlobalAdvisory> listGlobalAdvisories(final GitHubPageRequest request) throws IOException {
        return listGlobalAdvisories(GitHubListGlobalAdvisoriesFilter.empty(), request);
    }

    /**
     * List global advisories ({@code GET /advisories}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGlobalAdvisory> listGlobalAdvisories(final GitHubListGlobalAdvisoriesFilter filter)
            throws IOException {
        return listGlobalAdvisories(filter, GitHubPageRequest.byCursor());
    }

    /**
     * List global advisories ({@code GET /advisories}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGlobalAdvisory> listGlobalAdvisories(
            final GitHubListGlobalAdvisoriesFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(LIST_GLOBAL_ADVISORIES, filter.toQueryParameters(), request, GLOBAL_ADVISORY_CURSOR_SPEC);
    }

    /**
     * Get global advisory ({@code GET /advisories/{ghsa_id}}).
     *
     * @param ghsaId the ghsa_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code ghsaId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubGlobalAdvisory> getGlobalAdvisory(final String ghsaId) throws IOException {
        requireNotBlank(ghsaId, "ghsaId");
        return caller.find(get(GET_GLOBAL_ADVISORY, ghsaId), GitHubGlobalAdvisory.class);
    }
}
