package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class GitHubUsersEmailsApi extends GitHubResourceApi {
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate SET_PRIMARY_EMAIL_VISIBILITY_FOR_AUTHENT =
            PathTemplate.of("/user/email/visibility");
    private static final PathTemplate LIST_EMAILS_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/emails");
    private static final PathTemplate LIST_PUBLIC_EMAILS_FOR_AUTHENTICATED_USE = PathTemplate.of("/user/public_emails");
    private static final JsonType<List<GitHubEmail>> EMAIL_LIST_TYPE = JsonTypes.listOf(GitHubEmail.class);
    private static final GitHubListSpec<GitHubEmail> EMAIL_SPEC = GitHubListSpec.pages(EMAIL_LIST_TYPE);

    public GitHubUsersEmailsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Set primary email visibility for authenticated user ({@code PATCH /user/email/visibility}).
     *
     * @param payload the request body
     * @return the items
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @SuppressWarnings("PMD.LinguisticNaming")
    public List<GitHubEmail> setPrimaryEmailVisibilityForAuthenticatedUser(
            final GitHubSetPrimaryEmailVisibilityPayload payload) throws IOException {
        requireFlavor(
                "users/set-primary-email-visibility-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(SET_PRIMARY_EMAIL_VISIBILITY_FOR_AUTHENT), payload), EMAIL_LIST_TYPE);
    }

    /**
     * List emails for authenticated user ({@code GET /user/emails}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEmail> listEmailsForAuthenticatedUser() throws IOException {
        return listEmailsForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List emails for authenticated user ({@code GET /user/emails}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEmail> listEmailsForAuthenticatedUser(final GitHubPageRequest request) throws IOException {
        requireNonNull(request, "request");
        return list(LIST_EMAILS_FOR_AUTHENTICATED_USER, Map.of(), request, EMAIL_SPEC);
    }

    /**
     * Add email for authenticated user ({@code POST /user/emails}).
     *
     * @param payload the request body
     * @return the items
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubEmail> addEmailForAuthenticatedUser(final GitHubUpdateEmailsPayload payload) throws IOException {
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_EMAILS_FOR_AUTHENTICATED_USER), payload), EMAIL_LIST_TYPE);
    }

    /**
     * Add email for authenticated user ({@code POST /user/emails}).
     *
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubEmail> addEmailForAuthenticatedUser() throws IOException {
        return caller.fetch(post(LIST_EMAILS_FOR_AUTHENTICATED_USER), EMAIL_LIST_TYPE);
    }

    /**
     * Delete email for authenticated user ({@code DELETE /user/emails}).
     *
     * @param payload the request body
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteEmailForAuthenticatedUser(final GitHubUpdateEmailsPayload payload) throws IOException {
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(delete(LIST_EMAILS_FOR_AUTHENTICATED_USER), payload));
    }

    /**
     * Delete email for authenticated user ({@code DELETE /user/emails}).
     *
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteEmailForAuthenticatedUser() throws IOException {
        caller.send(delete(LIST_EMAILS_FOR_AUTHENTICATED_USER));
    }

    /**
     * List public emails for authenticated user ({@code GET /user/public_emails}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEmail> listPublicEmailsForAuthenticatedUser() throws IOException {
        return listPublicEmailsForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List public emails for authenticated user ({@code GET /user/public_emails}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEmail> listPublicEmailsForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, "request");
        return list(LIST_PUBLIC_EMAILS_FOR_AUTHENTICATED_USE, Map.of(), request, EMAIL_SPEC);
    }
}
