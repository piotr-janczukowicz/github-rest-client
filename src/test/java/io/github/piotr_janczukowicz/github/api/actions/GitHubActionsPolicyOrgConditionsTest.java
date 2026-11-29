package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubActionsPolicyOrgConditionsTest {

    private static GitHubActionsPolicyOrgConditionsBuilder valid() {
        return GitHubActionsPolicyOrgConditionsBuilder.builder(ActionsCatalogFixtures.actionsPolicyOrgConditions());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().repositoryName(null).repositoryId(null).repositoryProperty(null),
                        "exactly one of repositoryName, repositoryId or repositoryProperty is required"),
                Arguments.of(
                        "repository name and repository id are given",
                        valid().repositoryName(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryNameTargetRepositoryName())
                                .repositoryId(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryIdTargetRepositoryId())
                                .repositoryProperty(null),
                        "exactly one of repositoryName, repositoryId or repositoryProperty is required"),
                Arguments.of(
                        "repository name and repository property are given",
                        valid().repositoryName(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryNameTargetRepositoryName())
                                .repositoryId(null)
                                .repositoryProperty(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty()),
                        "exactly one of repositoryName, repositoryId or repositoryProperty is required"),
                Arguments.of(
                        "repository id and repository property are given",
                        valid().repositoryName(null)
                                .repositoryId(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryIdTargetRepositoryId())
                                .repositoryProperty(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty()),
                        "exactly one of repositoryName, repositoryId or repositoryProperty is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitHubActionsPolicyOrgConditionsBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only repository name is given",
                        valid().repositoryName(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryNameTargetRepositoryName())
                                .repositoryId(null)
                                .repositoryProperty(null)),
                Arguments.of(
                        "only repository id is given",
                        valid().repositoryName(null)
                                .repositoryId(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryIdTargetRepositoryId())
                                .repositoryProperty(null)),
                Arguments.of(
                        "only repository property is given",
                        valid().repositoryName(null)
                                .repositoryId(null)
                                .repositoryProperty(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty())));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubActionsPolicyOrgConditionsBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
