package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@ValueUnion(
        string = GitHubDeploymentPayloadValue.Text.class,
        object = GitHubDeploymentPayloadValue.Fields.class,
        unknown = GitHubDeploymentPayloadValueUnknown.class)
public sealed interface GitHubDeploymentPayloadValue
        permits GitHubDeploymentPayloadValue.Fields,
                GitHubDeploymentPayloadValue.Text,
                GitHubDeploymentPayloadValueUnknown {

    static GitHubDeploymentPayloadValue of(final Map<String, Object> fields) {
        return new Fields(fields);
    }

    static GitHubDeploymentPayloadValue of(final String value) {
        return new Text(value);
    }

    record Fields(@JsonValue Map<String, Object> fields) implements GitHubDeploymentPayloadValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Fields {
            fields = MapUtils.copyWithNullValues(requireNonNull(fields, "fields"));
        }
    }

    record Text(@JsonValue String value) implements GitHubDeploymentPayloadValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
