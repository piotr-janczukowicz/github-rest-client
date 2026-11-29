package io.github.piotr_janczukowicz.github.api.gists;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubBaseGist;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubGistApi extends GitHubResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_GISTID = "gistId";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST = PathTemplate.of("/gists");
    private static final PathTemplate LIST_PUBLIC = PathTemplate.of("/gists/public");
    private static final PathTemplate LIST_STARRED = PathTemplate.of("/gists/starred");
    private static final PathTemplate GET = PathTemplate.of("/gists/{gist_id}");
    private static final PathTemplate LIST_COMMITS = PathTemplate.of("/gists/{gist_id}/commits");
    private static final PathTemplate LIST_FORKS = PathTemplate.of("/gists/{gist_id}/forks");
    private static final PathTemplate CHECK_IS_STARRED = PathTemplate.of("/gists/{gist_id}/star");
    private static final PathTemplate GET_REVISION = PathTemplate.of("/gists/{gist_id}/{sha}");
    private static final PathTemplate LIST_FOR_USER = PathTemplate.of("/users/{username}/gists");
    private static final JsonType<List<GitHubBaseGist>> BASE_GIST_LIST_TYPE = JsonTypes.listOf(GitHubBaseGist.class);
    private static final JsonType<List<GitHubGistCommit>> GIST_COMMIT_LIST_TYPE =
            JsonTypes.listOf(GitHubGistCommit.class);
    private static final JsonType<List<GitHubGistSimple>> GIST_SIMPLE_LIST_TYPE =
            JsonTypes.listOf(GitHubGistSimple.class);
    private static final GitHubListSpec<GitHubBaseGist> BASE_GIST_SINCE_SPEC =
            GitHubListSpec.since(BASE_GIST_LIST_TYPE);
    private static final GitHubListSpec<GitHubGistCommit> GIST_COMMIT_SPEC =
            GitHubListSpec.pages(GIST_COMMIT_LIST_TYPE);
    private static final GitHubListSpec<GitHubGistSimple> GIST_SIMPLE_SPEC =
            GitHubListSpec.pages(GIST_SIMPLE_LIST_TYPE);

    public GitHubGistApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /gists}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> list() throws IOException {
        return list(GitHubListFilter.empty(), GitHubPageRequest.bySince());
    }

    /**
     * List ({@code GET /gists}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> list(final GitHubPageRequest request) throws IOException {
        return list(GitHubListFilter.empty(), request);
    }

    /**
     * List ({@code GET /gists}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> list(final GitHubListFilter filter) throws IOException {
        return list(filter, GitHubPageRequest.bySince());
    }

    /**
     * List ({@code GET /gists}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> list(final GitHubListFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST, filter.toQueryParameters(), request, BASE_GIST_SINCE_SPEC);
    }

    /**
     * Create ({@code POST /gists}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubGistSimple create(final GitHubCreatePayload payload) throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST), payload), GitHubGistSimple.class);
    }

    /**
     * List public ({@code GET /gists/public}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> listPublic() throws IOException {
        return listPublic(GitHubListPublicFilter.empty(), GitHubPageRequest.bySince());
    }

    /**
     * List public ({@code GET /gists/public}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> listPublic(final GitHubPageRequest request) throws IOException {
        return listPublic(GitHubListPublicFilter.empty(), request);
    }

    /**
     * List public ({@code GET /gists/public}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> listPublic(final GitHubListPublicFilter filter) throws IOException {
        return listPublic(filter, GitHubPageRequest.bySince());
    }

    /**
     * List public ({@code GET /gists/public}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> listPublic(final GitHubListPublicFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_PUBLIC, filter.toQueryParameters(), request, BASE_GIST_SINCE_SPEC);
    }

    /**
     * List starred ({@code GET /gists/starred}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> listStarred() throws IOException {
        return listStarred(GitHubListStarredFilter.empty(), GitHubPageRequest.bySince());
    }

    /**
     * List starred ({@code GET /gists/starred}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> listStarred(final GitHubPageRequest request) throws IOException {
        return listStarred(GitHubListStarredFilter.empty(), request);
    }

    /**
     * List starred ({@code GET /gists/starred}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> listStarred(final GitHubListStarredFilter filter) throws IOException {
        return listStarred(filter, GitHubPageRequest.bySince());
    }

    /**
     * List starred ({@code GET /gists/starred}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> listStarred(final GitHubListStarredFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_STARRED, filter.toQueryParameters(), request, BASE_GIST_SINCE_SPEC);
    }

    /**
     * Get ({@code GET /gists/{gist_id}}).
     *
     * @param gistId the gist_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubGistSimple> get(final String gistId) throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        return caller.find(get(GET, gistId), GitHubGistSimple.class);
    }

    /**
     * Update ({@code PATCH /gists/{gist_id}}).
     *
     * @param gistId the gist_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubGistSimple update(final String gistId, final GitHubUpdatePayload payload) throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(GET, gistId), payload), GitHubGistSimple.class);
    }

    /**
     * Delete ({@code DELETE /gists/{gist_id}}).
     *
     * @param gistId the gist_id
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void delete(final String gistId) throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        caller.send(delete(GET, gistId));
    }

    /**
     * List commits ({@code GET /gists/{gist_id}/commits}).
     *
     * @param gistId the gist_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGistCommit> listCommits(final String gistId) throws IOException {
        return listCommits(gistId, GitHubPageRequest.byPage());
    }

    /**
     * List commits ({@code GET /gists/{gist_id}/commits}).
     *
     * @param gistId the gist_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGistCommit> listCommits(final String gistId, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_COMMITS, Map.of(), request, GIST_COMMIT_SPEC, gistId);
    }

    /**
     * List forks ({@code GET /gists/{gist_id}/forks}).
     *
     * @param gistId the gist_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGistSimple> listForks(final String gistId) throws IOException {
        return listForks(gistId, GitHubPageRequest.byPage());
    }

    /**
     * List forks ({@code GET /gists/{gist_id}/forks}).
     *
     * @param gistId the gist_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGistSimple> listForks(final String gistId, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_FORKS, Map.of(), request, GIST_SIMPLE_SPEC, gistId);
    }

    /**
     * Fork ({@code POST /gists/{gist_id}/forks}).
     *
     * @param gistId the gist_id
     * @return the resource
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubBaseGist fork(final String gistId) throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        return caller.fetch(post(LIST_FORKS, gistId), GitHubBaseGist.class);
    }

    /**
     * Check is starred ({@code GET /gists/{gist_id}/star}).
     *
     * @param gistId the gist_id
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public boolean checkIsStarred(final String gistId) throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        return caller.exists(get(CHECK_IS_STARRED, gistId));
    }

    /**
     * Star ({@code PUT /gists/{gist_id}/star}).
     *
     * @param gistId the gist_id
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void star(final String gistId) throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        caller.send(put(CHECK_IS_STARRED, gistId));
    }

    /**
     * Unstar ({@code DELETE /gists/{gist_id}/star}).
     *
     * @param gistId the gist_id
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void unstar(final String gistId) throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        caller.send(delete(CHECK_IS_STARRED, gistId));
    }

    /**
     * Get revision ({@code GET /gists/{gist_id}/{sha}}).
     *
     * @param gistId the gist_id
     * @param sha the sha
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code gistId} or {@code sha} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubGistSimple> getRevision(final String gistId, final String sha) throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        requireNotBlank(sha, "sha");
        return caller.find(get(GET_REVISION, gistId, sha), GitHubGistSimple.class);
    }

    /**
     * List for user ({@code GET /users/{username}/gists}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> listForUser(final String username) throws IOException {
        return listForUser(username, GitHubListForUserFilter.empty(), GitHubPageRequest.bySince());
    }

    /**
     * List for user ({@code GET /users/{username}/gists}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> listForUser(final String username, final GitHubPageRequest request)
            throws IOException {
        return listForUser(username, GitHubListForUserFilter.empty(), request);
    }

    /**
     * List for user ({@code GET /users/{username}/gists}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> listForUser(final String username, final GitHubListForUserFilter filter)
            throws IOException {
        return listForUser(username, filter, GitHubPageRequest.bySince());
    }

    /**
     * List for user ({@code GET /users/{username}/gists}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubBaseGist> listForUser(
            final String username, final GitHubListForUserFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, "username");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_FOR_USER, filter.toQueryParameters(), request, BASE_GIST_SINCE_SPEC, username);
    }
}
