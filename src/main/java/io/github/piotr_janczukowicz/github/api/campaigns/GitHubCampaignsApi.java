package io.github.piotr_janczukowicz.github.api.campaigns;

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
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitHubCampaignsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final PathTemplate LIST_ORG_CAMPAIGNS = PathTemplate.of("/orgs/{org}/campaigns");
    private static final PathTemplate GET_CAMPAIGN_SUMMARY = PathTemplate.of("/orgs/{org}/campaigns/{campaign_number}");
    private static final JsonType<List<GitHubCampaignSummary>> CAMPAIGN_SUMMARY_LIST_TYPE =
            JsonTypes.listOf(GitHubCampaignSummary.class);
    private static final GitHubListSpec<GitHubCampaignSummary> CAMPAIGN_SUMMARY_SPEC =
            GitHubListSpec.pages(CAMPAIGN_SUMMARY_LIST_TYPE);

    public GitHubCampaignsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List org campaigns ({@code GET /orgs/{org}/campaigns}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCampaignSummary> listOrgCampaigns(final String org) throws IOException {
        return listOrgCampaigns(org, GitHubListOrgCampaignsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List org campaigns ({@code GET /orgs/{org}/campaigns}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCampaignSummary> listOrgCampaigns(final String org, final GitHubPageRequest request)
            throws IOException {
        return listOrgCampaigns(org, GitHubListOrgCampaignsFilter.empty(), request);
    }

    /**
     * List org campaigns ({@code GET /orgs/{org}/campaigns}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCampaignSummary> listOrgCampaigns(
            final String org, final GitHubListOrgCampaignsFilter filter) throws IOException {
        return listOrgCampaigns(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List org campaigns ({@code GET /orgs/{org}/campaigns}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCampaignSummary> listOrgCampaigns(
            final String org, final GitHubListOrgCampaignsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("campaigns/list-org-campaigns", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_ORG_CAMPAIGNS, filter.toQueryParameters(), request, CAMPAIGN_SUMMARY_SPEC, org);
    }

    /**
     * Create campaign ({@code POST /orgs/{org}/campaigns}).
     *
     * @param org the org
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
    public GitHubCampaignSummary createCampaign(final String org, final GitHubCreateCampaignPayload payload)
            throws IOException {
        requireFlavor("campaigns/create-campaign", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_ORG_CAMPAIGNS, org), payload), GitHubCampaignSummary.class);
    }

    /**
     * Get campaign summary ({@code GET /orgs/{org}/campaigns/{campaign_number}}).
     *
     * @param org the org
     * @param campaignNumber the campaign number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCampaignSummary> getCampaignSummary(final String org, final long campaignNumber)
            throws IOException {
        requireFlavor("campaigns/get-campaign-summary", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_CAMPAIGN_SUMMARY, org, campaignNumber), GitHubCampaignSummary.class);
    }

    /**
     * Update campaign ({@code PATCH /orgs/{org}/campaigns/{campaign_number}}).
     *
     * @param org the org
     * @param campaignNumber the campaign number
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
    public GitHubCampaignSummary updateCampaign(
            final String org, final long campaignNumber, final GitHubUpdateCampaignPayload payload) throws IOException {
        requireFlavor("campaigns/update-campaign", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_CAMPAIGN_SUMMARY, org, campaignNumber), payload), GitHubCampaignSummary.class);
    }

    /**
     * Delete campaign ({@code DELETE /orgs/{org}/campaigns/{campaign_number}}).
     *
     * @param org the org
     * @param campaignNumber the campaign number
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteCampaign(final String org, final long campaignNumber) throws IOException {
        requireFlavor("campaigns/delete-campaign", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_CAMPAIGN_SUMMARY, org, campaignNumber));
    }
}
