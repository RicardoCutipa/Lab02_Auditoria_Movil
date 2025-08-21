package com.google.firebase.components;

import java.util.Arrays;
import java.util.List;
import o.gy0;
/* loaded from: classes2.dex */
public class DependencyCycleException extends DependencyException {
    private final List<gy0> componentsInCycle;

    public DependencyCycleException(List<gy0> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.componentsInCycle = list;
    }

    public List<gy0> getComponentsInCycle() {
        return this.componentsInCycle;
    }
}
