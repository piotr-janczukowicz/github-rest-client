package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorization;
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
import java.util.Optional;

@Deprecated
public final class GitHubOauthAuthorizationsApi extends GitHubResourceApi {
    private static final String SINCE_2020_02_14 = "2020-02-14";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate LIST_GRANTS = PathTemplate.of("/applications/grants");
    private static final PathTemplate GET_GRANT = PathTemplate.of("/applications/grants/{grant_id}");
    private static final PathTemplate LIST_AUTHORIZATIONS = PathTemplate.of("/authorizations");
    private static final PathTemplate GET_OR_CREATE_AUTHORIZATION_FOR_APP =
            PathTemplate.of("/authorizations/clients/{client_id}");
    private static final PathTemplate GET_OR_CREATE_AUTHORIZATION_FOR_APP_AND =
            PathTemplate.of("/authorizations/clients/{client_id}/{fingerprint}");
    private static final PathTemplate GET_AUTHORIZATION = PathTemplate.of("/authorizations/{authorization_id}");
    private static final JsonType<List<GitHubApplicationGrant>> APPLICATION_GRANT_LIST_TYPE =
            JsonTypes.listOf(GitHubApplicationGrant.class);
    private static final JsonType<List<GitHubAuthorization>> AUTHORIZATION_LIST_TYPE =
            JsonTypes.listOf(GitHubAuthorization.class);
    private static final GitHubListSpec<GitHubApplicationGrant> APPLICATION_GRANT_SPEC =
            GitHubListSpec.pages(APPLICATION_GRANT_LIST_TYPE);
    private static final GitHubListSpec<GitHubAuthorization> AUTHORIZATION_SPEC =
            GitHubListSpec.pages(AUTHORIZATION_LIST_TYPE);

    public GitHubOauthAuthorizationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List grants ({@code GET /applications/grants}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubPage<GitHubApplicationGrant> listGrants() throws IOException {
        return listGrants(GitHubListGrantsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List grants ({@code GET /applications/grants}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubPage<GitHubApplicationGrant> listGrants(final GitHubPageRequest request) throws IOException {
        return listGrants(GitHubListGrantsFilter.empty(), request);
    }

    /**
     * List grants ({@code GET /applications/grants}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubPage<GitHubApplicationGrant> listGrants(final GitHubListGrantsFilter filter) throws IOException {
        return listGrants(filter, GitHubPageRequest.byPage());
    }

    /**
     * List grants ({@code GET /applications/grants}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubPage<GitHubApplicationGrant> listGrants(
            final GitHubListGrantsFilter filter, final GitHubPageRequest request) throws IOException {
        requireFlavor("oauth-authorizations/list-grants", GitHubFlavor.GHES);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_GRANTS, filter.toQueryParameters(), request, APPLICATION_GRANT_SPEC);
    }

    /**
     * Get grant ({@code GET /applications/grants/{grant_id}}).
     *
     * @param grantId the grant id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public Optional<GitHubApplicationGrant> getGrant(final long grantId) throws IOException {
        requireFlavor("oauth-authorizations/get-grant", GitHubFlavor.GHES);
        return caller.find(get(GET_GRANT, grantId), GitHubApplicationGrant.class);
    }

    /**
     * Delete grant ({@code DELETE /applications/grants/{grant_id}}).
     *
     * @param grantId the grant id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public void deleteGrant(final long grantId) throws IOException {
        requireFlavor("oauth-authorizations/delete-grant", GitHubFlavor.GHES);
        caller.send(delete(GET_GRANT, grantId));
    }

    /**
     * List authorizations ({@code GET /authorizations}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubPage<GitHubAuthorization> listAuthorizations() throws IOException {
        return listAuthorizations(GitHubListAuthorizationsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List authorizations ({@code GET /authorizations}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubPage<GitHubAuthorization> listAuthorizations(final GitHubPageRequest request) throws IOException {
        return listAuthorizations(GitHubListAuthorizationsFilter.empty(), request);
    }

    /**
     * List authorizations ({@code GET /authorizations}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubPage<GitHubAuthorization> listAuthorizations(final GitHubListAuthorizationsFilter filter)
            throws IOException {
        return listAuthorizations(filter, GitHubPageRequest.byPage());
    }

    /**
     * List authorizations ({@code GET /authorizations}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubPage<GitHubAuthorization> listAuthorizations(
            final GitHubListAuthorizationsFilter filter, final GitHubPageRequest request) throws IOException {
        requireFlavor("oauth-authorizations/list-authorizations", GitHubFlavor.GHES);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_AUTHORIZATIONS, filter.toQueryParameters(), request, AUTHORIZATION_SPEC);
    }

    /**
     * Create authorization ({@code POST /authorizations}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubAuthorization createAuthorization(final GitHubCreateAuthorizationPayload payload) throws IOException {
        requireFlavor("oauth-authorizations/create-authorization", GitHubFlavor.GHES);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_AUTHORIZATIONS), payload), GitHubAuthorization.class);
    }

    /**
     * Create authorization ({@code POST /authorizations}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubAuthorization createAuthorization() throws IOException {
        requireFlavor("oauth-authorizations/create-authorization", GitHubFlavor.GHES);
        return caller.fetch(post(LIST_AUTHORIZATIONS), GitHubAuthorization.class);
    }

    /**
     * Get or create authorization for app ({@code PUT /authorizations/clients/{client_id}}).
     *
     * @param clientId the client id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code clientId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubAuthorization getOrCreateAuthorizationForApp(
            final String clientId, final GitHubGetOrCreateAuthorizationForAppPayload payload) throws IOException {
        requireFlavor("oauth-authorizations/get-or-create-authorization-for-app", GitHubFlavor.GHES);
        requireNotBlank(clientId, "clientId");
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_OR_CREATE_AUTHORIZATION_FOR_APP, clientId), payload), GitHubAuthorization.class);
    }

    /**
     * Get or create authorization for app and fingerprint ({@code PUT
     * /authorizations/clients/{client_id}/{fingerprint}}).
     *
     * @param clientId the client id
     * @param fingerprint the fingerprint
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code clientId} or {@code fingerprint} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubAuthorization getOrCreateAuthorizationForAppAndFingerprint(
            final String clientId,
            final String fingerprint,
            final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload payload)
            throws IOException {
        requireFlavor("oauth-authorizations/get-or-create-authorization-for-app-and-fingerprint", GitHubFlavor.GHES);
        requireNotBlank(clientId, "clientId");
        requireNotBlank(fingerprint, "fingerprint");
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_OR_CREATE_AUTHORIZATION_FOR_APP_AND, clientId, fingerprint), payload),
                GitHubAuthorization.class);
    }

    /**
     * Get authorization ({@code GET /authorizations/{authorization_id}}).
     *
     * @param authorizationId the authorization id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public Optional<GitHubAuthorization> getAuthorization(final long authorizationId) throws IOException {
        requireFlavor("oauth-authorizations/get-authorization", GitHubFlavor.GHES);
        return caller.find(get(GET_AUTHORIZATION, authorizationId), GitHubAuthorization.class);
    }

    /**
     * Update authorization ({@code PATCH /authorizations/{authorization_id}}).
     *
     * @param authorizationId the authorization id
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubAuthorization updateAuthorization(
            final long authorizationId, final GitHubUpdateAuthorizationPayload payload) throws IOException {
        requireFlavor("oauth-authorizations/update-authorization", GitHubFlavor.GHES);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_AUTHORIZATION, authorizationId), payload), GitHubAuthorization.class);
    }

    /**
     * Update authorization ({@code PATCH /authorizations/{authorization_id}}).
     *
     * @param authorizationId the authorization id
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public GitHubAuthorization updateAuthorization(final long authorizationId) throws IOException {
        requireFlavor("oauth-authorizations/update-authorization", GitHubFlavor.GHES);
        return caller.fetch(patch(GET_AUTHORIZATION, authorizationId), GitHubAuthorization.class);
    }

    /**
     * Delete authorization ({@code DELETE /authorizations/{authorization_id}}).
     *
     * @param authorizationId the authorization id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHES)
    @Deprecated(since = SINCE_2020_02_14)
    public void deleteAuthorization(final long authorizationId) throws IOException {
        requireFlavor("oauth-authorizations/delete-authorization", GitHubFlavor.GHES);
        caller.send(delete(GET_AUTHORIZATION, authorizationId));
    }
}
