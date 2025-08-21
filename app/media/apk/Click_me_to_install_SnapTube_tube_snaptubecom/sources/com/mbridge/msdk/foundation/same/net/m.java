package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
/* loaded from: classes3.dex */
public final class m {
    private static volatile AtomicInteger a = new AtomicInteger(1);
    private ExecutorService b;

    /* loaded from: classes3.dex */
    public static final class b {
        private static m a = new m();
    }

    public static m a() {
        return b.a;
    }

    private m() {
        this.b = new ThreadPoolExecutor(5, 10, 5L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.net.m.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
                newThread.setName("SocketThreadPool");
                return newThread;
            }
        }, new ThreadPoolExecutor.DiscardPolicy());
    }

    public final String a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        byte[] bArr2 = new byte[1024];
        while (true) {
            int read = gZIPInputStream.read(bArr2, 0, 1024);
            if (read > 0) {
                byteArrayOutputStream.write(bArr2, 0, read);
            } else {
                gZIPInputStream.close();
                byteArrayInputStream.close();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toString();
            }
        }
    }

    public final void a(String str, int i, String str2, boolean z, e eVar) {
        final a aVar = new a(str, i, str2, z, eVar);
        this.b.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.m.2
            @Override // java.lang.Runnable
            public final void run() {
                aVar.a();
            }
        });
    }

    /* loaded from: classes3.dex */
    public class a {
        private ByteBuffer b;
        private String c;
        private boolean d;
        private e e;
        private OutputStream f;
        private int g;
        private Socket h;
        private String i;

        public a(String str, int i, String str2, boolean z, e eVar) {
            this.c = str;
            this.g = i;
            this.i = str2;
            this.d = z;
            this.e = eVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0088 A[Catch: all -> 0x0036, TryCatch #9 {IOException -> 0x02a9, blocks: (B:103:0x029e, B:3:0x0005, B:5:0x0025, B:12:0x003a, B:14:0x0088, B:20:0x009a, B:22:0x00b0, B:31:0x0105, B:38:0x0155, B:41:0x018f, B:44:0x019d, B:55:0x01bd, B:64:0x01e5, B:74:0x0206, B:76:0x020a, B:77:0x0217, B:100:0x0297, B:96:0x0281, B:99:0x0294, B:23:0x00c2, B:25:0x00c6, B:30:0x00ef, B:28:0x00d0, B:29:0x00e9, B:15:0x008e, B:19:0x0097), top: B:130:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x008e A[Catch: all -> 0x0036, TryCatch #9 {IOException -> 0x02a9, blocks: (B:103:0x029e, B:3:0x0005, B:5:0x0025, B:12:0x003a, B:14:0x0088, B:20:0x009a, B:22:0x00b0, B:31:0x0105, B:38:0x0155, B:41:0x018f, B:44:0x019d, B:55:0x01bd, B:64:0x01e5, B:74:0x0206, B:76:0x020a, B:77:0x0217, B:100:0x0297, B:96:0x0281, B:99:0x0294, B:23:0x00c2, B:25:0x00c6, B:30:0x00ef, B:28:0x00d0, B:29:0x00e9, B:15:0x008e, B:19:0x0097), top: B:130:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00b0 A[Catch: all -> 0x0036, TryCatch #9 {IOException -> 0x02a9, blocks: (B:103:0x029e, B:3:0x0005, B:5:0x0025, B:12:0x003a, B:14:0x0088, B:20:0x009a, B:22:0x00b0, B:31:0x0105, B:38:0x0155, B:41:0x018f, B:44:0x019d, B:55:0x01bd, B:64:0x01e5, B:74:0x0206, B:76:0x020a, B:77:0x0217, B:100:0x0297, B:96:0x0281, B:99:0x0294, B:23:0x00c2, B:25:0x00c6, B:30:0x00ef, B:28:0x00d0, B:29:0x00e9, B:15:0x008e, B:19:0x0097), top: B:130:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00c2 A[Catch: all -> 0x0036, TryCatch #9 {IOException -> 0x02a9, blocks: (B:103:0x029e, B:3:0x0005, B:5:0x0025, B:12:0x003a, B:14:0x0088, B:20:0x009a, B:22:0x00b0, B:31:0x0105, B:38:0x0155, B:41:0x018f, B:44:0x019d, B:55:0x01bd, B:64:0x01e5, B:74:0x0206, B:76:0x020a, B:77:0x0217, B:100:0x0297, B:96:0x0281, B:99:0x0294, B:23:0x00c2, B:25:0x00c6, B:30:0x00ef, B:28:0x00d0, B:29:0x00e9, B:15:0x008e, B:19:0x0097), top: B:130:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0152  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0154  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x01a1  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x01b9  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a() {
            /*
                Method dump skipped, instructions count: 757
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.m.a.a():void");
        }

        private void a(String str) {
            if (this.e != null) {
                if (TextUtils.isEmpty(str)) {
                    str = "Unknown exception";
                }
                this.e.onError(new com.mbridge.msdk.foundation.same.net.b.a(13, new com.mbridge.msdk.foundation.same.net.f.c(404, str.getBytes(), null)));
            }
        }
    }
}
