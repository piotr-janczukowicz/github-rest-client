package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

public final class GitHubCopilotCustomAgentsApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final PathTemplate GET_COPILOT_CUSTOM_AGENTS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/copilot/custom-agents");
    private static final PathTemplate GET_COPILOT_CUSTOM_AGENTS_SOURCE_FOR_ENT =
            PathTemplate.of("/enterprises/{enterprise}/copilot/custom-agents/source");
    private static final GitHubListSpec<GitHubCopilotCustomAgent>
            GET_COPILOT_CUSTOM_AGENTS_FOR_ENTERPRISE_RESPONSE_SPEC = GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubGetCopilotCustomAgentsForEnterpriseResponse.class,
                    GitHubGetCopilotCustomAgentsForEnterpriseResponse::customAgents,
                    null);

    public GitHubCopilotCustomAgentsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get copilot custom agents for enterprise ({@code GET /enterprises/{enterprise}/copilot/custom-agents}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubCopilotCustomAgent> getCopilotCustomAgentsForEnterprise(final String enterprise)
            throws IOException {
        return getCopilotCustomAgentsForEnterprise(enterprise, GitHubPageRequest.byPage());
    }

    /**
     * Get copilot custom agents for enterprise ({@code GET /enterprises/{enterprise}/copilot/custom-agents}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubCopilotCustomAgent> getCopilotCustomAgentsForEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        requireFlavor("copilot/get-copilot-custom-agents-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, "request");
        return list(
                GET_COPILOT_CUSTOM_AGENTS_FOR_ENTERPRISE,
                Map.of(),
                request,
                GET_COPILOT_CUSTOM_AGENTS_FOR_ENTERPRISE_RESPONSE_SPEC,
                enterprise);
    }

    /**
     * Get copilot custom agents source for enterprise ({@code GET
     * /enterprises/{enterprise}/copilot/custom-agents/source}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetCopilotCustomAgentsSourceForEnterpriseResponse getCopilotCustomAgentsSourceForEnterprise(
            final String enterprise) throws IOException {
        requireFlavor("copilot/get-copilot-custom-agents-source-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_COPILOT_CUSTOM_AGENTS_SOURCE_FOR_ENT, enterprise),
                GitHubGetCopilotCustomAgentsSourceForEnterpriseResponse.class);
    }

    /**
     * Set copilot custom agents source for enterprise ({@code PUT
     * /enterprises/{enterprise}/copilot/custom-agents/source}).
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
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse setCopilotCustomAgentsSourceForEnterprise(
            final String enterprise, final GitHubSetCopilotCustomAgentsSourceForEnterprisePayload payload)
            throws IOException {
        requireFlavor("copilot/set-copilot-custom-agents-source-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_COPILOT_CUSTOM_AGENTS_SOURCE_FOR_ENT, enterprise), payload),
                GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse.class);
    }

    /**
     * Delete copilot custom agents source for enterprise ({@code DELETE
     * /enterprises/{enterprise}/copilot/custom-agents/source}).
     *
     * @param enterprise the enterprise
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void deleteCopilotCustomAgentsSourceForEnterprise(final String enterprise) throws IOException {
        requireFlavor("copilot/delete-copilot-custom-agents-source-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(delete(GET_COPILOT_CUSTOM_AGENTS_SOURCE_FOR_ENT, enterprise));
    }
}
