package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.Map;
import o.r78;
/* loaded from: classes2.dex */
public interface a {

    /* renamed from: com.google.android.exoplayer2.upstream.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0227a {
        a createDataSource();
    }

    long a(DataSpec dataSpec);

    void b(r78 r78Var);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    int read(byte[] bArr, int i, int i2);
}
