package io.github.piotr_janczukowicz.github.api.campaigns;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubUpdateCampaignPayloadBuilder {

    private String name;
    private String description;
    private List<String> managers;
    private List<String> teamManagers;
    private Instant endsAt;
    private OptionalNull<String> contactLink;
    private GitHubCampaignState state;

    private GitHubUpdateCampaignPayloadBuilder() {}

    public static GitHubUpdateCampaignPayloadBuilder builder() {
        return new GitHubUpdateCampaignPayloadBuilder();
    }

    public static GitHubUpdateCampaignPayloadBuilder builder(final GitHubUpdateCampaignPayload from) {
        return new GitHubUpdateCampaignPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .managers(from.managers())
                .teamManagers(from.teamManagers())
                .endsAt(from.endsAt())
                .contactLink(from.contactLink())
                .state(from.state());
    }

    public GitHubUpdateCampaignPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateCampaignPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateCampaignPayloadBuilder managers(final List<String> managers) {
        this.managers = managers;
        return this;
    }

    public GitHubUpdateCampaignPayloadBuilder teamManagers(final List<String> teamManagers) {
        this.teamManagers = teamManagers;
        return this;
    }

    public GitHubUpdateCampaignPayloadBuilder endsAt(final Instant endsAt) {
        this.endsAt = endsAt;
        return this;
    }

    public GitHubUpdateCampaignPayloadBuilder contactLink(final OptionalNull<String> contactLink) {
        this.contactLink = contactLink;
        return this;
    }

    public GitHubUpdateCampaignPayloadBuilder state(final GitHubCampaignState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateCampaignPayload build() {
        return new GitHubUpdateCampaignPayload(name, description, managers, teamManagers, endsAt, contactLink, state);
    }
}
