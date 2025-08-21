package com.google.ads.interactivemedia.v3.internal;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
/* loaded from: classes2.dex */
public final class dc {
    public static final dc a = new dd().a();
    public final int b;
    public final int c;
    private final int d;
    private AudioAttributes e;

    private dc(int i, int i2, int i3) {
        this.b = i;
        this.d = i2;
        this.c = i3;
    }

    @TargetApi(21)
    public final AudioAttributes a() {
        if (this.e == null) {
            this.e = new AudioAttributes.Builder().setContentType(this.b).setFlags(this.d).setUsage(this.c).build();
        }
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dc.class == obj.getClass()) {
            dc dcVar = (dc) obj;
            if (this.b == dcVar.b && this.d == dcVar.d && this.c == dcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.b + 527) * 31) + this.d) * 31) + this.c;
    }

    public /* synthetic */ dc(int i, int i2, int i3, byte b) {
        this(i, i2, i3);
    }
}
