package io.github.piotr_janczukowicz.github.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProjectFieldConfiguration(
        @Nullable Integer startDay,
        @Nullable Integer duration,
        @Nullable List<GitHubProjectIterationSetting> iterations) {}
