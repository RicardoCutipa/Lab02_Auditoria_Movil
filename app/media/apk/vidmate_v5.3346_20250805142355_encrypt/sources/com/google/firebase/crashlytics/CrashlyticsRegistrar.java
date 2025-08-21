package com.google.firebase.crashlytics;

import a2.d;
import a2.g;
import a2.n;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import java.util.Arrays;
import java.util.List;
import s2.f;
import u1.c;
import y1.a;
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements g {
    @Override // a2.g
    public final List<d<?>> getComponents() {
        d.a a6 = d.a(FirebaseCrashlytics.class);
        a6.a(new n(c.class, 1, 0));
        a6.a(new n(m2.c.class, 1, 0));
        a6.a(new n(a.class, 0, 0));
        a6.a(new n(CrashlyticsNativeComponent.class, 0, 0));
        a6.e = new a2.c(1, this);
        a6.c(2);
        return Arrays.asList(a6.b(), f.a("fire-cls", "17.2.2"));
    }
}
