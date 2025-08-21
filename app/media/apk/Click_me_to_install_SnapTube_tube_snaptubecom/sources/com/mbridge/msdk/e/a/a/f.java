package com.mbridge.msdk.e.a.a;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class f {
    private final int a;
    private final List<com.mbridge.msdk.e.a.i> b;
    private final int c;
    private final InputStream d;
    private final byte[] e;

    public f(int i, List<com.mbridge.msdk.e.a.i> list) {
        this(i, list, -1, null);
    }

    public final int a() {
        return this.a;
    }

    public final List<com.mbridge.msdk.e.a.i> b() {
        return Collections.unmodifiableList(this.b);
    }

    public final int c() {
        return this.c;
    }

    public final InputStream d() {
        InputStream inputStream = this.d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.e != null) {
            return new ByteArrayInputStream(this.e);
        }
        return null;
    }

    public f(int i, List<com.mbridge.msdk.e.a.i> list, int i2, InputStream inputStream) {
        this.a = i;
        this.b = list;
        this.c = i2;
        this.d = inputStream;
        this.e = null;
    }
}
