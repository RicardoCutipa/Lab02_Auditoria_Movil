package com.google.ads.interactivemedia.v3.internal;

import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public abstract class oy {
    public final bs a;
    public final String b;
    public final long c;
    public final List<ou> d;
    private final ox e;

    private oy(long j, bs bsVar, String str, pb pbVar, List<ou> list) {
        List<ou> unmodifiableList;
        this.a = bsVar;
        this.b = str;
        if (list == null) {
            unmodifiableList = Collections.emptyList();
        } else {
            unmodifiableList = Collections.unmodifiableList(list);
        }
        this.d = unmodifiableList;
        this.e = pbVar.a(this);
        this.c = vf.c(pbVar.c, 1000000L, pbVar.b);
    }

    public final ox c() {
        return this.e;
    }

    public abstract ox d();

    public abstract ok e();

    public abstract String f();

    public /* synthetic */ oy(long j, bs bsVar, String str, pb pbVar, List list, byte b) {
        this(j, bsVar, str, pbVar, list);
    }
}
