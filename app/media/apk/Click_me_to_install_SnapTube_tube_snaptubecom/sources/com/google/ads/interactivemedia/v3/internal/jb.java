package com.google.ads.interactivemedia.v3.internal;

import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class jb {
    public final int a;
    public final String b;
    public final List<ja> c;
    public final byte[] d;

    public jb(int i, String str, List<ja> list, byte[] bArr) {
        List<ja> unmodifiableList;
        this.a = i;
        this.b = str;
        if (list == null) {
            unmodifiableList = Collections.emptyList();
        } else {
            unmodifiableList = Collections.unmodifiableList(list);
        }
        this.c = unmodifiableList;
        this.d = bArr;
    }
}
