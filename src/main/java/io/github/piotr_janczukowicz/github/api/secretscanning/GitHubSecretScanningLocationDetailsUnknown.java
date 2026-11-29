package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@JsonTypeName("unrecognized")
public record GitHubSecretScanningLocationDetailsUnknown(
        @JsonAnyGetter Map<String, Object> properties) implements GitHubSecretScanningLocationDetails {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubSecretScanningLocationDetailsUnknown {
        requireNonNull(properties, "properties");
        properties = MapUtils.copyWithNullValues(properties);
    }
}
