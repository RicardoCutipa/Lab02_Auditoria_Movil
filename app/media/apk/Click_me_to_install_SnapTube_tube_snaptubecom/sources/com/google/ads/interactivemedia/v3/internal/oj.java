package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
/* loaded from: classes2.dex */
class oj implements tv<Long> {
    private oj() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tv
    public final /* synthetic */ Long a(Uri uri, InputStream inputStream) throws IOException {
        return Long.valueOf(vf.g(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
    }

    public /* synthetic */ oj(byte b) {
        this();
    }
}
