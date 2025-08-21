package com.google.ads.interactivemedia.v3.internal;

import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public class rr {
    public final int a;
    public final int b;
    public final List<oy> c;
    public final List<ou> d;
    public final List<ou> e;

    public rr(int i, int i2, List<oy> list, List<ou> list2, List<ou> list3) {
        List<ou> unmodifiableList;
        List<ou> unmodifiableList2;
        this.a = i;
        this.b = i2;
        this.c = Collections.unmodifiableList(list);
        if (list2 == null) {
            unmodifiableList = Collections.emptyList();
        } else {
            unmodifiableList = Collections.unmodifiableList(list2);
        }
        this.d = unmodifiableList;
        if (list3 == null) {
            unmodifiableList2 = Collections.emptyList();
        } else {
            unmodifiableList2 = Collections.unmodifiableList(list3);
        }
        this.e = unmodifiableList2;
    }
}
