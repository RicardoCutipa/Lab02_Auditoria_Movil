package com.mbridge.msdk.e.a;
/* loaded from: classes2.dex */
public abstract class z extends Exception {
    public final m a;
    private long b;
    private int c;
    private String d;

    public z() {
        this.c = 0;
        this.d = "";
        this.a = null;
    }

    public abstract int a();

    public final void a(long j) {
        this.b = j;
    }

    public final int b() {
        return this.c;
    }

    public final String c() {
        return this.d;
    }

    public final void a(int i) {
        this.c = i;
    }

    public final void a(String str) {
        this.d = str;
    }

    public z(m mVar) {
        this.c = 0;
        this.d = "";
        this.a = mVar;
    }

    public z(String str) {
        super(str);
        this.c = 0;
        this.d = "";
        this.a = null;
    }

    public z(Throwable th) {
        super(th);
        this.c = 0;
        this.d = "";
        this.a = null;
    }
}
