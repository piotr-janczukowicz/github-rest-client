package io.github.piotr_janczukowicz.github.api.gists;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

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

public final class GitHubGistsCommentsApi extends GitHubResourceApi {
    private static final String PARAM_GISTID = "gistId";
    private static final PathTemplate LIST_COMMENTS = PathTemplate.of("/gists/{gist_id}/comments");
    private static final PathTemplate GET_COMMENT = PathTemplate.of("/gists/{gist_id}/comments/{comment_id}");
    private static final JsonType<List<GitHubGistComment>> GIST_COMMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubGistComment.class);
    private static final GitHubListSpec<GitHubGistComment> GIST_COMMENT_SPEC =
            GitHubListSpec.pages(GIST_COMMENT_LIST_TYPE);

    public GitHubGistsCommentsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List comments ({@code GET /gists/{gist_id}/comments}).
     *
     * @param gistId the gist_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGistComment> listComments(final String gistId) throws IOException {
        return listComments(gistId, GitHubPageRequest.byPage());
    }

    /**
     * List comments ({@code GET /gists/{gist_id}/comments}).
     *
     * @param gistId the gist_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGistComment> listComments(final String gistId, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        requireNonNull(request, "request");
        return pageList(LIST_COMMENTS, Map.of(), request, GIST_COMMENT_SPEC, gistId);
    }

    /**
     * Create comment ({@code POST /gists/{gist_id}/comments}).
     *
     * @param gistId the gist_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubGistComment createComment(final String gistId, final GitHubCreateCommentPayload payload)
            throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_COMMENTS, gistId), payload), GitHubGistComment.class);
    }

    /**
     * Get comment ({@code GET /gists/{gist_id}/comments/{comment_id}}).
     *
     * @param gistId the gist_id
     * @param commentId the comment_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubGistComment> getComment(final String gistId, final long commentId) throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        return caller.find(get(GET_COMMENT, gistId, commentId), GitHubGistComment.class);
    }

    /**
     * Update comment ({@code PATCH /gists/{gist_id}/comments/{comment_id}}).
     *
     * @param gistId the gist_id
     * @param commentId the comment_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubGistComment updateComment(
            final String gistId, final long commentId, final GitHubUpdateCommentPayload payload) throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(GET_COMMENT, gistId, commentId), payload), GitHubGistComment.class);
    }

    /**
     * Delete comment ({@code DELETE /gists/{gist_id}/comments/{comment_id}}).
     *
     * @param gistId the gist_id
     * @param commentId the comment_id
     * @throws IllegalArgumentException if {@code gistId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteComment(final String gistId, final long commentId) throws IOException {
        requireNotBlank(gistId, PARAM_GISTID);
        caller.send(delete(GET_COMMENT, gistId, commentId));
    }
}
