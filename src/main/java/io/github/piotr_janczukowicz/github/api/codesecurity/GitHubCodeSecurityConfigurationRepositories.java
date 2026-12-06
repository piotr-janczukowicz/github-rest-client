package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCodeSecurityConfigurationRepositories(
        @Nullable GitHubCodeSecurityAttachmentStatus status,
        @Nullable GitHubSimpleRepository repository) {}
