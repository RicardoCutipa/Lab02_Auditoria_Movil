package com.google.ads.interactivemedia.v3.internal;

import java.io.PrintStream;
/* loaded from: classes2.dex */
public final class agv {
    private static final agw a;
    private static final int b;

    /* loaded from: classes2.dex */
    public static final class a extends agw {
        @Override // com.google.ads.interactivemedia.v3.internal.agw
        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    static {
        /*
            r0 = 1
            java.lang.Integer r1 = a()     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L17
            int r2 = r1.intValue()     // Catch: java.lang.Throwable -> L15
            r3 = 19
            if (r2 < r3) goto L17
            com.google.ads.interactivemedia.v3.internal.aha r2 = new com.google.ads.interactivemedia.v3.internal.aha     // Catch: java.lang.Throwable -> L15
            r2.<init>()     // Catch: java.lang.Throwable -> L15
            goto L5d
        L15:
            r2 = move-exception
            goto L2e
        L17:
            java.lang.String r2 = "com.google.devtools.build.android.desugar.runtime.twr_disable_mimic"
            boolean r2 = java.lang.Boolean.getBoolean(r2)     // Catch: java.lang.Throwable -> L15
            r2 = r2 ^ r0
            if (r2 == 0) goto L26
            com.google.ads.interactivemedia.v3.internal.agz r2 = new com.google.ads.interactivemedia.v3.internal.agz     // Catch: java.lang.Throwable -> L15
            r2.<init>()     // Catch: java.lang.Throwable -> L15
            goto L5d
        L26:
            com.google.ads.interactivemedia.v3.internal.agv$a r2 = new com.google.ads.interactivemedia.v3.internal.agv$a     // Catch: java.lang.Throwable -> L15
            r2.<init>()     // Catch: java.lang.Throwable -> L15
            goto L5d
        L2c:
            r2 = move-exception
            r1 = 0
        L2e:
            java.io.PrintStream r3 = java.lang.System.err
            java.lang.Class<com.google.ads.interactivemedia.v3.internal.agv$a> r4 = com.google.ads.interactivemedia.v3.internal.agv.a.class
            java.lang.String r4 = r4.getName()
            int r5 = r4.length()
            int r5 = r5 + 133
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            java.lang.String r5 = "An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy "
            r6.append(r5)
            r6.append(r4)
            java.lang.String r4 = "will be used. The error is: "
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r3.println(r4)
            r2.printStackTrace(r3)
            com.google.ads.interactivemedia.v3.internal.agv$a r2 = new com.google.ads.interactivemedia.v3.internal.agv$a
            r2.<init>()
        L5d:
            com.google.ads.interactivemedia.v3.internal.agv.a = r2
            if (r1 != 0) goto L62
            goto L66
        L62:
            int r0 = r1.intValue()
        L66:
            com.google.ads.interactivemedia.v3.internal.agv.b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.agv.<clinit>():void");
    }

    public static void a(Throwable th) {
        a.a(th);
    }

    private static Integer a() {
        try {
            return (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Exception e) {
            PrintStream printStream = System.err;
            printStream.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
            e.printStackTrace(printStream);
            return null;
        }
    }
}
