package com.bytedance.sdk.openadsdk.mediation.YB;

import android.content.Context;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
/* loaded from: classes.dex */
public class rkJ implements Thread.UncaughtExceptionHandler {
    private Thread.UncaughtExceptionHandler EW = Thread.getDefaultUncaughtExceptionHandler();
    private String NP;

    private rkJ() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        NP();
    }

    public static rkJ EW() {
        return new rkJ();
    }

    private void NP() {
        Context EW = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
        if (EW == null) {
            return;
        }
        try {
            File file = new File(EW.getFilesDir(), "TTCache");
            file.mkdirs();
            this.NP = file.getPath();
        } catch (Throwable unused) {
        }
    }

    private void lc() {
        try {
            com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().jio();
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        boolean z = false;
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String stringWriter2 = stringWriter.toString();
            if (stringWriter2 != null) {
                z = stringWriter2.contains("com.bytedance.sdk.openadsdk.mediation");
            }
        } catch (Throwable unused) {
        }
        if (z) {
            EW(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.EW;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.io.OutputStream, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.OutputStream, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.Properties] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(java.lang.Thread r19, java.lang.Throwable r20) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.YB.rkJ.EW(java.lang.Thread, java.lang.Throwable):void");
    }
}
