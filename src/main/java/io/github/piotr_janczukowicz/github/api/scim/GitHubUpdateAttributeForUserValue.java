package io.github.piotr_janczukowicz.github.api.scim;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@Flavors(GitHubFlavor.GHEC)
@ValueUnion(
        string = GitHubUpdateAttributeForUserValue.Text.class,
        array = GitHubUpdateAttributeForUserValue.Items.class,
        object = GitHubUpdateAttributeForUserValueObject.class)
public sealed interface GitHubUpdateAttributeForUserValue
        permits GitHubUpdateAttributeForUserValue.Items,
                GitHubUpdateAttributeForUserValue.Text,
                GitHubUpdateAttributeForUserValueObject {

    static GitHubUpdateAttributeForUserValue of(final List<GitHubUpdateAttributeForUserValueEmail> items) {
        return new Items(items);
    }

    static GitHubUpdateAttributeForUserValue of(final String value) {
        return new Text(value);
    }

    record Items(@JsonValue List<GitHubUpdateAttributeForUserValueEmail> items)
            implements GitHubUpdateAttributeForUserValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Items {
            items = ListUtils.copyOf(items, "items");
        }
    }

    record Text(@JsonValue String value) implements GitHubUpdateAttributeForUserValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
