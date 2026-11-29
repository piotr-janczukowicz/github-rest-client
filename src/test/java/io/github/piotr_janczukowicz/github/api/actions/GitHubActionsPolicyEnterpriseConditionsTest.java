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
class GitHubActionsPolicyEnterpriseConditionsTest {

    private static GitHubActionsPolicyEnterpriseConditionsBuilder valid() {
        return GitHubActionsPolicyEnterpriseConditionsBuilder.builder(
                ActionsCatalogFixtures.actionsPolicyEnterpriseConditions());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given in organization name group",
                        valid().organizationName(null).organizationId(null).organizationProperty(null),
                        "exactly one of organizationName, organizationId or organizationProperty is required"),
                Arguments.of(
                        "organization name and organization id are given in organization name group",
                        valid().organizationName(
                                        CommonCatalogFixtures
                                                .enterpriseRulesetConditionsOrganizationNameTargetOrganizationName())
                                .organizationId(
                                        CommonCatalogFixtures
                                                .enterpriseRulesetConditionsOrganizationIdTargetOrganizationId())
                                .organizationProperty(null),
                        "exactly one of organizationName, organizationId or organizationProperty is required"),
                Arguments.of(
                        "organization name and organization property are given in organization name group",
                        valid().organizationName(
                                        CommonCatalogFixtures
                                                .enterpriseRulesetConditionsOrganizationNameTargetOrganizationName())
                                .organizationId(null)
                                .organizationProperty(
                                        CommonCatalogFixtures
                                                .enterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty()),
                        "exactly one of organizationName, organizationId or organizationProperty is required"),
                Arguments.of(
                        "organization id and organization property are given in organization name group",
                        valid().organizationName(null)
                                .organizationId(
                                        CommonCatalogFixtures
                                                .enterpriseRulesetConditionsOrganizationIdTargetOrganizationId())
                                .organizationProperty(
                                        CommonCatalogFixtures
                                                .enterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty()),
                        "exactly one of organizationName, organizationId or organizationProperty is required"),
                Arguments.of(
                        "no required set is given in repository name group",
                        valid().repositoryName(null).repositoryProperty(null),
                        "exactly one of repositoryName or repositoryProperty is required"),
                Arguments.of(
                        "repository name and repository property are given in repository name group",
                        valid().repositoryName(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryNameTargetRepositoryName())
                                .repositoryProperty(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty()),
                        "exactly one of repositoryName or repositoryProperty is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitHubActionsPolicyEnterpriseConditionsBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only organization name is given in organization name group",
                        valid().organizationName(
                                        CommonCatalogFixtures
                                                .enterpriseRulesetConditionsOrganizationNameTargetOrganizationName())
                                .organizationId(null)
                                .organizationProperty(null)),
                Arguments.of(
                        "only organization id is given in organization name group",
                        valid().organizationName(null)
                                .organizationId(
                                        CommonCatalogFixtures
                                                .enterpriseRulesetConditionsOrganizationIdTargetOrganizationId())
                                .organizationProperty(null)),
                Arguments.of(
                        "only organization property is given in organization name group",
                        valid().organizationName(null)
                                .organizationId(null)
                                .organizationProperty(
                                        CommonCatalogFixtures
                                                .enterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty())),
                Arguments.of(
                        "only repository name is given in repository name group",
                        valid().repositoryName(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryNameTargetRepositoryName())
                                .repositoryProperty(null)),
                Arguments.of(
                        "only repository property is given in repository name group",
                        valid().repositoryName(null)
                                .repositoryProperty(
                                        CommonCatalogFixtures
                                                .repositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty())));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubActionsPolicyEnterpriseConditionsBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
