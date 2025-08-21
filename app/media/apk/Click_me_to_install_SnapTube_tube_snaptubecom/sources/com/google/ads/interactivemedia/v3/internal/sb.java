package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class sb {
    public final int a;
    public final ck[] b;
    public final rw c;
    public final Object d;

    public sb(ck[] ckVarArr, rt[] rtVarArr, Object obj) {
        this.b = ckVarArr;
        this.c = new rw(rtVarArr);
        this.d = obj;
        this.a = ckVarArr.length;
    }

    public final boolean a(int i) {
        return this.b[i] != null;
    }

    public final boolean a(sb sbVar, int i) {
        return sbVar != null && vf.a(this.b[i], sbVar.b[i]) && vf.a(this.c.a(i), sbVar.c.a(i));
    }
}
