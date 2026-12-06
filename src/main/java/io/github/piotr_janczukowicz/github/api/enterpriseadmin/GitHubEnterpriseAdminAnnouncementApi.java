package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubAnnouncement;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubEnterpriseAdminAnnouncementApi extends GitHubResourceApi {
    private static final PathTemplate GET_ANNOUNCEMENT = PathTemplate.of("/enterprise/announcement");

    public GitHubEnterpriseAdminAnnouncementApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get announcement ({@code GET /enterprise/announcement}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubAnnouncement getAnnouncement() throws IOException {
        requireFlavor("enterprise-admin/get-announcement", GitHubFlavor.GHES);
        return caller.fetch(get(GET_ANNOUNCEMENT), GitHubAnnouncement.class);
    }

    /**
     * Set announcement ({@code PATCH /enterprise/announcement}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubAnnouncement setAnnouncement(final GitHubAnnouncement payload) throws IOException {
        requireFlavor("enterprise-admin/set-announcement", GitHubFlavor.GHES);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(GET_ANNOUNCEMENT), payload), GitHubAnnouncement.class);
    }

    /**
     * Remove announcement ({@code DELETE /enterprise/announcement}).
     *
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void removeAnnouncement() throws IOException {
        requireFlavor("enterprise-admin/remove-announcement", GitHubFlavor.GHES);
        caller.send(delete(GET_ANNOUNCEMENT));
    }
}
