package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRulesetConditionsRepositoryPropertySpecTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder builder =
                GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder.builder(
                                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertySpec())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenPropertyValuesIsNull() {
        final GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder builder =
                GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder.builder(
                                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertySpec())
                        .propertyValues(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("propertyValues");
    }

    @Test
    void constructor_shouldCopyPropertyValues_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRepositoryRulesetConditionsRepositoryPropertySpec value =
                GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder.builder(
                                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertySpec())
                        .propertyValues(source)
                        .build();

        source.clear();

        assertThat(value.propertyValues()).isEqualTo(List.of("item-0"));
    }
}
