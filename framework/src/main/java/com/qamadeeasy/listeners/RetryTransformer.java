package com.qamadeeasy.listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

/** Attaches RetryAnalyzer to every test, so no test needs to declare it itself. */
public class RetryTransformer implements IAnnotationTransformer {

    @Override
    public void transform(
        ITestAnnotation annotation,
        Class testClass,
        Constructor testConstructor,
        Method testMethod
    ) {
        annotation.setRetryAnalyzer(RetryAnalyzer.class);
    }
}
