package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.lang.reflect.Method;
/* loaded from: classes2.dex */
public class KW implements Thread.UncaughtExceptionHandler {
    public static volatile boolean EW;
    private final Thread.UncaughtExceptionHandler NP = Thread.getDefaultUncaughtExceptionHandler();
    private String lc;

    private KW() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        NP();
    }

    public static KW EW() {
        return new KW();
    }

    private void NP() {
        Context EW2 = com.bytedance.sdk.openadsdk.core.PS.EW();
        if (EW2 == null) {
            return;
        }
        try {
            File file = new File(EW2.getFilesDir(), "TTCache");
            file.mkdirs();
            this.lc = file.getPath();
        } catch (Throwable unused) {
        }
    }

    private void lc() {
        try {
            Method EW2 = com.bytedance.sdk.component.utils.fH.EW("com.bytedance.sdk.openadsdk.TTC2Proxy", "a", Context.class);
            if (EW2 != null) {
                EW2.invoke(null, com.bytedance.sdk.openadsdk.core.PS.EW());
            }
        } catch (Throwable unused) {
        }
        try {
            Method EW3 = com.bytedance.sdk.component.utils.fH.EW("com.bytedance.sdk.openadsdk.TTC3Proxy", "a", Context.class);
            if (EW3 != null) {
                EW3.invoke(null, com.bytedance.sdk.openadsdk.core.PS.EW());
            }
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.settings.dms.YeO().EW();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.component.adexpress.EW.NP.NP.NP();
        } catch (Throwable unused4) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        EW = true;
        boolean z = false;
        com.bytedance.sdk.component.dZO.bTk.EW(false);
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String stringWriter2 = stringWriter.toString();
            if (stringWriter2 != null) {
                z = stringWriter2.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (z) {
            EW(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.NP;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.OutputStream, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.OutputStream, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.Properties] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(java.lang.Thread r19, java.lang.Throwable r20) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.KW.EW(java.lang.Thread, java.lang.Throwable):void");
    }
}
