package com.mbridge.msdk.foundation.same.net.f;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;
/* loaded from: classes3.dex */
public final class b {
    private final InputStream a;
    private final List<com.mbridge.msdk.foundation.same.net.d.b> b;
    private final int c;

    public b(int i, List<com.mbridge.msdk.foundation.same.net.d.b> list, InputStream inputStream) {
        this.c = i;
        this.b = list;
        this.a = inputStream;
    }

    public final InputStream a() {
        return this.a;
    }

    public final List<com.mbridge.msdk.foundation.same.net.d.b> b() {
        return Collections.unmodifiableList(this.b);
    }

    public final int c() {
        return this.c;
    }
}
