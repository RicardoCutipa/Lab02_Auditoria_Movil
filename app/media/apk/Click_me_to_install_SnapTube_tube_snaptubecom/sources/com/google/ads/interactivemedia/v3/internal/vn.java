package com.google.ads.interactivemedia.v3.internal;

import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class vn {
    public final List<byte[]> a;
    public final int b;

    private vn(List<byte[]> list, int i) {
        this.a = list;
        this.b = i;
    }

    public static vn a(ut utVar) throws ca {
        List singletonList;
        try {
            utVar.d(21);
            int e = utVar.e() & 3;
            int e2 = utVar.e();
            int d = utVar.d();
            int i = 0;
            for (int i2 = 0; i2 < e2; i2++) {
                utVar.d(1);
                int f = utVar.f();
                for (int i3 = 0; i3 < f; i3++) {
                    int f2 = utVar.f();
                    i += f2 + 4;
                    utVar.d(f2);
                }
            }
            utVar.c(d);
            byte[] bArr = new byte[i];
            int i4 = 0;
            for (int i5 = 0; i5 < e2; i5++) {
                utVar.d(1);
                int f3 = utVar.f();
                for (int i6 = 0; i6 < f3; i6++) {
                    int f4 = utVar.f();
                    byte[] bArr2 = up.a;
                    System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
                    int length = i4 + bArr2.length;
                    System.arraycopy(utVar.a, utVar.d(), bArr, length, f4);
                    i4 = length + f4;
                    utVar.d(f4);
                }
            }
            if (i == 0) {
                singletonList = null;
            } else {
                singletonList = Collections.singletonList(bArr);
            }
            return new vn(singletonList, e + 1);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw new ca("Error parsing HEVC config", e3);
        }
    }
}
