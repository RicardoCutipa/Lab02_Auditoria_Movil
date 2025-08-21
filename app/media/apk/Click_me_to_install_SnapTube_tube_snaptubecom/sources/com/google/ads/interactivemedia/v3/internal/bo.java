package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class bo implements Comparable<bo> {
    public final cg a;
    public int b;
    public long c;
    public Object d;

    public bo(cg cgVar) {
        this.a = cgVar;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(bo boVar) {
        boolean z;
        boolean z2;
        bo boVar2 = boVar;
        Object obj = this.d;
        if (obj == null) {
            z = true;
        } else {
            z = false;
        }
        if (boVar2.d == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            if (obj == null) {
                return 1;
            }
            return -1;
        } else if (obj == null) {
            return 0;
        } else {
            int i = this.b - boVar2.b;
            if (i != 0) {
                return i;
            }
            return vf.b(this.c, boVar2.c);
        }
    }
}
