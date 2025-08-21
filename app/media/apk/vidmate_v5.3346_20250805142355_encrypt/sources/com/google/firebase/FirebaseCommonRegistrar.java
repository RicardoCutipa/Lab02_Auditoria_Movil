package com.google.firebase;

import a2.d;
import a2.g;
import a2.n;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import i2.a;
import i2.c;
import j2.g0;
import java.util.ArrayList;
import java.util.List;
import p1.o;
import q4.b;
import s2.f;
/* loaded from: classes.dex */
public class FirebaseCommonRegistrar implements g {
    public static /* synthetic */ String a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null && Build.VERSION.SDK_INT >= 24) {
            return String.valueOf(applicationInfo.minSdkVersion);
        }
        return "";
    }

    public static String b(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // a2.g
    public final List<d<?>> getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        d.a a6 = d.a(s2.g.class);
        a6.a(new n(s2.d.class, 2, 0));
        a6.e = o.f3840b;
        arrayList.add(a6.b());
        d.a a7 = d.a(c.class);
        a7.a(new n(Context.class, 1, 0));
        a7.e = a.f1892a;
        arrayList.add(a7.b());
        arrayList.add(f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(f.a("fire-core", "19.4.0"));
        arrayList.add(f.a("device-name", b(Build.PRODUCT)));
        arrayList.add(f.a("device-model", b(Build.DEVICE)));
        arrayList.add(f.a("device-brand", b(Build.BRAND)));
        arrayList.add(f.b("android-target-sdk", u1.a.f4479q));
        arrayList.add(f.b("android-min-sdk", c1.a.f375x));
        arrayList.add(f.b("android-platform", a.f1895d));
        arrayList.add(f.b("android-installer", g0.f2026f));
        try {
            str = b.e.toString();
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(f.a("kotlin", str));
        }
        return arrayList;
    }
}
