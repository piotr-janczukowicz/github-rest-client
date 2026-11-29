package io.github.piotr_janczukowicz.github.api.gists;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(string = GitHubCreatePublic.Text.class, flag = GitHubCreatePublic.Flag.class)
public sealed interface GitHubCreatePublic {

    static GitHubCreatePublic of(final boolean value) {
        return new Flag(value);
    }

    static GitHubCreatePublic of(final GitHubCreatePublicText value) {
        return new Text(value);
    }

    record Flag(@JsonValue boolean value) implements GitHubCreatePublic {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Flag {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue GitHubCreatePublicText value) implements GitHubCreatePublic {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
