package com.snaptube.premium.extractor;

import com.google.gson.JsonIOException;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import o.b03;
import o.bn1;
import o.cr3;
import o.di2;
import o.mg4;
import o.sw3;
/* loaded from: classes4.dex */
public final class ExtractorDiskCache {
    public static final ExtractorDiskCache a = new ExtractorDiskCache();
    public static bn1 b;
    public static b03 c;

    static {
        try {
            b = bn1.U(new File(di2.K(GlobalConfig.getAppContext()), "local_cache"), 1, 1, 104857600L);
        } catch (IOException unused) {
            ProductionEnv.errorLog("ExtractorDiskCache", "Failed to open DiskLruCache");
        }
        c = new b03();
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
        if (r1 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0091, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ab, code lost:
        if (r1 == null) goto L10;
     */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0058: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:23:0x0058 */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2 A[Catch: all -> 0x0077, TRY_ENTER, TryCatch #6 {, blocks: (B:3:0x0001, B:30:0x0072, B:45:0x00b2, B:46:0x00b5, B:37:0x0091), top: B:52:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.snaptube.extractor.pluginlib.models.ExtractResult a(java.lang.String r7, boolean r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.lang.String r0 = "key"
            o.cr3.f(r7, r0)     // Catch: java.lang.Throwable -> L77
            r0 = 0
            o.bn1 r1 = com.snaptube.premium.extractor.ExtractorDiskCache.b     // Catch: java.lang.Throwable -> L14 com.google.gson.JsonParseException -> L17 java.io.IOException -> L19
            if (r1 == 0) goto L1c
            java.lang.String r2 = o.mg4.d(r7)     // Catch: java.lang.Throwable -> L14 com.google.gson.JsonParseException -> L17 java.io.IOException -> L19
            o.bn1$e r1 = r1.x(r2)     // Catch: java.lang.Throwable -> L14 com.google.gson.JsonParseException -> L17 java.io.IOException -> L19
            goto L1d
        L14:
            r7 = move-exception
            goto Lb0
        L17:
            r1 = r0
            goto L79
        L19:
            r1 = r0
            goto L95
        L1c:
            r1 = r0
        L1d:
            if (r1 == 0) goto Lae
            o.wv3 r2 = new o.wv3     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            r5 = 0
            java.io.InputStream r5 = r1.a(r5)     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            o.b03 r3 = com.snaptube.premium.extractor.ExtractorDiskCache.c     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            java.lang.Class<com.snaptube.extractor.pluginlib.models.ExtractResult> r4 = com.snaptube.extractor.pluginlib.models.ExtractResult.class
            java.lang.Object r2 = r3.q(r2, r4)     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            r3 = r2
            com.snaptube.extractor.pluginlib.models.ExtractResult r3 = (com.snaptube.extractor.pluginlib.models.ExtractResult) r3     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            if (r8 == 0) goto L5a
            com.snaptube.extractor.pluginlib.models.VideoInfo r8 = r3.j()     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            if (r8 == 0) goto L5a
            java.util.List r8 = r8.getFormats()     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            if (r8 == 0) goto L5a
            java.lang.String r4 = "formats"
            o.cr3.e(r8, r4)     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            com.snaptube.premium.extractor.ExtractorDiskCache$get$1$1 r4 = new o.vu2() { // from class: com.snaptube.premium.extractor.ExtractorDiskCache$get$1$1
                static {
                    /*
                        com.snaptube.premium.extractor.ExtractorDiskCache$get$1$1 r0 = new com.snaptube.premium.extractor.ExtractorDiskCache$get$1$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT  (r0 I:com.snaptube.premium.extractor.ExtractorDiskCache$get$1$1) com.snaptube.premium.extractor.ExtractorDiskCache$get$1$1.INSTANCE com.snaptube.premium.extractor.ExtractorDiskCache$get$1$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.extractor.ExtractorDiskCache$get$1$1.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.extractor.ExtractorDiskCache$get$1$1.<init>():void");
                }

                @Override // o.vu2
                @org.jetbrains.annotations.NotNull
                public final java.lang.Boolean invoke(com.snaptube.extractor.pluginlib.models.Format r1) {
                    /*
                        r0 = this;
                        boolean r1 = r1.isPlayable()
                        r1 = r1 ^ 1
                        java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.extractor.ExtractorDiskCache$get$1$1.invoke(com.snaptube.extractor.pluginlib.models.Format):java.lang.Boolean");
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1) {
                    /*
                        r0 = this;
                        com.snaptube.extractor.pluginlib.models.Format r1 = (com.snaptube.extractor.pluginlib.models.Format) r1
                        java.lang.Boolean r1 = r0.invoke(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.extractor.ExtractorDiskCache$get$1$1.invoke(java.lang.Object):java.lang.Object");
                }
            }     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            o.av0.E(r8, r4)     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            goto L5a
        L57:
            r7 = move-exception
            r0 = r1
            goto Lb0
        L5a:
            com.snaptube.extractor.pluginlib.models.VideoInfo r8 = r3.j()     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            if (r8 == 0) goto L70
            java.util.List r8 = r8.getFormats()     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            if (r8 == 0) goto L70
            java.lang.String r3 = "formats"
            o.cr3.e(r8, r3)     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            com.snaptube.premium.extractor.ExtractorDiskCache$get$1$2 r3 = new o.vu2() { // from class: com.snaptube.premium.extractor.ExtractorDiskCache$get$1$2
                static {
                    /*
                        com.snaptube.premium.extractor.ExtractorDiskCache$get$1$2 r0 = new com.snaptube.premium.extractor.ExtractorDiskCache$get$1$2
                        r0.<init>()
                        
                        // error: 0x0005: SPUT  (r0 I:com.snaptube.premium.extractor.ExtractorDiskCache$get$1$2) com.snaptube.premium.extractor.ExtractorDiskCache$get$1$2.INSTANCE com.snaptube.premium.extractor.ExtractorDiskCache$get$1$2
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.extractor.ExtractorDiskCache$get$1$2.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.extractor.ExtractorDiskCache$get$1$2.<init>():void");
                }

                @Override // o.vu2
                @org.jetbrains.annotations.NotNull
                public final java.lang.Boolean invoke(com.snaptube.extractor.pluginlib.models.Format r1) {
                    /*
                        r0 = this;
                        java.lang.String r1 = r1.getDownloadUrl()
                        boolean r1 = o.hb9.m(r1)
                        r1 = r1 ^ 1
                        java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.extractor.ExtractorDiskCache$get$1$2.invoke(com.snaptube.extractor.pluginlib.models.Format):java.lang.Boolean");
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1) {
                    /*
                        r0 = this;
                        com.snaptube.extractor.pluginlib.models.Format r1 = (com.snaptube.extractor.pluginlib.models.Format) r1
                        java.lang.Boolean r1 = r0.invoke(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.extractor.ExtractorDiskCache$get$1$2.invoke(java.lang.Object):java.lang.Object");
                }
            }     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            o.av0.E(r8, r3)     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
        L70:
            com.snaptube.extractor.pluginlib.models.ExtractResult r2 = (com.snaptube.extractor.pluginlib.models.ExtractResult) r2     // Catch: java.lang.Throwable -> L57 com.google.gson.JsonParseException -> L79 java.io.IOException -> L95
            r1.close()     // Catch: java.lang.Throwable -> L77
            monitor-exit(r6)
            return r2
        L77:
            r7 = move-exception
            goto Lb6
        L79:
            java.lang.String r8 = "ExtractorDiskCache"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L57
            r2.<init>()     // Catch: java.lang.Throwable -> L57
            java.lang.String r3 = "Failed to get file cached : "
            r2.append(r3)     // Catch: java.lang.Throwable -> L57
            r2.append(r7)     // Catch: java.lang.Throwable -> L57
            java.lang.String r7 = r2.toString()     // Catch: java.lang.Throwable -> L57
            com.snaptube.util.ProductionEnv.errorLog(r8, r7)     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto Lae
        L91:
            r1.close()     // Catch: java.lang.Throwable -> L77
            goto Lae
        L95:
            java.lang.String r8 = "ExtractorDiskCache"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L57
            r2.<init>()     // Catch: java.lang.Throwable -> L57
            java.lang.String r3 = "Failed to get file cached : "
            r2.append(r3)     // Catch: java.lang.Throwable -> L57
            r2.append(r7)     // Catch: java.lang.Throwable -> L57
            java.lang.String r7 = r2.toString()     // Catch: java.lang.Throwable -> L57
            com.snaptube.util.ProductionEnv.errorLog(r8, r7)     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto Lae
            goto L91
        Lae:
            monitor-exit(r6)
            return r0
        Lb0:
            if (r0 == 0) goto Lb5
            r0.close()     // Catch: java.lang.Throwable -> L77
        Lb5:
            throw r7     // Catch: java.lang.Throwable -> L77
        Lb6:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L77
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.extractor.ExtractorDiskCache.a(java.lang.String, boolean):com.snaptube.extractor.pluginlib.models.ExtractResult");
    }

    public final synchronized void b(String str, ExtractResult extractResult) {
        bn1.c cVar;
        cr3.f(str, "key");
        cr3.f(extractResult, DbParams.KEY_CHANNEL_RESULT);
        sw3 sw3Var = null;
        try {
            try {
                bn1 bn1Var = b;
                if (bn1Var != null) {
                    cVar = bn1Var.v(mg4.d(str));
                } else {
                    cVar = null;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (JsonIOException unused) {
        } catch (IOException unused2) {
        } catch (Exception e) {
            e = e;
        }
        if (cVar == null) {
            return;
        }
        sw3 sw3Var2 = new sw3(new OutputStreamWriter(new BufferedOutputStream(cVar.f(0))));
        try {
            c.C(extractResult, ExtractResult.class, sw3Var2);
            sw3Var2.flush();
            cVar.e();
            try {
                sw3Var2.close();
            } catch (IOException e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (JsonIOException unused3) {
            sw3Var = sw3Var2;
            ProductionEnv.errorLog("ExtractorDiskCache", "Failed to cache from key: " + str);
            if (sw3Var != null) {
                try {
                    sw3Var.close();
                } catch (IOException e3) {
                    e = e3;
                    e.printStackTrace();
                }
            }
        } catch (IOException unused4) {
            sw3Var = sw3Var2;
            ProductionEnv.errorLog("ExtractorDiskCache", "Failed to cache from key: " + str);
            if (sw3Var != null) {
                try {
                    sw3Var.close();
                } catch (IOException e4) {
                    e = e4;
                    e.printStackTrace();
                }
            }
        } catch (Exception e5) {
            e = e5;
            sw3Var = sw3Var2;
            ProductionEnv.logException("ExtractDiskCacheError", e);
            if (sw3Var != null) {
                try {
                    sw3Var.close();
                } catch (IOException e6) {
                    e = e6;
                    e.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th = th2;
            sw3Var = sw3Var2;
            if (sw3Var != null) {
                try {
                    sw3Var.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            throw th;
        }
    }
}
