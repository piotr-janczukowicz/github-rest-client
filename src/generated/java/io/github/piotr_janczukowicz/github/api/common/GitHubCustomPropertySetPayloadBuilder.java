package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCustomPropertySetPayloadBuilder {

    private GitHubCustomPropertyValueType valueType;
    private Boolean required;
    private OptionalNull<GitHubCustomPropertyDefaultValue> defaultValue;
    private OptionalNull<String> description;
    private OptionalNull<List<String>> allowedValues;
    private OptionalNull<GitHubCustomPropertyValuesEditableBy> valuesEditableBy;
    private OptionalNull<String> regex;
    private Boolean requireExplicitValues;

    private GitHubCustomPropertySetPayloadBuilder() {}

    public static GitHubCustomPropertySetPayloadBuilder builder() {
        return new GitHubCustomPropertySetPayloadBuilder();
    }

    public static GitHubCustomPropertySetPayloadBuilder builder(final GitHubCustomPropertySetPayload from) {
        return new GitHubCustomPropertySetPayloadBuilder()
                .valueType(from.valueType())
                .required(from.required())
                .defaultValue(from.defaultValue())
                .description(from.description())
                .allowedValues(from.allowedValues())
                .valuesEditableBy(from.valuesEditableBy())
                .regex(from.regex())
                .requireExplicitValues(from.requireExplicitValues());
    }

    public GitHubCustomPropertySetPayloadBuilder valueType(final GitHubCustomPropertyValueType valueType) {
        this.valueType = valueType;
        return this;
    }

    public GitHubCustomPropertySetPayloadBuilder required(final Boolean required) {
        this.required = required;
        return this;
    }

    public GitHubCustomPropertySetPayloadBuilder defaultValue(final OptionalNull<GitHubCustomPropertyDefaultValue> defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitHubCustomPropertySetPayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubCustomPropertySetPayloadBuilder allowedValues(final OptionalNull<List<String>> allowedValues) {
        this.allowedValues = allowedValues;
        return this;
    }

    public GitHubCustomPropertySetPayloadBuilder valuesEditableBy(final OptionalNull<GitHubCustomPropertyValuesEditableBy> valuesEditableBy) {
        this.valuesEditableBy = valuesEditableBy;
        return this;
    }

    public GitHubCustomPropertySetPayloadBuilder regex(final OptionalNull<String> regex) {
        this.regex = regex;
        return this;
    }

    public GitHubCustomPropertySetPayloadBuilder requireExplicitValues(final Boolean requireExplicitValues) {
        this.requireExplicitValues = requireExplicitValues;
        return this;
    }

    public GitHubCustomPropertySetPayload build() {
        return new GitHubCustomPropertySetPayload(valueType, required, defaultValue, description, allowedValues, valuesEditableBy, regex, requireExplicitValues);
    }
}
