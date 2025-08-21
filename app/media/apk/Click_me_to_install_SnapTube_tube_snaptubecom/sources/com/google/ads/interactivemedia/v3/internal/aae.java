package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerArray;
/* loaded from: classes2.dex */
final class aae extends xj<AtomicIntegerArray> {
    private static AtomicIntegerArray a(abu abuVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        abuVar.a();
        while (abuVar.e()) {
            try {
                arrayList.add(Integer.valueOf(abuVar.m()));
            } catch (NumberFormatException e) {
                throw new xh(e);
            }
        }
        abuVar.b();
        int size = arrayList.size();
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
        for (int i = 0; i < size; i++) {
            atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
        }
        return atomicIntegerArray;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ AtomicIntegerArray read(abu abuVar) throws IOException {
        return a(abuVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
        AtomicIntegerArray atomicIntegerArray2 = atomicIntegerArray;
        abxVar.b();
        int length = atomicIntegerArray2.length();
        for (int i = 0; i < length; i++) {
            abxVar.a(atomicIntegerArray2.get(i));
        }
        abxVar.c();
    }
}
