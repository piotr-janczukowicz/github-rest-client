package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.Map;

@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubGetIssueArtifactResponseUnknown(
        @JsonAnyGetter Map<String, Object> properties) implements GitHubGetIssueArtifactResponse {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubGetIssueArtifactResponseUnknown {
        requireNonNull(properties, "properties");
    }

    /**
     * Describes the branch by the keys of its properties, with no value, so that logging it does not write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "GitHubGetIssueArtifactResponseUnknown[propertyKeys=" + properties.keySet() + "]";
    }
}
