package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import com.google.firebase.perf.FirebasePerformance;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class sr {
    public final Uri a;
    public final int b;
    public final byte[] c;
    public final long d;
    public final long e;
    public final long f;
    private final String g;
    private final int h;

    public sr(Uri uri, int i) {
        this(uri, 0L, -1L, null, 1);
    }

    public static String b(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return FirebasePerformance.HttpMethod.HEAD;
                }
                throw new AssertionError(i);
            }
            return FirebasePerformance.HttpMethod.POST;
        }
        return FirebasePerformance.HttpMethod.GET;
    }

    public final boolean a(int i) {
        return (this.h & i) == i;
    }

    public final String toString() {
        String b = b(this.b);
        String valueOf = String.valueOf(this.a);
        String arrays = Arrays.toString(this.c);
        long j = this.d;
        long j2 = this.e;
        long j3 = this.f;
        String str = this.g;
        int i = this.h;
        StringBuilder sb = new StringBuilder(String.valueOf(b).length() + 94 + valueOf.length() + String.valueOf(arrays).length() + String.valueOf(str).length());
        sb.append("DataSpec[");
        sb.append(b);
        sb.append(" ");
        sb.append(valueOf);
        sb.append(", ");
        sb.append(arrays);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append(", ");
        sb.append(j3);
        sb.append(", ");
        sb.append(str);
        sb.append(", ");
        sb.append(i);
        sb.append("]");
        return sb.toString();
    }

    public sr(Uri uri, long j, long j2, String str) {
        this(uri, j, j, j2, str, 0);
    }

    public final sr a(long j) {
        long j2 = this.f;
        long j3 = j2 != -1 ? j2 - j : -1L;
        return (j == 0 && j2 == j3) ? this : new sr(this.a, this.b, this.c, this.d + j, this.e + j, j3, this.g, this.h);
    }

    public sr(Uri uri, long j, long j2, String str, int i) {
        this(uri, j, j, -1L, str, i);
    }

    private sr(Uri uri, long j, long j2, long j3, String str, int i) {
        this(uri, null, j, j2, j3, str, i);
    }

    private sr(Uri uri, byte[] bArr, long j, long j2, long j3, String str, int i) {
        this(uri, 1, null, j, j2, j3, str, i);
    }

    private sr(Uri uri, int i, byte[] bArr, long j, long j2, long j3, String str, int i2) {
        byte[] bArr2 = bArr;
        boolean z = false;
        qi.b(j >= 0);
        qi.b(j2 >= 0);
        qi.b((j3 > 0 || j3 == -1) ? true : true);
        this.a = uri;
        this.b = i;
        this.c = (bArr2 == null || bArr2.length == 0) ? null : null;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = str;
        this.h = i2;
    }
}
