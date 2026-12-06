package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCustomPropertyBatchItemPayloadBuilder {

    private String propertyName;
    private GitHubCustomPropertyValueType valueType;
    private Boolean required;
    private OptionalNull<GitHubCustomPropertyDefaultValue> defaultValue;
    private OptionalNull<String> description;
    private OptionalNull<List<String>> allowedValues;
    private OptionalNull<GitHubCustomPropertyValuesEditableBy> valuesEditableBy;
    private OptionalNull<String> regex;
    private Boolean requireExplicitValues;

    private GitHubCustomPropertyBatchItemPayloadBuilder() {}

    public static GitHubCustomPropertyBatchItemPayloadBuilder builder() {
        return new GitHubCustomPropertyBatchItemPayloadBuilder();
    }

    public static GitHubCustomPropertyBatchItemPayloadBuilder builder(final GitHubCustomPropertyBatchItemPayload from) {
        return new GitHubCustomPropertyBatchItemPayloadBuilder()
                .propertyName(from.propertyName())
                .valueType(from.valueType())
                .required(from.required())
                .defaultValue(from.defaultValue())
                .description(from.description())
                .allowedValues(from.allowedValues())
                .valuesEditableBy(from.valuesEditableBy())
                .regex(from.regex())
                .requireExplicitValues(from.requireExplicitValues());
    }

    public GitHubCustomPropertyBatchItemPayloadBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubCustomPropertyBatchItemPayloadBuilder valueType(final GitHubCustomPropertyValueType valueType) {
        this.valueType = valueType;
        return this;
    }

    public GitHubCustomPropertyBatchItemPayloadBuilder required(final Boolean required) {
        this.required = required;
        return this;
    }

    public GitHubCustomPropertyBatchItemPayloadBuilder defaultValue(final OptionalNull<GitHubCustomPropertyDefaultValue> defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitHubCustomPropertyBatchItemPayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubCustomPropertyBatchItemPayloadBuilder allowedValues(final OptionalNull<List<String>> allowedValues) {
        this.allowedValues = allowedValues;
        return this;
    }

    public GitHubCustomPropertyBatchItemPayloadBuilder valuesEditableBy(final OptionalNull<GitHubCustomPropertyValuesEditableBy> valuesEditableBy) {
        this.valuesEditableBy = valuesEditableBy;
        return this;
    }

    public GitHubCustomPropertyBatchItemPayloadBuilder regex(final OptionalNull<String> regex) {
        this.regex = regex;
        return this;
    }

    public GitHubCustomPropertyBatchItemPayloadBuilder requireExplicitValues(final Boolean requireExplicitValues) {
        this.requireExplicitValues = requireExplicitValues;
        return this;
    }

    public GitHubCustomPropertyBatchItemPayload build() {
        return new GitHubCustomPropertyBatchItemPayload(propertyName, valueType, required, defaultValue, description, allowedValues, valuesEditableBy, regex, requireExplicitValues);
    }
}
