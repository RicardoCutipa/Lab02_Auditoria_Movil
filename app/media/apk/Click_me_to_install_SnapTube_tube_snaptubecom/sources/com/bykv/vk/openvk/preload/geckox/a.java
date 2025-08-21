package com.bykv.vk.openvk.preload.geckox;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
/* loaded from: classes.dex */
public final class a {
    private final List<String> a = new ArrayList();
    private com.bykv.vk.openvk.preload.falconx.a.a b = new com.bykv.vk.openvk.preload.falconx.a.a();
    private Queue<String> c = new LinkedBlockingQueue();
    private b d;
    private File e;

    private a(b bVar) {
        this.d = bVar;
        File l = bVar.l();
        this.e = l;
        l.mkdirs();
        com.bykv.vk.openvk.preload.geckox.statistic.b.a(this, this.d);
    }

    public static /* synthetic */ void d(a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(aVar.d.e());
        try {
            String a = com.bykv.vk.openvk.preload.geckox.c.b.a().b().a(new com.bykv.vk.openvk.preload.geckox.a.c(arrayList));
            if (aVar.c.size() < 10) {
                aVar.c.add(a);
            }
        } catch (Throwable unused) {
        }
    }

    public static a a(b bVar) {
        List<String> e = bVar.e();
        if (e != null && !e.isEmpty()) {
            return new a(bVar);
        }
        throw new IllegalArgumentException("access key empty");
    }

