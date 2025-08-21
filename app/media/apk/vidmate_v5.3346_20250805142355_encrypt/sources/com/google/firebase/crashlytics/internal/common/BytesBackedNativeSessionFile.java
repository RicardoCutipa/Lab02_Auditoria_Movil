package com.google.firebase.crashlytics.internal.common;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
/* loaded from: classes.dex */
class BytesBackedNativeSessionFile implements NativeSessionFile {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f498a;

    /* renamed from: b  reason: collision with root package name */
    public final String f499b;

    /* renamed from: c  reason: collision with root package name */
    public final String f500c;

    public BytesBackedNativeSessionFile(String str, String str2, byte[] bArr) {
        this.f499b = str;
        this.f500c = str2;
        this.f498a = bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File asFilePayload() {
        /*
            r4 = this;
            byte[] r0 = r4.f498a
            if (r0 == 0) goto La
            int r0 = r0.length
            if (r0 != 0) goto L8
            goto La
        L8:
            r0 = 0
            goto Lb
        La:
            r0 = 1
        Lb:
            r1 = 0
            if (r0 == 0) goto Lf
            goto L37
        Lf:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L36
            r0.<init>()     // Catch: java.io.IOException -> L36
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L31
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L31
            byte[] r3 = r4.f498a     // Catch: java.lang.Throwable -> L2c
            r2.write(r3)     // Catch: java.lang.Throwable -> L2c
            r2.finish()     // Catch: java.lang.Throwable -> L2c
            byte[] r3 = r0.toByteArray()     // Catch: java.lang.Throwable -> L2c
            r2.close()     // Catch: java.lang.Throwable -> L31
            r0.close()     // Catch: java.io.IOException -> L36
            goto L38
        L2c:
            r3 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L30
        L30:
            throw r3     // Catch: java.lang.Throwable -> L31
        L31:
            r2 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L35
        L35:
            throw r2     // Catch: java.io.IOException -> L36
        L36:
        L37:
            r3 = r1
        L38:
            if (r3 != 0) goto L3b
            goto L4d
        L3b:
            com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$File$Builder r0 = com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.builder()
            com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$File$Builder r0 = r0.setContents(r3)
            java.lang.String r1 = r4.f499b
            com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$File$Builder r0 = r0.setFilename(r1)
            com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$File r1 = r0.build()
        L4d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.common.BytesBackedNativeSessionFile.asFilePayload():com.google.firebase.crashlytics.internal.model.CrashlyticsReport$FilesPayload$File");
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public String getReportsEndpointFilename() {
        return this.f500c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public InputStream getStream() {
        boolean z5;
        byte[] bArr = this.f498a;
        if (bArr != null && bArr.length != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            return null;
        }
        return new ByteArrayInputStream(this.f498a);
    }
}
