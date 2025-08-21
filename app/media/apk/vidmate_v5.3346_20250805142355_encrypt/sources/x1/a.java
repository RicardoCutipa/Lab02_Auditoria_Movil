package x1;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import n1.b;
import n1.c;
import n1.e;
import n1.f;
import n1.g;
import n1.h;
import n1.i;
import n1.j;
import n1.jb;
import n1.k;
import n1.m;
import n1.n;
import n1.o;
import n1.p;
import n1.q8;
import n1.r;
import n1.s;
import p1.b5;
import p1.r5;
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.4.0 */
/* loaded from: classes.dex */
public final class a implements r5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ jb f4675a;

    public a(jb jbVar) {
        this.f4675a = jbVar;
    }

    @Override // p1.r5
    public final String a() {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        q8 q8Var = new q8();
        jbVar.c(new k(jbVar, q8Var));
        return q8Var.G(500L);
    }

    @Override // p1.r5
    public final String b() {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        q8 q8Var = new q8();
        jbVar.c(new j(jbVar, q8Var));
        return q8Var.G(500L);
    }

    @Override // p1.r5
    public final String c() {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        q8 q8Var = new q8();
        jbVar.c(new i(jbVar, q8Var));
        return q8Var.G(50L);
    }

    @Override // p1.r5
    public final String d() {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        q8 q8Var = new q8();
        jbVar.c(new g(jbVar, q8Var));
        return q8Var.G(500L);
    }

    @Override // p1.r5
    public final long e() {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        q8 q8Var = new q8();
        jbVar.c(new h(jbVar, q8Var));
        Long l6 = (Long) q8.F(q8Var.H(500L), Long.class);
        if (l6 == null) {
            long nextLong = new Random(System.nanoTime() ^ System.currentTimeMillis()).nextLong();
            int i6 = jbVar.f2902c + 1;
            jbVar.f2902c = i6;
            return nextLong + i6;
        }
        return l6.longValue();
    }

    @Override // p1.r5
    public final void f(Bundle bundle) {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        jbVar.c(new r(jbVar, bundle));
    }

    @Override // p1.r5
    public final List<Bundle> g(String str, String str2) {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        q8 q8Var = new q8();
        jbVar.c(new b(jbVar, str, str2, q8Var));
        List<Bundle> list = (List) q8.F(q8Var.H(5000L), List.class);
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    @Override // p1.r5
    public final void h(String str) {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        jbVar.c(new f(jbVar, str));
    }

    @Override // p1.r5
    public final int i(String str) {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        q8 q8Var = new q8();
        jbVar.c(new n(jbVar, str, q8Var));
        Integer num = (Integer) q8.F(q8Var.H(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    @Override // p1.r5
    public final void j(b5 b5Var) {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        jbVar.c(new o(jbVar, b5Var));
    }

    @Override // p1.r5
    public final void k(String str) {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        jbVar.c(new s(jbVar, str));
    }

    @Override // p1.r5
    public final void l(String str) {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        jbVar.c(new e(jbVar, str));
    }

    @Override // p1.r5
    public final Map<String, Object> m(String str, String str2, boolean z5) {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        q8 q8Var = new q8();
        jbVar.c(new m(jbVar, str, str2, z5, q8Var));
        Bundle H = q8Var.H(5000L);
        if (H != null && H.size() != 0) {
            HashMap hashMap = new HashMap(H.size());
            for (String str3 : H.keySet()) {
                Object obj = H.get(str3);
                if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                    hashMap.put(str3, obj);
                }
            }
            return hashMap;
        }
        return Collections.emptyMap();
    }

    @Override // p1.r5
    public final void n(String str, String str2, Bundle bundle) {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        jbVar.c(new c(jbVar, str, str2, bundle));
    }

    @Override // p1.r5
    public final void o(String str, String str2, Bundle bundle) {
        jb jbVar = this.f4675a;
        jbVar.getClass();
        jbVar.c(new p(jbVar, str, str2, bundle));
    }
}
