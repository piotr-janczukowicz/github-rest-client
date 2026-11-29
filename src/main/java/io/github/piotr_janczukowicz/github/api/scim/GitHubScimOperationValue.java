package io.github.piotr_janczukowicz.github.api.scim;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;

@Flavors(GitHubFlavor.GHEC)
@ValueUnion(
        string = GitHubScimOperationValue.Text.class,
        array = GitHubScimOperationValue.Values.class,
        object = GitHubScimOperationValue.Fields.class,
        unknown = GitHubScimOperationValueUnknown.class)
public sealed interface GitHubScimOperationValue
        permits GitHubScimOperationValue.Text,
                GitHubScimOperationValue.Fields,
                GitHubScimOperationValue.Values,
                GitHubScimOperationValueUnknown {

    static GitHubScimOperationValue of(final String value) {
        return new Text(value);
    }

    static GitHubScimOperationValue of(final Map<String, Object> fields) {
        return new Fields(fields);
    }

    static GitHubScimOperationValue of(final List<Object> values) {
        return new Values(values);
    }

    record Text(@JsonValue String value) implements GitHubScimOperationValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record Fields(@JsonValue Map<String, Object> fields) implements GitHubScimOperationValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Fields {
            fields = MapUtils.copyWithNullValues(requireNonNull(fields, "fields"));
        }
    }

    record Values(@JsonValue List<Object> values) implements GitHubScimOperationValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Values {
            values = ListUtils.copyOf(values, "values");
        }
    }
}
