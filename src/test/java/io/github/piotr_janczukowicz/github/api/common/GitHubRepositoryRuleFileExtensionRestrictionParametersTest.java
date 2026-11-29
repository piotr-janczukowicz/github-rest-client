package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleFileExtensionRestrictionParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenRestrictedFileExtensionsIsNull() {
        final GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder builder =
                GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleFileExtensionRestrictionParameters())
                        .restrictedFileExtensions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("restrictedFileExtensions");
    }

    @Test
    void constructor_shouldCopyRestrictedFileExtensions_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRepositoryRuleFileExtensionRestrictionParameters value =
                GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleFileExtensionRestrictionParameters())
                        .restrictedFileExtensions(source)
                        .build();

        source.clear();

        assertThat(value.restrictedFileExtensions()).isEqualTo(List.of("item-0"));
    }
}
