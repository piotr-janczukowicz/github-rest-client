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

public final class GitHubAnnouncementBannersEnterprisesApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final PathTemplate GET_ANNOUNCEMENT_BANNER_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/announcement");

    public GitHubAnnouncementBannersEnterprisesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get announcement banner for enterprise ({@code GET /enterprises/{enterprise}/announcement}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubAnnouncementBanner getAnnouncementBannerForEnterprise(final String enterprise) throws IOException {
        requireFlavor("announcement-banners/get-announcement-banner-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(get(GET_ANNOUNCEMENT_BANNER_FOR_ENTERPRISE, enterprise), GitHubAnnouncementBanner.class);
    }

    /**
     * Set announcement banner for enterprise ({@code PATCH /enterprises/{enterprise}/announcement}).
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
    public GitHubAnnouncementBanner setAnnouncementBannerForEnterprise(
            final String enterprise, final GitHubAnnouncement payload) throws IOException {
        requireFlavor("announcement-banners/set-announcement-banner-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_ANNOUNCEMENT_BANNER_FOR_ENTERPRISE, enterprise), payload),
                GitHubAnnouncementBanner.class);
    }

    /**
     * Remove announcement banner for enterprise ({@code DELETE /enterprises/{enterprise}/announcement}).
     *
     * @param enterprise the enterprise
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void removeAnnouncementBannerForEnterprise(final String enterprise) throws IOException {
        requireFlavor("announcement-banners/remove-announcement-banner-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(delete(GET_ANNOUNCEMENT_BANNER_FOR_ENTERPRISE, enterprise));
    }
}
