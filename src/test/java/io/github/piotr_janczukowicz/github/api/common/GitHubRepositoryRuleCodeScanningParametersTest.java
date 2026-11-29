package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleCodeScanningParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenCodeScanningToolsIsNull() {
        final GitHubRepositoryRuleCodeScanningParametersBuilder builder =
                GitHubRepositoryRuleCodeScanningParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCodeScanningParameters())
                        .codeScanningTools(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("codeScanningTools");
    }

    @Test
    void constructor_shouldCopyCodeScanningTools_whenSourceChanges() {
        final List<GitHubRepositoryRuleParamsCodeScanningTool> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRuleParamsCodeScanningTool()));
        final GitHubRepositoryRuleCodeScanningParameters value =
                GitHubRepositoryRuleCodeScanningParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCodeScanningParameters())
                        .codeScanningTools(source)
                        .build();

        source.clear();

        assertThat(value.codeScanningTools())
                .isEqualTo(List.of(CommonCatalogFixtures.repositoryRuleParamsCodeScanningTool()));
    }
}
