package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState {
    DEFAULT_ENABLED("defaultEnabled"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState>
            VALUE_INDEX = EnumUtils.index(
                    GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState.class,
                    GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState::value);

    private final String value;

    GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
