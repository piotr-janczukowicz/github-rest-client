package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubEnterpriseAdminCredentialAuthorizationsApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate GRANT_CREDENTIAL_AUTHORIZATIONS =
            PathTemplate.of("/enterprises/{enterprise}/credential-authorizations");
    private static final PathTemplate REVOKE_ALL_CREDENTIAL_AUTHORIZATIONS =
            PathTemplate.of("/enterprises/{enterprise}/credential-authorizations/revoke-all");
    private static final PathTemplate REVOKE_CREDENTIAL_TYPE_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/credential-authorizations/revoke-credential-type");
    private static final PathTemplate REVOKE_CREDENTIAL_AUTHORIZATIONS_FOR_USE =
            PathTemplate.of("/enterprises/{enterprise}/credential-authorizations/{username}/revoke");
    private static final PathTemplate REVOKE_CREDENTIAL_TYPE_FOR_USER =
            PathTemplate.of("/enterprises/{enterprise}/credential-authorizations/{username}/revoke-credential-type");

    public GitHubEnterpriseAdminCredentialAuthorizationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Grant credential authorizations ({@code POST /enterprises/{enterprise}/credential-authorizations}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGrantCredentialAuthorizationsResponse grantCredentialAuthorizations(
            final String enterprise, final GitHubGrantCredentialAuthorizationsPayload payload) throws IOException {
        requireFlavor("enterprise-admin/grant-credential-authorizations", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GRANT_CREDENTIAL_AUTHORIZATIONS, enterprise), payload),
                GitHubGrantCredentialAuthorizationsResponse.class);
    }

    /**
     * Revoke delegated credential authorizations ({@code DELETE /enterprises/{enterprise}/credential-authorizations}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRevokeDelegatedCredentialAuthorizationsResponse revokeDelegatedCredentialAuthorizations(
            final String enterprise) throws IOException {
        return revokeDelegatedCredentialAuthorizations(
                enterprise, GitHubRevokeDelegatedCredentialAuthorizationsFilter.empty());
    }

    /**
     * Revoke delegated credential authorizations ({@code DELETE /enterprises/{enterprise}/credential-authorizations}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRevokeDelegatedCredentialAuthorizationsResponse revokeDelegatedCredentialAuthorizations(
            final String enterprise, final GitHubRevokeDelegatedCredentialAuthorizationsFilter filter)
            throws IOException {
        requireFlavor("enterprise-admin/revoke-delegated-credential-authorizations", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, "filter");
        return caller.fetch(
                delete(GRANT_CREDENTIAL_AUTHORIZATIONS, enterprise).withQuery(filter.toQueryParameters()),
                GitHubRevokeDelegatedCredentialAuthorizationsResponse.class);
    }

    /**
     * Revoke all credential authorizations ({@code POST
     * /enterprises/{enterprise}/credential-authorizations/revoke-all}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRevokeAllCredentialAuthorizationsResponse revokeAllCredentialAuthorizations(
            final String enterprise, final GitHubRevokeAllCredentialAuthorizationsPayload payload) throws IOException {
        requireFlavor("enterprise-admin/revoke-all-credential-authorizations", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(REVOKE_ALL_CREDENTIAL_AUTHORIZATIONS, enterprise), payload),
                GitHubRevokeAllCredentialAuthorizationsResponse.class);
    }

    /**
     * Revoke all credential authorizations ({@code POST
     * /enterprises/{enterprise}/credential-authorizations/revoke-all}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRevokeAllCredentialAuthorizationsResponse revokeAllCredentialAuthorizations(final String enterprise)
            throws IOException {
        requireFlavor("enterprise-admin/revoke-all-credential-authorizations", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                post(REVOKE_ALL_CREDENTIAL_AUTHORIZATIONS, enterprise),
                GitHubRevokeAllCredentialAuthorizationsResponse.class);
    }

    /**
     * Revoke credential type for enterprise ({@code POST
     * /enterprises/{enterprise}/credential-authorizations/revoke-credential-type}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRevokeCredentialTypeForEnterpriseResponse revokeCredentialTypeForEnterprise(
            final String enterprise, final GitHubRevokeCredentialTypeForEnterprisePayload payload) throws IOException {
        requireFlavor("enterprise-admin/revoke-credential-type-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(REVOKE_CREDENTIAL_TYPE_FOR_ENTERPRISE, enterprise), payload),
                GitHubRevokeCredentialTypeForEnterpriseResponse.class);
    }

    /**
     * Revoke credential authorizations for user ({@code POST
     * /enterprises/{enterprise}/credential-authorizations/{username}/revoke}).
     *
     * @param enterprise the enterprise
     * @param username the username
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRevokeCredentialAuthorizationsForUserResponse revokeCredentialAuthorizationsForUser(
            final String enterprise,
            final String username,
            final GitHubRevokeCredentialAuthorizationsForUserPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/revoke-credential-authorizations-for-user", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(REVOKE_CREDENTIAL_AUTHORIZATIONS_FOR_USE, enterprise, username), payload),
                GitHubRevokeCredentialAuthorizationsForUserResponse.class);
    }

    /**
     * Revoke credential authorizations for user ({@code POST
     * /enterprises/{enterprise}/credential-authorizations/{username}/revoke}).
     *
     * @param enterprise the enterprise
     * @param username the username
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRevokeCredentialAuthorizationsForUserResponse revokeCredentialAuthorizationsForUser(
            final String enterprise, final String username) throws IOException {
        requireFlavor("enterprise-admin/revoke-credential-authorizations-for-user", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.fetch(
                post(REVOKE_CREDENTIAL_AUTHORIZATIONS_FOR_USE, enterprise, username),
                GitHubRevokeCredentialAuthorizationsForUserResponse.class);
    }

    /**
     * Revoke credential type for user ({@code POST
     * /enterprises/{enterprise}/credential-authorizations/{username}/revoke-credential-type}).
     *
     * @param enterprise the enterprise
     * @param username the username
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRevokeCredentialTypeForUserResponse revokeCredentialTypeForUser(
            final String enterprise, final String username, final GitHubRevokeCredentialTypeForUserPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/revoke-credential-type-for-user", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(REVOKE_CREDENTIAL_TYPE_FOR_USER, enterprise, username), payload),
                GitHubRevokeCredentialTypeForUserResponse.class);
    }
}
