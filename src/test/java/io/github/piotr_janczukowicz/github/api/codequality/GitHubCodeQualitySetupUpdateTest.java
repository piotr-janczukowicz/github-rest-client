package io.github.piotr_janczukowicz.github.api.codequality;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCodeQualitySetupUpdateTest {

    @Test
    void constructor_shouldCopyLanguages_whenSourceChanges() {
        final List<GitHubCodeQualitySetupUpdateLanguage> source =
                new ArrayList<>(List.of(GitHubCodeQualitySetupUpdateLanguage.CSHARP));
        final GitHubCodeQualitySetupUpdate value = GitHubCodeQualitySetupUpdateBuilder.builder(
                        CodeQualityCatalogFixtures.codeQualitySetupUpdate())
                .state(null)
                .runnerType(null)
                .runnerLabel(null)
                .aiFindingsOption(null)
                .languages(source)
                .build();

        source.clear();

        assertThat(value.languages()).isEqualTo(List.of(GitHubCodeQualitySetupUpdateLanguage.CSHARP));
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubCodeQualitySetupUpdateBuilder builder = GitHubCodeQualitySetupUpdateBuilder.builder(
                        CodeQualityCatalogFixtures.codeQualitySetupUpdate())
                .state(null)
                .runnerType(null)
                .runnerLabel(null)
                .languages(null)
                .aiFindingsOption(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(
                        "at least one of state, runnerType, runnerLabel, languages or aiFindingsOption is required");
    }

    private static GitHubCodeQualitySetupUpdateBuilder valid() {
        return GitHubCodeQualitySetupUpdateBuilder.builder(CodeQualityCatalogFixtures.codeQualitySetupUpdate());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only state is given",
                        valid().state(GitHubCodeQualitySetupUpdateState.CONFIGURED)
                                .runnerType(null)
                                .runnerLabel(null)
                                .languages(null)
                                .aiFindingsOption(null)),
                Arguments.of(
                        "only runner type is given",
                        valid().state(null)
                                .runnerType(GitHubCodeQualitySetupUpdateRunnerType.STANDARD)
                                .runnerLabel(null)
                                .languages(null)
                                .aiFindingsOption(null)),
                Arguments.of(
                        "only runner label is given",
                        valid().state(null)
                                .runnerType(null)
                                .runnerLabel(OptionalNull.of("item"))
                                .languages(null)
                                .aiFindingsOption(null)),
                Arguments.of(
                        "only languages is given",
                        valid().state(null)
                                .runnerType(null)
                                .runnerLabel(null)
                                .languages(List.of(GitHubCodeQualitySetupUpdateLanguage.CSHARP))
                                .aiFindingsOption(null)),
                Arguments.of(
                        "only ai findings option is given",
                        valid().state(null)
                                .runnerType(null)
                                .runnerLabel(null)
                                .languages(null)
                                .aiFindingsOption(GitHubCodeQualitySetupUpdateAiFindingsOption.DISABLED)),
                Arguments.of(
                        "runner label is explicitly null",
                        valid().state(null)
                                .runnerType(null)
                                .runnerLabel(OptionalNull.ofNull())
                                .languages(null)
                                .aiFindingsOption(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCodeQualitySetupUpdateBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
