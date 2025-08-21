package com.mbridge.msdk.dycreator.b;
/* loaded from: classes2.dex */
public final class a {
    private int a;
    private String b;

    public a(b bVar) {
        if (bVar != null) {
            this.a = bVar.a();
            this.b = bVar.b();
        }
    }

    public final String toString() {
        return "DyError{errorCode=" + this.a + '}';
    }

    public a(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
