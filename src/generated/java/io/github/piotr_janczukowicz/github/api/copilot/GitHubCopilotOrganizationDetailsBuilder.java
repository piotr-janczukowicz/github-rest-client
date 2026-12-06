package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubCopilotOrganizationDetailsBuilder {

    private GitHubCopilotOrganizationSeatBreakdown seatBreakdown;
    private GitHubCopilotOrganizationPublicCodeSuggestions publicCodeSuggestions;
    private GitHubCopilotOrganizationFeatureSetting ideChat;
    private GitHubCopilotOrganizationFeatureSetting platformChat;
    private GitHubCopilotOrganizationFeatureSetting cli;
    private GitHubCopilotOrganizationSeatManagementSetting seatManagementSetting;
    private GitHubCopilotOrganizationPlanType planType;
    private Map<String, Object> additionalProperties;

    private GitHubCopilotOrganizationDetailsBuilder() {}

    public static GitHubCopilotOrganizationDetailsBuilder builder() {
        return new GitHubCopilotOrganizationDetailsBuilder();
    }

    public static GitHubCopilotOrganizationDetailsBuilder builder(final GitHubCopilotOrganizationDetails from) {
        return new GitHubCopilotOrganizationDetailsBuilder()
                .seatBreakdown(from.seatBreakdown())
                .publicCodeSuggestions(from.publicCodeSuggestions())
                .ideChat(from.ideChat())
                .platformChat(from.platformChat())
                .cli(from.cli())
                .seatManagementSetting(from.seatManagementSetting())
                .planType(from.planType())
                .additionalProperties(from.additionalProperties());
    }

    public GitHubCopilotOrganizationDetailsBuilder seatBreakdown(final GitHubCopilotOrganizationSeatBreakdown seatBreakdown) {
        this.seatBreakdown = seatBreakdown;
        return this;
    }

    public GitHubCopilotOrganizationDetailsBuilder publicCodeSuggestions(final GitHubCopilotOrganizationPublicCodeSuggestions publicCodeSuggestions) {
        this.publicCodeSuggestions = publicCodeSuggestions;
        return this;
    }

    public GitHubCopilotOrganizationDetailsBuilder ideChat(final GitHubCopilotOrganizationFeatureSetting ideChat) {
        this.ideChat = ideChat;
        return this;
    }

    public GitHubCopilotOrganizationDetailsBuilder platformChat(final GitHubCopilotOrganizationFeatureSetting platformChat) {
        this.platformChat = platformChat;
        return this;
    }

    public GitHubCopilotOrganizationDetailsBuilder cli(final GitHubCopilotOrganizationFeatureSetting cli) {
        this.cli = cli;
        return this;
    }

    public GitHubCopilotOrganizationDetailsBuilder seatManagementSetting(final GitHubCopilotOrganizationSeatManagementSetting seatManagementSetting) {
        this.seatManagementSetting = seatManagementSetting;
        return this;
    }

    public GitHubCopilotOrganizationDetailsBuilder planType(final GitHubCopilotOrganizationPlanType planType) {
        this.planType = planType;
        return this;
    }

    public GitHubCopilotOrganizationDetailsBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public GitHubCopilotOrganizationDetails build() {
        return new GitHubCopilotOrganizationDetails(seatBreakdown, publicCodeSuggestions, ideChat, platformChat, cli, seatManagementSetting, planType, additionalProperties);
    }
}
