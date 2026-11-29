package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodespaceGeoTest extends AbstractClosedStringEnumTest<GitHubCodespaceGeo> {

    GitHubCodespaceGeoTest() {
        super(GitHubCodespaceGeo.class, GitHubCodespaceGeo::of, GitHubCodespaceGeo::value, "unknown-value");
    }
}
