package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOidcCustomPropertyInclusionSourceTest
        extends AbstractOpenStringEnumTest<GitHubOidcCustomPropertyInclusionSource> {

    GitHubOidcCustomPropertyInclusionSourceTest() {
        super(
                GitHubOidcCustomPropertyInclusionSource.class,
                GitHubOidcCustomPropertyInclusionSource::of,
                GitHubOidcCustomPropertyInclusionSource::value,
                "unknown-value",
                GitHubOidcCustomPropertyInclusionSource.UNRECOGNIZED);
    }
}
