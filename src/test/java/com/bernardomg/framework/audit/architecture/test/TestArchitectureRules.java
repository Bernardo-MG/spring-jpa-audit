
package com.bernardomg.framework.audit.architecture.test;

import com.bernardomg.framework.testing.architecture.rule.CodingRules;
import com.bernardomg.framework.testing.architecture.rule.DependencyRules;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.junit.ArchTests;

@AnalyzeClasses(packages = "com.bernardomg.framework.audit", importOptions = { ImportOption.DoNotIncludeTests.class })
public class TestArchitectureRules {

    @ArchTest
    static final ArchTests codingRules     = ArchTests.in(CodingRules.class);

    @ArchTest
    static final ArchTests dependencyRules = ArchTests.in(DependencyRules.class);

}
