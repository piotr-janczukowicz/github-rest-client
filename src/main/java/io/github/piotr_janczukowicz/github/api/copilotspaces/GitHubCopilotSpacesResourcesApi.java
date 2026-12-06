package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubCopilotSpacesResourcesApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_RESOURCES_FOR_ORG =
            PathTemplate.of("/orgs/{org}/copilot-spaces/{space_number}/resources");
    private static final PathTemplate GET_RESOURCE_FOR_ORG =
            PathTemplate.of("/orgs/{org}/copilot-spaces/{space_number}/resources/{space_resource_id}");
    private static final PathTemplate LIST_RESOURCES_FOR_USER =
            PathTemplate.of("/users/{username}/copilot-spaces/{space_number}/resources");
    private static final PathTemplate GET_RESOURCE_FOR_USER =
            PathTemplate.of("/users/{username}/copilot-spaces/{space_number}/resources/{space_resource_id}");

    public GitHubCopilotSpacesResourcesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List resources for org ({@code GET /orgs/{org}/copilot-spaces/{space_number}/resources}).
     *
     * @param org the org
     * @param spaceNumber the space number
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotSpaceResourcesPage listResourcesForOrg(final String org, final long spaceNumber)
            throws IOException {
        requireFlavor("copilot-spaces/list-resources-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(LIST_RESOURCES_FOR_ORG, org, spaceNumber), GitHubCopilotSpaceResourcesPage.class);
    }

    /**
     * Create resource for org ({@code POST /orgs/{org}/copilot-spaces/{space_number}/resources}).
     *
     * @param org the org
     * @param spaceNumber the space number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotSpaceResource createResourceForOrg(
            final String org, final long spaceNumber, final GitHubCreateResourcePayload payload) throws IOException {
        requireFlavor("copilot-spaces/create-resource-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_RESOURCES_FOR_ORG, org, spaceNumber), payload), GitHubCopilotSpaceResource.class);
    }

    /**
     * Get resource for org ({@code GET /orgs/{org}/copilot-spaces/{space_number}/resources/{space_resource_id}}).
     *
     * @param org the org
     * @param spaceNumber the space number
     * @param spaceResourceId the space resource id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCopilotSpaceResource> getResourceForOrg(
            final String org, final long spaceNumber, final long spaceResourceId) throws IOException {
        requireFlavor("copilot-spaces/get-resource-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.find(
                get(GET_RESOURCE_FOR_ORG, org, spaceNumber, spaceResourceId), GitHubCopilotSpaceResource.class);
    }

    /**
     * Update resource for org ({@code PUT /orgs/{org}/copilot-spaces/{space_number}/resources/{space_resource_id}}).
     *
     * @param org the org
     * @param spaceNumber the space number
     * @param spaceResourceId the space resource id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotSpaceResource updateResourceForOrg(
            final String org,
            final long spaceNumber,
            final long spaceResourceId,
            final GitHubUpdateResourcePayload payload)
            throws IOException {
        requireFlavor("copilot-spaces/update-resource-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_RESOURCE_FOR_ORG, org, spaceNumber, spaceResourceId), payload),
                GitHubCopilotSpaceResource.class);
    }

    /**
     * Delete resource for org ({@code DELETE /orgs/{org}/copilot-spaces/{space_number}/resources/{space_resource_id}}).
     *
     * @param org the org
     * @param spaceNumber the space number
     * @param spaceResourceId the space resource id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteResourceForOrg(final String org, final long spaceNumber, final long spaceResourceId)
            throws IOException {
        requireFlavor("copilot-spaces/delete-resource-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_RESOURCE_FOR_ORG, org, spaceNumber, spaceResourceId));
    }

    /**
     * List resources for user ({@code GET /users/{username}/copilot-spaces/{space_number}/resources}).
     *
     * @param username the username
     * @param spaceNumber the space number
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotSpaceResourcesPage listResourcesForUser(final String username, final long spaceNumber)
            throws IOException {
        requireFlavor("copilot-spaces/list-resources-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.fetch(get(LIST_RESOURCES_FOR_USER, username, spaceNumber), GitHubCopilotSpaceResourcesPage.class);
    }

    /**
     * Create resource for user ({@code POST /users/{username}/copilot-spaces/{space_number}/resources}).
     *
     * @param username the username
     * @param spaceNumber the space number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotSpaceResource createResourceForUser(
            final String username, final long spaceNumber, final GitHubCreateResourcePayload payload)
            throws IOException {
        requireFlavor("copilot-spaces/create-resource-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_RESOURCES_FOR_USER, username, spaceNumber), payload),
                GitHubCopilotSpaceResource.class);
    }

    /**
     * Get resource for user ({@code GET
     * /users/{username}/copilot-spaces/{space_number}/resources/{space_resource_id}}).
     *
     * @param username the username
     * @param spaceNumber the space number
     * @param spaceResourceId the space resource id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCopilotSpaceResource> getResourceForUser(
            final String username, final long spaceNumber, final long spaceResourceId) throws IOException {
        requireFlavor("copilot-spaces/get-resource-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.find(
                get(GET_RESOURCE_FOR_USER, username, spaceNumber, spaceResourceId), GitHubCopilotSpaceResource.class);
    }

    /**
     * Update resource for user ({@code PUT
     * /users/{username}/copilot-spaces/{space_number}/resources/{space_resource_id}}).
     *
     * @param username the username
     * @param spaceNumber the space number
     * @param spaceResourceId the space resource id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotSpaceResource updateResourceForUser(
            final String username,
            final long spaceNumber,
            final long spaceResourceId,
            final GitHubUpdateResourcePayload payload)
            throws IOException {
        requireFlavor("copilot-spaces/update-resource-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_RESOURCE_FOR_USER, username, spaceNumber, spaceResourceId), payload),
                GitHubCopilotSpaceResource.class);
    }

    /**
     * Delete resource for user ({@code DELETE
     * /users/{username}/copilot-spaces/{space_number}/resources/{space_resource_id}}).
     *
     * @param username the username
     * @param spaceNumber the space number
     * @param spaceResourceId the space resource id
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteResourceForUser(final String username, final long spaceNumber, final long spaceResourceId)
            throws IOException {
        requireFlavor("copilot-spaces/delete-resource-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(GET_RESOURCE_FOR_USER, username, spaceNumber, spaceResourceId));
    }
}
