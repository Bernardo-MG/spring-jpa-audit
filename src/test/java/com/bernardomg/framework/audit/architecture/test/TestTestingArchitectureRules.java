
package com.bernardomg.framework.audit.architecture.test;

import com.bernardomg.framework.testing.architecture.rule.TestRules;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.junit.ArchTests;

@AnalyzeClasses(packages = "com.bernardomg.framework.audit")
public class TestTestingArchitectureRules {

    @ArchTest
    static final ArchTests testRules = ArchTests.in(TestRules.class);

}
