package io.github.piotr_janczukowicz.github.api.gitignore;

public final class GitignoreCatalogFixtures {

    private GitignoreCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubGitignoreTemplate gitignoreTemplate() {
        return GitHubGitignoreTemplateBuilder.builder()
                .name("C")
                .source(
                        "# Object files\n*.o\n\n# Libraries\n*.lib\n*.a\n\n# Shared objects (inc. Windows DLLs)\n*.dll\n*.so\n*.so.*\n*.dylib\n\n# Executables\n*.exe\n*.out\n*.app\n")
                .build();
    }
}
