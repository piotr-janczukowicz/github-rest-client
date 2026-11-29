package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@ValueUnion(
        string = GitHubCustomPropertyValueValue.Text.class,
        array = GitHubCustomPropertyValueValue.Texts.class,
        unknown = GitHubCustomPropertyValueValueUnknown.class)
public sealed interface GitHubCustomPropertyValueValue
        permits GitHubCustomPropertyValueValue.Text,
                GitHubCustomPropertyValueValue.Texts,
                GitHubCustomPropertyValueValueUnknown {

    static GitHubCustomPropertyValueValue of(final String value) {
        return new Text(value);
    }

    static GitHubCustomPropertyValueValue of(final List<String> values) {
        return new Texts(values);
    }

    List<String> values();

    record Text(@JsonValue String value) implements GitHubCustomPropertyValueValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }

        @Override
        public List<String> values() {
            return List.of(value);
        }
    }

    record Texts(@JsonValue List<String> values) implements GitHubCustomPropertyValueValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Texts {
            values = ListUtils.copyOf(values, "values");
        }
    }
}
