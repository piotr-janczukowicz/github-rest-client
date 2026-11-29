package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorization;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubAppsOauthApplicationsApi extends GitHubResourceApi {
    private static final String PARAM_CLIENTID = "clientId";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate DELETE_AUTHORIZATION = PathTemplate.of("/applications/{client_id}/grant");
    private static final PathTemplate CHECK_TOKEN = PathTemplate.of("/applications/{client_id}/token");

    public GitHubAppsOauthApplicationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Delete authorization ({@code DELETE /applications/{client_id}/grant}).
     *
     * @param clientId the client_id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code clientId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteAuthorization(final String clientId, final GitHubDeleteAuthorizationPayload payload)
            throws IOException {
        requireNotBlank(clientId, PARAM_CLIENTID);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(delete(DELETE_AUTHORIZATION, clientId), payload));
    }

    /**
     * Check token ({@code POST /applications/{client_id}/token}).
     *
     * @param clientId the client_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code clientId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubAuthorization checkToken(final String clientId, final GitHubCheckTokenPayload payload)
            throws IOException {
        requireNotBlank(clientId, PARAM_CLIENTID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(CHECK_TOKEN, clientId), payload), GitHubAuthorization.class);
    }

    /**
     * Reset token ({@code PATCH /applications/{client_id}/token}).
     *
     * @param clientId the client_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code clientId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubAuthorization resetToken(final String clientId, final GitHubResetTokenPayload payload)
            throws IOException {
        requireNotBlank(clientId, PARAM_CLIENTID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(CHECK_TOKEN, clientId), payload), GitHubAuthorization.class);
    }

    /**
     * Delete token ({@code DELETE /applications/{client_id}/token}).
     *
     * @param clientId the client_id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code clientId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteToken(final String clientId, final GitHubDeleteTokenPayload payload) throws IOException {
        requireNotBlank(clientId, PARAM_CLIENTID);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(delete(CHECK_TOKEN, clientId), payload));
    }
}
