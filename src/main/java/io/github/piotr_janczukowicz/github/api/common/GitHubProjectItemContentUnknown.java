package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.Map;

@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@JsonTypeName("unrecognized")
public record GitHubProjectItemContentUnknown(@JsonAnyGetter Map<String, Object> properties)
        implements GitHubProjectItemContent {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubProjectItemContentUnknown {
        requireNonNull(properties, "properties");
    }

    /**
     * Describes the branch by the keys of its properties, with no value, so that logging it does not write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "GitHubProjectItemContentUnknown[propertyKeys=" + properties.keySet() + "]";
    }
}
