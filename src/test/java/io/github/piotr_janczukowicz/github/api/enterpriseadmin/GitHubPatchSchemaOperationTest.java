package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPatchSchemaOperationTest {

    @Test
    void constructor_shouldRefuseNull_whenOpIsNull() {
        final GitHubPatchSchemaOperationBuilder builder = GitHubPatchSchemaOperationBuilder.builder(
                        EnterpriseAdminCatalogFixtures.patchSchemaOperation())
                .op(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("op");
    }
}
