package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.lang.reflect.Field;
/* loaded from: classes2.dex */
class zt {
    final String a;
    final boolean b;
    final boolean c;
    final /* synthetic */ Field d;
    final /* synthetic */ boolean e;
    final /* synthetic */ xj f;
    final /* synthetic */ wo g;
    final /* synthetic */ abt h;
    final /* synthetic */ boolean i;

    public zt(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public boolean a(Object obj) throws IOException, IllegalAccessException {
        return this.b && this.d.get(obj) != obj;
    }

    public void a(abx abxVar, Object obj) throws IOException, IllegalAccessException {
        (this.e ? this.f : new aab(this.g, this.f, this.h.b())).write(abxVar, this.d.get(obj));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zt(zr zrVar, String str, boolean z, boolean z2, Field field, boolean z3, xj xjVar, wo woVar, abt abtVar, boolean z4) {
        this(str, z, z2);
        this.d = field;
        this.e = z3;
        this.f = xjVar;
        this.g = woVar;
        this.h = abtVar;
        this.i = z4;
    }

    public void a(abu abuVar, Object obj) throws IOException, IllegalAccessException {
        Object read = this.f.read(abuVar);
        if (read == null && this.i) {
            return;
        }
        this.d.set(obj, read);
    }
}
