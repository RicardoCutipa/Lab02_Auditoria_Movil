package o;

import android.content.Context;
import java.io.File;
import java.util.Locale;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes2.dex */
public final class hz3 {
    public static final hz3 a = new hz3();
    public static final String[] b = {"ar", "en", "es", "fr", "pt"};
    public static volatile Map c = kotlin.collections.d.g();

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a A[Catch: all -> 0x002c, TryCatch #2 {, blocks: (B:4:0x0003, B:5:0x0016, B:15:0x002e, B:17:0x004a, B:23:0x006a, B:25:0x0070, B:28:0x0079, B:30:0x007d, B:35:0x0087, B:21:0x0053, B:8:0x001e, B:10:0x0024), top: B:46:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079 A[Catch: all -> 0x002c, TryCatch #2 {, blocks: (B:4:0x0003, B:5:0x0016, B:15:0x002e, B:17:0x004a, B:23:0x006a, B:25:0x0070, B:28:0x0079, B:30:0x007d, B:35:0x0087, B:21:0x0053, B:8:0x001e, B:10:0x0024), top: B:46:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized void e(android.content.Context r11, java.util.Locale r12, java.lang.String r13, java.lang.String[] r14, o.pb3 r15) {
        /*
            java.lang.Class<o.hz3> r0 = o.hz3.class
            monitor-enter(r0)
            java.lang.String r1 = "context"
            o.cr3.f(r11, r1)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r1 = "locale"
            o.cr3.f(r12, r1)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r1 = "versionCode"
            o.cr3.f(r13, r1)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r1 = r12.getLanguage()     // Catch: java.lang.Throwable -> L9b
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2c
            r4 = 1
            if (r14 != 0) goto L1e
            goto L2e
        L1e:
            boolean r14 = kotlin.collections.ArraysKt___ArraysKt.s(r14, r1)     // Catch: java.lang.Throwable -> L2c
            if (r14 != r4) goto L2e
            java.util.Map r11 = kotlin.collections.d.g()     // Catch: java.lang.Throwable -> L2c
            o.hz3.c = r11     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r0)
            return
        L2c:
            r11 = move-exception
            goto L8d
        L2e:
            java.io.File r14 = new java.io.File     // Catch: java.lang.Throwable -> L2c
            java.io.File r1 = r11.getFilesDir()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r5 = "lang"
            r14.<init>(r1, r5)     // Catch: java.lang.Throwable -> L2c
            o.hz3 r1 = o.hz3.a     // Catch: java.lang.Throwable -> L2c
            r1.a(r14, r13)     // Catch: java.lang.Throwable -> L2c
            java.io.File r5 = new java.io.File     // Catch: java.lang.Throwable -> L2c
            r5.<init>(r14, r13)     // Catch: java.lang.Throwable -> L2c
            java.util.Map r13 = r1.d(r5, r12, r15)     // Catch: java.lang.Throwable -> L2c
            r14 = 0
            if (r13 == 0) goto L53
            boolean r6 = r13.isEmpty()     // Catch: java.lang.Throwable -> L2c
            if (r6 == 0) goto L51
            goto L53
        L51:
            r10 = 0
            goto L68
        L53:
            o.lz3 r13 = o.lz3.a     // Catch: java.lang.Throwable -> L2c
            java.lang.String r6 = "lang.st"
            java.lang.String r7 = r5.getAbsolutePath()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r8 = "outFileFolder.absolutePath"
            o.cr3.e(r7, r8)     // Catch: java.lang.Throwable -> L2c
            r13.d(r11, r6, r7)     // Catch: java.lang.Throwable -> L2c
            java.util.Map r13 = r1.d(r5, r12, r15)     // Catch: java.lang.Throwable -> L2c
            r10 = 1
        L68:
            if (r13 != 0) goto L6f
            java.util.Map r11 = kotlin.collections.d.g()     // Catch: java.lang.Throwable -> L2c
            goto L70
        L6f:
            r11 = r13
        L70:
            o.hz3.c = r11     // Catch: java.lang.Throwable -> L2c
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2c
            if (r15 != 0) goto L79
            goto L99
        L79:
            long r7 = r5 - r2
            if (r13 == 0) goto L86
            boolean r11 = r13.isEmpty()     // Catch: java.lang.Throwable -> L2c
            if (r11 == 0) goto L84
            goto L86
        L84:
            r9 = 1
            goto L87
        L86:
            r9 = 0
        L87:
            r5 = r15
            r6 = r12
            r5.b(r6, r7, r9, r10)     // Catch: java.lang.Throwable -> L2c
            goto L99
        L8d:
            java.util.Map r13 = kotlin.collections.d.g()     // Catch: java.lang.Throwable -> L9b
            o.hz3.c = r13     // Catch: java.lang.Throwable -> L9b
            if (r15 != 0) goto L96
            goto L99
        L96:
            r15.a(r12, r11)     // Catch: java.lang.Throwable -> L9b
        L99:
            monitor-exit(r0)
            return
        L9b:
            r11 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9b
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: o.hz3.e(android.content.Context, java.util.Locale, java.lang.String, java.lang.String[], o.pb3):void");
    }

    public static /* synthetic */ void f(Context context, Locale locale, String str, String[] strArr, pb3 pb3Var, int i, Object obj) {
        if ((i & 8) != 0) {
            strArr = b;
        }
        if ((i & 16) != 0) {
            pb3Var = null;
        }
        e(context, locale, str, strArr, pb3Var);
    }

    public final void a(File file, String str) {
        if (!file.exists()) {
            return;
        }
        String[] list = file.list();
        String str2 = null;
        if (list != null) {
            int length = list.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = list[i];
                if (cr3.a(str3, str)) {
                    str2 = str3;
                    break;
                }
                i++;
            }
        }
        if (str2 == null || wq7.A(str2)) {
            lz3.a.b(file);
        }
    }

    public final Map b() {
        return c;
    }

    public final File c(File file, String str, String str2) {
        String[] list;
        File[] listFiles;
        if (!file.exists() || (list = file.list()) == null || list.length == 0) {
            return null;
        }
        if ((cr3.a(str, "zh") && (cr3.a(str2, "HK") || cr3.a(str2, "TW"))) || (listFiles = file.listFiles()) == null) {
            return null;
        }
        for (File file2 : listFiles) {
            String name = file2.getName();
            cr3.e(name, "it.name");
            if (cr3.a(StringsKt__StringsKt.C0(name, new String[]{"_"}, false, 0, 6, null).get(0), str)) {
                return file2;
            }
        }
        return null;
    }

    public final Map d(File file, Locale locale, pb3 pb3Var) {
        String language = locale.getLanguage();
        cr3.e(language, "locale.language");
        String country = locale.getCountry();
        cr3.e(country, "locale.country");
        File c2 = c(file, language, country);
        if (c2 != null) {
            return k69.a.a(locale, c2, pb3Var);
        }
        return null;
    }
}
