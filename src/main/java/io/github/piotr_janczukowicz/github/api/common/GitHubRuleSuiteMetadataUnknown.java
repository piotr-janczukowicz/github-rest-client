package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@JsonTypeName("unrecognized")
public record GitHubRuleSuiteMetadataUnknown(@JsonAnyGetter Map<String, Object> properties)
        implements GitHubRuleSuiteMetadata {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubRuleSuiteMetadataUnknown {
        requireNonNull(properties, "properties");
        properties = MapUtils.copyWithNullValues(properties);
    }
}
