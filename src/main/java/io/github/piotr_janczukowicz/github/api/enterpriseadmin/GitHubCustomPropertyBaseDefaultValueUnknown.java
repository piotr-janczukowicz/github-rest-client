package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.List;

public record GitHubCustomPropertyBaseDefaultValueUnknown(
        @JsonValue Object value) implements GitHubCustomPropertyBaseDefaultValue {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubCustomPropertyBaseDefaultValueUnknown {
        requireNonNull(value, "value");
    }

    @Override
    public List<String> values() {
        return List.of();
    }
}
