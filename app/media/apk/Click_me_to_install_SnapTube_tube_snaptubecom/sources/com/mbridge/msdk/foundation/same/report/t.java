package com.mbridge.msdk.foundation.same.report;

import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes3.dex */
public final class t extends com.mbridge.msdk.e.a.a.a {
    private static final AtomicInteger a = new AtomicInteger(1);
    private final byte b;

    public t(byte b) {
        this.b = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086 A[Catch: all -> 0x0067, TryCatch #2 {all -> 0x0067, blocks: (B:11:0x004d, B:13:0x005e, B:16:0x0062, B:21:0x0070, B:23:0x007d, B:26:0x0081, B:33:0x009f, B:35:0x00b7, B:32:0x009e, B:29:0x0086, B:34:0x00ad, B:20:0x006d), top: B:75:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e A[Catch: all -> 0x0067, TryCatch #2 {all -> 0x0067, blocks: (B:11:0x004d, B:13:0x005e, B:16:0x0062, B:21:0x0070, B:23:0x007d, B:26:0x0081, B:33:0x009f, B:35:0x00b7, B:32:0x009e, B:29:0x0086, B:34:0x00ad, B:20:0x006d), top: B:75:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c A[Catch: all -> 0x0102, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0102, blocks: (B:36:0x00c7, B:40:0x00d7, B:43:0x00e9, B:50:0x010c, B:53:0x0123, B:55:0x0127, B:56:0x0134), top: B:74:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0123 A[Catch: all -> 0x0102, TRY_ENTER, TryCatch #1 {all -> 0x0102, blocks: (B:36:0x00c7, B:40:0x00d7, B:43:0x00e9, B:50:0x010c, B:53:0x0123, B:55:0x0127, B:56:0x0134), top: B:74:0x00c7 }] */
    @Override // com.mbridge.msdk.e.a.a.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.mbridge.msdk.e.a.a.f a(com.mbridge.msdk.e.a.p<?> r12, java.util.Map<java.lang.String, java.lang.String> r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.t.a(com.mbridge.msdk.e.a.p, java.util.Map):com.mbridge.msdk.e.a.a.f");
    }

    private static void a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    private static void a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Exception unused) {
            }
        }
    }

    private void a(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            try {
                byteBuffer.clear();
            } catch (Exception unused) {
            }
        }
    }
}
