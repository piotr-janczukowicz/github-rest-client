package io.github.piotr_janczukowicz.github.api.announcementbanners;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubAnnouncement;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubAnnouncementBannersOrganizationsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final PathTemplate GET_ANNOUNCEMENT_BANNER_FOR_ORG = PathTemplate.of("/orgs/{org}/announcement");

    public GitHubAnnouncementBannersOrganizationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get announcement banner for org ({@code GET /orgs/{org}/announcement}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubAnnouncementBanner getAnnouncementBannerForOrg(final String org) throws IOException {
        requireFlavor("announcement-banners/get-announcement-banner-for-org", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_ANNOUNCEMENT_BANNER_FOR_ORG, org), GitHubAnnouncementBanner.class);
    }

    /**
     * Set announcement banner for org ({@code PATCH /orgs/{org}/announcement}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubAnnouncementBanner setAnnouncementBannerForOrg(final String org, final GitHubAnnouncement payload)
            throws IOException {
        requireFlavor("announcement-banners/set-announcement-banner-for-org", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_ANNOUNCEMENT_BANNER_FOR_ORG, org), payload), GitHubAnnouncementBanner.class);
    }

    /**
     * Remove announcement banner for org ({@code DELETE /orgs/{org}/announcement}).
     *
     * @param org the org
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void removeAnnouncementBannerForOrg(final String org) throws IOException {
        requireFlavor("announcement-banners/remove-announcement-banner-for-org", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_ANNOUNCEMENT_BANNER_FOR_ORG, org));
    }
}
