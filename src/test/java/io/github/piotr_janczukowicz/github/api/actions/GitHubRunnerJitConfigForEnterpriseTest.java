package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRunnerJitConfigForEnterpriseTest {

    @Test
    void constructor_shouldRefuseNull_whenRunnerIsNull() {
        final GitHubRunnerJitConfigForEnterpriseBuilder builder = GitHubRunnerJitConfigForEnterpriseBuilder.builder(
                        ActionsCatalogFixtures.runnerJitConfigForEnterprise())
                .runner(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runner");
    }

    @Test
    void constructor_shouldRefuseNull_whenEncodedJitConfigIsNull() {
        final GitHubRunnerJitConfigForEnterpriseBuilder builder = GitHubRunnerJitConfigForEnterpriseBuilder.builder(
                        ActionsCatalogFixtures.runnerJitConfigForEnterprise())
                .encodedJitConfig(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("encodedJitConfig");
    }

    @Test
    void toString_shouldMaskTheValue_whenEncodedJitConfigIsACredential() {
        final GitHubRunnerJitConfigForEnterprise value = GitHubRunnerJitConfigForEnterpriseBuilder.builder(
                        ActionsCatalogFixtures.runnerJitConfigForEnterprise())
                .encodedJitConfig("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("encodedJitConfig=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.encodedJitConfig()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
