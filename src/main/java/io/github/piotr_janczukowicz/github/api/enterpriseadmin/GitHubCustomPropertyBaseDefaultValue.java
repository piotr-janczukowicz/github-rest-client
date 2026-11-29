package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@ValueUnion(
        string = GitHubCustomPropertyBaseDefaultValue.Text.class,
        array = GitHubCustomPropertyBaseDefaultValue.Texts.class,
        unknown = GitHubCustomPropertyBaseDefaultValueUnknown.class)
public sealed interface GitHubCustomPropertyBaseDefaultValue
        permits GitHubCustomPropertyBaseDefaultValue.Text,
                GitHubCustomPropertyBaseDefaultValue.Texts,
                GitHubCustomPropertyBaseDefaultValueUnknown {

    static GitHubCustomPropertyBaseDefaultValue of(final String value) {
        return new Text(value);
    }

    static GitHubCustomPropertyBaseDefaultValue of(final List<String> values) {
        return new Texts(values);
    }

    List<String> values();

    record Text(@JsonValue String value) implements GitHubCustomPropertyBaseDefaultValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }

        @Override
        public List<String> values() {
            return List.of(value);
        }
    }

    record Texts(@JsonValue List<String> values) implements GitHubCustomPropertyBaseDefaultValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Texts {
            values = ListUtils.copyOf(values, "values");
        }
    }
}
