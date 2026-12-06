package io.github.piotr_janczukowicz.github.api.gists;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(string = GitHubCreateGistPublic.Text.class, flag = GitHubCreateGistPublic.Flag.class)
public sealed interface GitHubCreateGistPublic {

    static GitHubCreateGistPublic of(final boolean value) {
        return new Flag(value);
    }

    static GitHubCreateGistPublic of(final GitHubCreateGistPublicText value) {
        return new Text(value);
    }

    record Flag(@JsonValue boolean value) implements GitHubCreateGistPublic {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Flag {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue GitHubCreateGistPublicText value) implements GitHubCreateGistPublic {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
