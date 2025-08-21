package com.google.ads.interactivemedia.v3.internal;

import android.text.TextUtils;
/* loaded from: classes2.dex */
final class rj {
    public final int a;
    public final int b;
    public final String c;

    public rj(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rj.class == obj.getClass()) {
            rj rjVar = (rj) obj;
            if (this.a == rjVar.a && this.b == rjVar.b && TextUtils.equals(this.c, rjVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = ((this.a * 31) + this.b) * 31;
        String str = this.c;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return i2 + i;
    }
}
