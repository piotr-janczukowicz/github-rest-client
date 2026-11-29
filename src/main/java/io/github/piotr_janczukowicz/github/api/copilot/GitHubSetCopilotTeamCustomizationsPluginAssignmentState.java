package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubSetCopilotTeamCustomizationsPluginAssignmentState {
    DEFAULT_ENABLED("defaultEnabled");

    private static final EnumUtils.ValueIndex<GitHubSetCopilotTeamCustomizationsPluginAssignmentState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubSetCopilotTeamCustomizationsPluginAssignmentState.class,
                    GitHubSetCopilotTeamCustomizationsPluginAssignmentState::value);

    private final String value;

    GitHubSetCopilotTeamCustomizationsPluginAssignmentState(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitHubSetCopilotTeamCustomizationsPluginAssignmentState of(final String value) {
        return VALUE_INDEX.require(value, "set copilot team customizations plugin assignment state");
    }
}