    private boolean b(Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        if (map != null && !map.isEmpty()) {
            List<String> e = this.d.e();
            for (Map.Entry<String, List<CheckRequestBodyModel.TargetChannel>> entry : map.entrySet()) {
                boolean z = false;
                for (String str : e) {
                    if (TextUtils.equals(str, entry.getKey())) {
                        z = true;
                    }
                }
                if (!z) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean a() {
        List<String> d = this.d.d();
        List<String> e = this.d.e();
        if (d == null || d.isEmpty() || e == null || e.isEmpty()) {
            return false;
        }
        for (String str : e) {
            boolean z = false;
            for (String str2 : d) {
                if (TextUtils.equals(str, str2)) {
                    z = true;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public final void a(Class<? extends d<?, ?>> cls, com.bykv.vk.openvk.preload.b.b.a aVar) {
        this.b.a(cls, aVar);
    }

    public final void a(final Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        if (!TextUtils.isEmpty("default")) {
            if (a()) {
                if (b(map)) {
                    b.h().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.1
                        private /* synthetic */ com.bykv.vk.openvk.preload.geckox.e.a.a b = null;
                        private /* synthetic */ Map c = null;

                        /* JADX WARN: Code restructure failed: missing block: B:21:0x00cf, code lost:
                            if (r1 == null) goto L8;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:23:0x00d2, code lost:
                            com.bykv.vk.openvk.preload.geckox.a.d(r7.e);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:24:0x00d7, code lost:
                            return;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:7:0x006c, code lost:
                            if (r1 != null) goto L7;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:8:0x006e, code lost:
                            r1.a();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:9:0x0071, code lost:
                            r7.e.d.n().upload("download_gecko_end", r7.e.d.f());
                         */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                r7 = this;
                                java.lang.String r0 = "download_gecko_end"
                                com.bykv.vk.openvk.preload.geckox.a r1 = com.bykv.vk.openvk.preload.geckox.a.this
                                com.bykv.vk.openvk.preload.geckox.b r1 = com.bykv.vk.openvk.preload.geckox.a.a(r1)
                                com.bykv.vk.openvk.preload.geckox.a.a.a r1 = r1.b()
                                if (r1 == 0) goto L3e
                                com.bykv.vk.openvk.preload.geckox.a r1 = com.bykv.vk.openvk.preload.geckox.a.this
                                com.bykv.vk.openvk.preload.geckox.b r1 = com.bykv.vk.openvk.preload.geckox.a.a(r1)
                                com.bykv.vk.openvk.preload.geckox.a.a.a r1 = r1.b()
                                com.bykv.vk.openvk.preload.geckox.a.a.b r1 = r1.a()
                                com.bykv.vk.openvk.preload.geckox.a r2 = com.bykv.vk.openvk.preload.geckox.a.this
                                com.bykv.vk.openvk.preload.geckox.b r2 = com.bykv.vk.openvk.preload.geckox.a.a(r2)
                                com.bykv.vk.openvk.preload.geckox.a.a.a r2 = r2.b()
                                com.bykv.vk.openvk.preload.geckox.a r3 = com.bykv.vk.openvk.preload.geckox.a.this
                                com.bykv.vk.openvk.preload.geckox.b r3 = com.bykv.vk.openvk.preload.geckox.a.a(r3)
                                java.io.File r3 = r3.l()
                                com.bykv.vk.openvk.preload.geckox.a r4 = com.bykv.vk.openvk.preload.geckox.a.this
                                com.bykv.vk.openvk.preload.geckox.b r4 = com.bykv.vk.openvk.preload.geckox.a.a(r4)
                                java.util.List r4 = r4.e()
                                r1.a(r2, r3, r4)
                                goto L3f
                            L3e:
                                r1 = 0
                            L3f:
                                com.bykv.vk.openvk.preload.geckox.a r2 = com.bykv.vk.openvk.preload.geckox.a.this     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                com.bykv.vk.openvk.preload.geckox.b r2 = com.bykv.vk.openvk.preload.geckox.a.a(r2)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                r3.<init>()     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                r2.a(r3)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                com.bykv.vk.openvk.preload.geckox.a r2 = com.bykv.vk.openvk.preload.geckox.a.this     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                java.io.File r2 = com.bykv.vk.openvk.preload.geckox.a.b(r2)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                com.bykv.vk.openvk.preload.geckox.a r3 = com.bykv.vk.openvk.preload.geckox.a.this     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                com.bykv.vk.openvk.preload.geckox.b r3 = com.bykv.vk.openvk.preload.geckox.a.a(r3)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                com.bykv.vk.openvk.preload.geckox.a r4 = com.bykv.vk.openvk.preload.geckox.a.this     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                com.bykv.vk.openvk.preload.falconx.a.a r4 = com.bykv.vk.openvk.preload.geckox.a.c(r4)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                java.util.Map r5 = r3     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                java.lang.String r6 = r2     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                com.bykv.vk.openvk.preload.b.b r2 = com.bykv.vk.openvk.preload.geckox.g.a.a(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                java.lang.String r3 = r2     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                r2.a(r3)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
                                if (r1 == 0) goto L71
                            L6e:
                                r1.a()
                            L71:
                                com.bykv.vk.openvk.preload.geckox.a r1 = com.bykv.vk.openvk.preload.geckox.a.this
                                com.bykv.vk.openvk.preload.geckox.b r1 = com.bykv.vk.openvk.preload.geckox.a.a(r1)
                                com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor r1 = r1.n()
                                com.bykv.vk.openvk.preload.geckox.a r2 = com.bykv.vk.openvk.preload.geckox.a.this
                                com.bykv.vk.openvk.preload.geckox.b r2 = com.bykv.vk.openvk.preload.geckox.a.a(r2)
                                org.json.JSONObject r2 = r2.f()
                                r1.upload(r0, r2)
                                goto Ld2
                            L89:
                                r2 = move-exception
                                goto L8d
                            L8b:
                                r2 = move-exception
                                goto Laa
                            L8d:
                                if (r1 == 0) goto L92
                                r1.a()
                            L92:
                                com.bykv.vk.openvk.preload.geckox.a r1 = com.bykv.vk.openvk.preload.geckox.a.this
                                com.bykv.vk.openvk.preload.geckox.b r1 = com.bykv.vk.openvk.preload.geckox.a.a(r1)
                                com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor r1 = r1.n()
                                com.bykv.vk.openvk.preload.geckox.a r3 = com.bykv.vk.openvk.preload.geckox.a.this
                                com.bykv.vk.openvk.preload.geckox.b r3 = com.bykv.vk.openvk.preload.geckox.a.a(r3)
                                org.json.JSONObject r3 = r3.f()
                                r1.upload(r0, r3)
                                throw r2
                            Laa:
                                org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lce
                                r3.<init>()     // Catch: java.lang.Throwable -> Lce
                                java.lang.String r4 = "success"
                                r5 = 0
                                r3.put(r4, r5)     // Catch: java.lang.Throwable -> Lce
                                java.lang.String r4 = "msg"
                                java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> Lce
                                r3.put(r4, r2)     // Catch: java.lang.Throwable -> Lce
                                java.lang.String r2 = "code"
                                r4 = 2
                                r3.put(r2, r4)     // Catch: java.lang.Throwable -> Lce
                                com.bykv.vk.openvk.preload.geckox.a r2 = com.bykv.vk.openvk.preload.geckox.a.this     // Catch: java.lang.Throwable -> Lce
                                com.bykv.vk.openvk.preload.geckox.b r2 = com.bykv.vk.openvk.preload.geckox.a.a(r2)     // Catch: java.lang.Throwable -> Lce
                                r2.a(r3)     // Catch: java.lang.Throwable -> Lce
                                goto Lcf
                            Lce:
                            Lcf:
                                if (r1 == 0) goto L71
                                goto L6e
                            Ld2:
                                com.bykv.vk.openvk.preload.geckox.a r0 = com.bykv.vk.openvk.preload.geckox.a.this
                                com.bykv.vk.openvk.preload.geckox.a.d(r0)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.a.AnonymousClass1.run():void");
                        }
                    });
                    return;
                }
                throw new IllegalArgumentException("target keys not in deployments keys");
            }
            throw new IllegalArgumentException("deployments keys not in local keys");
        }
        throw new IllegalArgumentException("groupType == null");
    }
}
