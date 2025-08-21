package com.google.ads.interactivemedia.v3.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
/* loaded from: classes2.dex */
public final class ux {
    private static final Comparator<va> a = uy.a;
    private static final Comparator<va> b = uz.a;
    private final int c;
    private int g;
    private int h;
    private int i;
    private final va[] e = new va[5];
    private final ArrayList<va> d = new ArrayList<>();
    private int f = -1;

    public ux(int i) {
        this.c = i;
    }

    public static final /* synthetic */ int b(va vaVar, va vaVar2) {
        return vaVar.a - vaVar2.a;
    }

    public final void a() {
        this.d.clear();
        this.f = -1;
        this.g = 0;
        this.h = 0;
    }

    public final void a(int i, float f) {
        va vaVar;
        if (this.f != 1) {
            Collections.sort(this.d, a);
            this.f = 1;
        }
        int i2 = this.i;
        if (i2 > 0) {
            va[] vaVarArr = this.e;
            int i3 = i2 - 1;
            this.i = i3;
            vaVar = vaVarArr[i3];
        } else {
            vaVar = new va((byte) 0);
        }
        int i4 = this.g;
        this.g = i4 + 1;
        vaVar.a = i4;
        vaVar.b = i;
        vaVar.c = f;
        this.d.add(vaVar);
        this.h += i;
        while (true) {
            int i5 = this.h;
            int i6 = this.c;
            if (i5 <= i6) {
                return;
            }
            int i7 = i5 - i6;
            va vaVar2 = this.d.get(0);
            int i8 = vaVar2.b;
            if (i8 <= i7) {
                this.h -= i8;
                this.d.remove(0);
                int i9 = this.i;
                if (i9 < 5) {
                    va[] vaVarArr2 = this.e;
                    this.i = i9 + 1;
                    vaVarArr2[i9] = vaVar2;
                }
            } else {
                vaVar2.b = i8 - i7;
                this.h -= i7;
            }
        }
    }

    public final float a(float f) {
        if (this.f != 0) {
            Collections.sort(this.d, b);
            this.f = 0;
        }
        float f2 = this.h * 0.5f;
        int i = 0;
        for (int i2 = 0; i2 < this.d.size(); i2++) {
            va vaVar = this.d.get(i2);
            i += vaVar.b;
            if (i >= f2) {
                return vaVar.c;
            }
        }
        if (this.d.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<va> arrayList = this.d;
        return arrayList.get(arrayList.size() - 1).c;
    }
}
