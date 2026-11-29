package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateAttributeForUserOperationTest {

    @Test
    void constructor_shouldRefuseNull_whenOpIsNull() {
        final GitHubUpdateAttributeForUserOperationBuilder builder =
                GitHubUpdateAttributeForUserOperationBuilder.builder(
                                ScimCatalogFixtures.updateAttributeForUserOperation())
                        .op(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("op");
    }
}
