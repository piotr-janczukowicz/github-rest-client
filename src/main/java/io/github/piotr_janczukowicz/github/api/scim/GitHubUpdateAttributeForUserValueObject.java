package io.github.piotr_janczukowicz.github.api.scim;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubUpdateAttributeForUserValueObject(
        @Nullable OptionalNull<Boolean> active,
        @JsonProperty("userName") @Nullable OptionalNull<String> userName,
        @JsonProperty("externalId") @Nullable OptionalNull<String> externalId,
        @JsonProperty("givenName") @Nullable OptionalNull<String> givenName,
        @JsonProperty("familyName") @Nullable OptionalNull<String> familyName)
        implements GitHubUpdateAttributeForUserValue {}
