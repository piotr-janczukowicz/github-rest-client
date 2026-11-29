package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubActionsForkPrContributorApprovalTest {

    @Test
    void constructor_shouldRefuseNull_whenApprovalPolicyIsNull() {
        final GitHubActionsForkPrContributorApprovalBuilder builder =
                GitHubActionsForkPrContributorApprovalBuilder.builder(
                                ActionsCatalogFixtures.actionsForkPrContributorApproval())
                        .approvalPolicy(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("approvalPolicy");
    }
}
