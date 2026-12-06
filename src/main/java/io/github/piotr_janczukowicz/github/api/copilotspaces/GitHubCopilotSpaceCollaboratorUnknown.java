package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.Map;

@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubCopilotSpaceCollaboratorUnknown(
        @JsonAnyGetter Map<String, Object> properties) implements GitHubCopilotSpaceCollaborator {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubCopilotSpaceCollaboratorUnknown {
        requireNonNull(properties, "properties");
    }

    /**
     * Describes the branch by the keys of its properties, with no value, so that logging it does not write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "GitHubCopilotSpaceCollaboratorUnknown[propertyKeys=" + properties.keySet() + "]";
    }
}
