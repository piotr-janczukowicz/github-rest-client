package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.List;
import java.util.Map;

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

    /**
     * Describes the value by the keys of a map or the type of any other value, never by its content, so that logging it
     * does not write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        final String shown = value instanceof Map<?, ?> map
                ? "keys=" + map.keySet()
                : "type="
                        + (value instanceof List<?> ? "List" : value.getClass().getSimpleName());
        return "GitHubCustomPropertyBaseDefaultValueUnknown[" + shown + "]";
    }
}
