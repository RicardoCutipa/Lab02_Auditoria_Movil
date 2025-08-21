package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class lc implements Comparable<lc> {
    public final int a = -1;
    public final int b = -1;
    public final int c = -1;

    public lc(int i, int i2, int i3) {
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(lc lcVar) {
        lc lcVar2 = lcVar;
        int i = this.a - lcVar2.a;
        if (i == 0) {
            int i2 = this.b - lcVar2.b;
            if (i2 == 0) {
                return this.c - lcVar2.c;
            }
            return i2;
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lc.class == obj.getClass()) {
            lc lcVar = (lc) obj;
            if (this.a == lcVar.a && this.b == lcVar.b && this.c == lcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        StringBuilder sb = new StringBuilder(35);
        sb.append(i);
        sb.append(".");
        sb.append(i2);
        sb.append(".");
        sb.append(i3);
        return sb.toString();
    }
}
