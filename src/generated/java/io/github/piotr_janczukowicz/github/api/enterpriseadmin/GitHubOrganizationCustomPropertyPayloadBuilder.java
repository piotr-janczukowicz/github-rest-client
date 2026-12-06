package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyDefaultValue;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubOrganizationCustomPropertyPayloadBuilder {

    private GitHubOrganizationCustomPropertyPayloadValueType valueType;
    private Boolean required;
    private OptionalNull<GitHubCustomPropertyDefaultValue> defaultValue;
    private OptionalNull<String> description;
    private OptionalNull<List<String>> allowedValues;
    private OptionalNull<GitHubOrganizationCustomPropertyPayloadValuesEditableBy> valuesEditableBy;

    private GitHubOrganizationCustomPropertyPayloadBuilder() {}

    public static GitHubOrganizationCustomPropertyPayloadBuilder builder() {
        return new GitHubOrganizationCustomPropertyPayloadBuilder();
    }

    public static GitHubOrganizationCustomPropertyPayloadBuilder builder(final GitHubOrganizationCustomPropertyPayload from) {
        return new GitHubOrganizationCustomPropertyPayloadBuilder()
                .valueType(from.valueType())
                .required(from.required())
                .defaultValue(from.defaultValue())
                .description(from.description())
                .allowedValues(from.allowedValues())
                .valuesEditableBy(from.valuesEditableBy());
    }

    public GitHubOrganizationCustomPropertyPayloadBuilder valueType(final GitHubOrganizationCustomPropertyPayloadValueType valueType) {
        this.valueType = valueType;
        return this;
    }

    public GitHubOrganizationCustomPropertyPayloadBuilder required(final Boolean required) {
        this.required = required;
        return this;
    }

    public GitHubOrganizationCustomPropertyPayloadBuilder defaultValue(final OptionalNull<GitHubCustomPropertyDefaultValue> defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitHubOrganizationCustomPropertyPayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubOrganizationCustomPropertyPayloadBuilder allowedValues(final OptionalNull<List<String>> allowedValues) {
        this.allowedValues = allowedValues;
        return this;
    }

    public GitHubOrganizationCustomPropertyPayloadBuilder valuesEditableBy(final OptionalNull<GitHubOrganizationCustomPropertyPayloadValuesEditableBy> valuesEditableBy) {
        this.valuesEditableBy = valuesEditableBy;
        return this;
    }

    public GitHubOrganizationCustomPropertyPayload build() {
        return new GitHubOrganizationCustomPropertyPayload(valueType, required, defaultValue, description, allowedValues, valuesEditableBy);
    }
}
