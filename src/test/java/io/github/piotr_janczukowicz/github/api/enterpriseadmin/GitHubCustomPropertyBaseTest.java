package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCustomPropertyBaseTest {

    @Test
    void constructor_shouldCopyAllowedValues_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCustomPropertyBase value = GitHubCustomPropertyBaseBuilder.builder(
                        EnterpriseAdminCatalogFixtures.customPropertyBase())
                .allowedValues(source)
                .build();

        source.clear();

        assertThat(value.allowedValues()).isEqualTo(List.of("item-0"));
    }
}
