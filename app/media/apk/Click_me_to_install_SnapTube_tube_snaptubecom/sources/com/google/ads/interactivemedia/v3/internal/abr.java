package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.AccessibleObject;
/* loaded from: classes2.dex */
public abstract class abr {
    private static final abr a;

    static {
        abr absVar;
        if (yl.a() < 9) {
            absVar = new abq();
        } else {
            absVar = new abs();
        }
        a = absVar;
    }

    public static abr a() {
        return a;
    }

    public abstract void a(AccessibleObject accessibleObject);
}
