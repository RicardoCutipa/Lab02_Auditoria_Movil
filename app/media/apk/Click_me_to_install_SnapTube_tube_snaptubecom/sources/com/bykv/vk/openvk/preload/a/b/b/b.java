package com.bykv.vk.openvk.preload.a.b.b;

import com.bykv.vk.openvk.preload.a.b.d;
import java.lang.reflect.AccessibleObject;
/* loaded from: classes.dex */
public abstract class b {
    private static final b a;

    static {
        b cVar;
        if (d.a() < 9) {
            cVar = new a();
        } else {
            cVar = new c();
        }
        a = cVar;
    }

    public static b a() {
        return a;
    }

    public abstract void a(AccessibleObject accessibleObject);
}
