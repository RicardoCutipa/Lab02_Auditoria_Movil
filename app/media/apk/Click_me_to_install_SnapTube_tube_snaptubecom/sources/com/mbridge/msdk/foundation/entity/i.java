package com.mbridge.msdk.foundation.entity;

import java.io.Serializable;
/* loaded from: classes3.dex */
public final class i implements Serializable {
    private int a;
    private String b;
    private String c;

    public i(String str, String str2, int i) {
        this.b = str;
        this.c = str2;
        this.a = i;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }
}
