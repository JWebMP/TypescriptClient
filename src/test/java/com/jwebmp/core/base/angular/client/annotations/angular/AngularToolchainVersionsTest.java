package com.jwebmp.core.base.angular.client.annotations.angular;

import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDevDependency;
import com.jwebmp.core.base.angular.client.services.interfaces.INgModule;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class AngularToolchainVersionsTest {

    private static String dev(String name) {
        return Arrays.stream(INgModule.class.getAnnotationsByType(TsDevDependency.class))
                .filter(d -> d.value().equals(name))
                .findFirst()
                .orElseThrow(() -> new AssertionError("missing dev dependency " + name))
                .version();
    }

    private static String runtime(String name) {
        return Arrays.stream(INgModule.class.getAnnotationsByType(TsDependency.class))
                .filter(d -> d.value().equals(name))
                .findFirst()
                .orElseThrow(() -> new AssertionError("missing dependency " + name))
                .version();
    }

    @Test
    void theBuildIsAnExactAngularTwentyTwoReleaseAndArchitectIsItsDevkitTwin() {
        assertTrue(AngularToolchainVersions.BUILD.matches("22[.][0-9]+[.][0-9]+"), AngularToolchainVersions.BUILD);
        String[] build = AngularToolchainVersions.BUILD.split("[.]");
        // @angular/build 22.M.P is released together with @angular-devkit/architect 0.22MM.P
        assertEquals("0." + build[0] + String.format("%02d", Integer.parseInt(build[1])) + "." + build[2],
                AngularToolchainVersions.ARCHITECT);
    }

    @Test
    void theFrameworkRangeStaysOnTheMajorOfTheBuildAndTypeScriptOnTheRangeItAccepts() {
        assertEquals("^22.0.0", AngularToolchainVersions.ANGULAR);
        // @angular/build 22.3 accepts typescript >=6.0 <6.1
        assertEquals("~6.0.0", AngularToolchainVersions.TYPESCRIPT);
        assertTrue(AngularToolchainVersions.NODE.contains("^22.22.3") && AngularToolchainVersions.NODE.contains("^24.15.0"));
    }

    @Test
    void theModuleDeclaresTheFullToolingFromTheSameConstants() {
        assertEquals(AngularToolchainVersions.BUILD, dev("@angular/build"));
        assertEquals(AngularToolchainVersions.BUILD, dev("@angular/cli"));
        assertEquals(AngularToolchainVersions.ANGULAR, dev("@angular/compiler-cli"));
        assertEquals(AngularToolchainVersions.TYPESCRIPT, dev("typescript"));
        assertEquals(AngularToolchainVersions.ANGULAR, runtime("@angular/core"));
        assertEquals(AngularToolchainVersions.ANGULAR, runtime("@angular/common"));
    }

    @Test
    void noBowerOrCdnPackagesAreDeclared() {
        for (TsDependency dependency : INgModule.class.getAnnotationsByType(TsDependency.class)) {
            assertFalse(dependency.version().contains("://"), dependency.value());
            assertFalse(dependency.value().toLowerCase().contains("bower"), dependency.value());
        }
    }
}
