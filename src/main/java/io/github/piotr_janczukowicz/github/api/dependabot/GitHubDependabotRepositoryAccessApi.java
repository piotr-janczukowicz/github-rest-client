package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Set;

public final class GitHubDependabotRepositoryAccessApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate REPOSITORY_ACCESS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/dependabot/repository-access");
    private static final PathTemplate SET_REPOSITORY_ACCESS_DEFAULT_LEVEL_FOR =
            PathTemplate.of("/enterprises/{enterprise}/dependabot/repository-access/default-level");
    private static final PathTemplate REPOSITORY_ACCESS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/dependabot/repository-access");
    private static final PathTemplate SET_REPOSITORY_ACCESS_DEFAULT_LEVEL =
            PathTemplate.of("/orgs/{org}/dependabot/repository-access/default-level");

    public GitHubDependabotRepositoryAccessApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Repository access for enterprise ({@code GET /enterprises/{enterprise}/dependabot/repository-access}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubDependabotRepositoryAccessDetails repositoryAccessForEnterprise(final String enterprise)
            throws IOException {
        return repositoryAccessForEnterprise(enterprise, GitHubPageRequest.none());
    }

    /**
     * Repository access for enterprise ({@code GET /enterprises/{enterprise}/dependabot/repository-access}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubDependabotRepositoryAccessDetails repositoryAccessForEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        requireFlavor("dependabot/repository-access-for-enterprise", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, "request");
        return caller.fetch(
                caller.pageParameters(
                        get(REPOSITORY_ACCESS_FOR_ENTERPRISE, enterprise), request, Set.of(GitHubPageRequestKind.PAGE)),
                GitHubDependabotRepositoryAccessDetails.class);
    }

    /**
     * Update repository access for enterprise ({@code PATCH /enterprises/{enterprise}/dependabot/repository-access}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void updateRepositoryAccessForEnterprise(
            final String enterprise, final GitHubUpdateRepositoryAccessPayload payload) throws IOException {
        requireFlavor("dependabot/update-repository-access-for-enterprise", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(REPOSITORY_ACCESS_FOR_ENTERPRISE, enterprise), payload));
    }

    /**
     * Set repository access default level for enterprise ({@code PUT
     * /enterprises/{enterprise}/dependabot/repository-access/default-level}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setRepositoryAccessDefaultLevelForEnterprise(
            final String enterprise, final GitHubSetRepositoryAccessDefaultLevelPayload payload) throws IOException {
        requireFlavor(
                "dependabot/set-repository-access-default-level-for-enterprise", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(SET_REPOSITORY_ACCESS_DEFAULT_LEVEL_FOR, enterprise), payload));
    }

    /**
     * Repository access for org ({@code GET /orgs/{org}/dependabot/repository-access}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubDependabotRepositoryAccessDetails repositoryAccessForOrg(final String org) throws IOException {
        return repositoryAccessForOrg(org, GitHubPageRequest.none());
    }

    /**
     * Repository access for org ({@code GET /orgs/{org}/dependabot/repository-access}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubDependabotRepositoryAccessDetails repositoryAccessForOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return caller.fetch(
                caller.pageParameters(get(REPOSITORY_ACCESS_FOR_ORG, org), request, Set.of(GitHubPageRequestKind.PAGE)),
                GitHubDependabotRepositoryAccessDetails.class);
    }

    /**
     * Update repository access for org ({@code PATCH /orgs/{org}/dependabot/repository-access}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void updateRepositoryAccessForOrg(final String org, final GitHubUpdateRepositoryAccessPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(REPOSITORY_ACCESS_FOR_ORG, org), payload));
    }

    /**
     * Set repository access default level ({@code PUT /orgs/{org}/dependabot/repository-access/default-level}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setRepositoryAccessDefaultLevel(
            final String org, final GitHubSetRepositoryAccessDefaultLevelPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(SET_REPOSITORY_ACCESS_DEFAULT_LEVEL, org), payload));
    }
}
