package com.google.firebase.crashlytics.internal.ndk;

import android.content.Context;
import java.io.File;
/* loaded from: classes.dex */
class BinaryImagesConverter {

    /* renamed from: a  reason: collision with root package name */
    public final Context f888a;

    /* renamed from: b  reason: collision with root package name */
    public final FileIdStrategy f889b;

    /* loaded from: classes.dex */
    public interface FileIdStrategy {
        String createId(File file);
    }

    public BinaryImagesConverter(Context context, Sha1FileIdStrategy sha1FileIdStrategy) {
        this.f888a = context;
        this.f889b = sha1FileIdStrategy;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0007 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] a(java.io.BufferedReader r17) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.ndk.BinaryImagesConverter.a(java.io.BufferedReader):byte[]");
    }
}
