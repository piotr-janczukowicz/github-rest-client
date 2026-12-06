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

public final class GitHubEnterpriseAdminLdapApi extends GitHubResourceApi {
    private static final PathTemplate UPDATE_LDAP_MAPPING_FOR_TEAM =
            PathTemplate.of("/admin/ldap/teams/{team_id}/mapping");
    private static final PathTemplate SYNC_LDAP_MAPPING_FOR_TEAM = PathTemplate.of("/admin/ldap/teams/{team_id}/sync");
    private static final PathTemplate UPDATE_LDAP_MAPPING_FOR_USER =
            PathTemplate.of("/admin/ldap/users/{username}/mapping");
    private static final PathTemplate SYNC_LDAP_MAPPING_FOR_USER = PathTemplate.of("/admin/ldap/users/{username}/sync");

    public GitHubEnterpriseAdminLdapApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Update ldap mapping for team ({@code PATCH /admin/ldap/teams/{team_id}/mapping}).
     *
     * @param teamId the team id
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubLdapMappingTeam updateLdapMappingForTeam(
            final long teamId, final GitHubUpdateLdapMappingForTeamPayload payload) throws IOException {
        requireFlavor("enterprise-admin/update-ldap-mapping-for-team", GitHubFlavor.GHES);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(UPDATE_LDAP_MAPPING_FOR_TEAM, teamId), payload), GitHubLdapMappingTeam.class);
    }

    /**
     * Sync ldap mapping for team ({@code POST /admin/ldap/teams/{team_id}/sync}).
     *
     * @param teamId the team id
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubSyncLdapMappingForTeam syncLdapMappingForTeam(final long teamId) throws IOException {
        requireFlavor("enterprise-admin/sync-ldap-mapping-for-team", GitHubFlavor.GHES);
        return caller.fetch(post(SYNC_LDAP_MAPPING_FOR_TEAM, teamId), GitHubSyncLdapMappingForTeam.class);
    }

    /**
     * Update ldap mapping for user ({@code PATCH /admin/ldap/users/{username}/mapping}).
     *
     * @param username the username
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubLdapMappingUser updateLdapMappingForUser(
            final String username, final GitHubUpdateLdapMappingForUserPayload payload) throws IOException {
        requireFlavor("enterprise-admin/update-ldap-mapping-for-user", GitHubFlavor.GHES);
        requireNotBlank(username, "username");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(UPDATE_LDAP_MAPPING_FOR_USER, username), payload), GitHubLdapMappingUser.class);
    }

    /**
     * Sync ldap mapping for user ({@code POST /admin/ldap/users/{username}/sync}).
     *
     * @param username the username
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubSyncLdapMappingForUser syncLdapMappingForUser(final String username) throws IOException {
        requireFlavor("enterprise-admin/sync-ldap-mapping-for-user", GitHubFlavor.GHES);
        requireNotBlank(username, "username");
        return caller.fetch(post(SYNC_LDAP_MAPPING_FOR_USER, username), GitHubSyncLdapMappingForUser.class);
    }
}
