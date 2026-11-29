package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleFilePathRestrictionParametersTest {

    @Test
    void constructor_shouldCopyIgnoredFilePaths_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRepositoryRuleFilePathRestrictionParameters value =
                GitHubRepositoryRuleFilePathRestrictionParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleFilePathRestrictionParameters())
                        .ignoredFilePaths(source)
                        .build();

        source.clear();

        assertThat(value.ignoredFilePaths()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuseNull_whenRestrictedFilePathsIsNull() {
        final GitHubRepositoryRuleFilePathRestrictionParametersBuilder builder =
                GitHubRepositoryRuleFilePathRestrictionParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleFilePathRestrictionParameters())
                        .restrictedFilePaths(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("restrictedFilePaths");
    }

    @Test
    void constructor_shouldCopyRestrictedFilePaths_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRepositoryRuleFilePathRestrictionParameters value =
                GitHubRepositoryRuleFilePathRestrictionParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleFilePathRestrictionParameters())
                        .restrictedFilePaths(source)
                        .build();

        source.clear();

        assertThat(value.restrictedFilePaths()).isEqualTo(List.of("item-0"));
    }
}
