package io.github.piotr_janczukowicz.github.api.agenttasks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.Map;

@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubListTasksForRepoTaskArtifactDataUnknown(
        @JsonAnyGetter Map<String, Object> properties) implements GitHubListTasksForRepoTaskArtifactData {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubListTasksForRepoTaskArtifactDataUnknown {
        requireNonNull(properties, "properties");
    }

    /**
     * Describes the branch by the keys of its properties, with no value, so that logging it does not write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "GitHubListTasksForRepoTaskArtifactDataUnknown[propertyKeys=" + properties.keySet() + "]";
    }
}
