package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.k;
import com.mbridge.msdk.foundation.same.b;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class d extends com.mbridge.msdk.mbnative.controller.b {
    private static final String e = "d";
    private static Map<String, Map<Long, Object>> f = new HashMap();
    private static Map<String, Boolean> g = new HashMap();
    private static Map<String, k> h = new HashMap();
    private static Map<String, Integer> i = new HashMap();
    private static Map<String, Integer> j = new HashMap();
    private static d k = null;
    private static int u = -1;
    private static int v = -2;
    protected List<Integer> d;
    private j l;
    private com.mbridge.msdk.click.a m;
    private com.mbridge.msdk.c.k n;

    /* renamed from: o  reason: collision with root package name */
    private String f307o;
    private Map<String, Object> q;
    private List<Integer> r;
    private List<Integer> s;
    private boolean t;
    private boolean w;
    private int x;
    private int y;
    Queue<Integer> b = null;
    Queue<Long> c = null;
    private int p = 0;
    private com.mbridge.msdk.foundation.same.e.b z = new com.mbridge.msdk.foundation.same.e.b(com.mbridge.msdk.foundation.controller.c.m().c());

    /* loaded from: classes3.dex */
    public class a extends com.mbridge.msdk.mbnative.f.a.b implements com.mbridge.msdk.foundation.same.e.d {
        private int b;
        private int c;
        private int d;
        private int e;
        private int f;
        private Runnable i;
        private com.mbridge.msdk.b.a.a k;
        private List<String> g = null;
        private boolean h = false;
        private boolean j = true;

        public a(int i) {
            this.b = i;
        }

        public final void b(int i) {
            this.d = i;
        }

        public final void c(int i) {
            this.e = i;
        }

        public final void d(int i) {
            this.c = i;
        }

        public final void a(List<String> list) {
            this.g = list;
        }

        public final void b(boolean z) {
            this.j = z;
        }

        public final void a(int i) {
            this.f = i;
        }

        @Override // com.mbridge.msdk.mbnative.f.a.b
        public final void b(final List<Frame> list) {
            d.this.a(new Thread(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.d.a.4
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!a.this.h && a.this.i != null) {
                        a aVar = a.this;
                        d.this.a.removeCallbacks(aVar.i);
                    }
                    List list2 = list;
                    if (list2 != null && list2.size() > 0) {
                        for (Frame frame : list) {
                            for (CampaignEx campaignEx : frame.getCampaigns()) {
                                d dVar = d.this;
                                dVar.a(dVar.t, campaignEx);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put(Long.valueOf(System.currentTimeMillis()), list);
                        Map map = d.f;
                        if (map.containsKey("1_" + a.this.unitId)) {
                            Map map2 = d.f;
                            map2.remove("1_" + a.this.unitId);
                        }
                        Map map3 = d.f;
                        map3.put("1_" + a.this.unitId, hashMap);
                    }
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                }
            }));
        }

        public final void a(com.mbridge.msdk.b.a.a aVar) {
            this.k = aVar;
        }

        @Override // com.mbridge.msdk.foundation.same.e.d
        public final void a(boolean z) {
            this.h = z;
        }

        @Override // com.mbridge.msdk.mbnative.f.a.b
        public final void a(List<com.mbridge.msdk.foundation.same.net.d.b> list, final CampaignUnit campaignUnit) {
            d.this.w = true;
            d.this.a(true, this.k, (String) null);
            d.this.a(new Thread(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.d.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    int i;
                    int i2 = 1;
                    if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (a.this.i != null) {
                        a aVar = a.this;
                        d.this.a.removeCallbacks(aVar.i);
                    }
                    if (com.mbridge.msdk.f.b.a()) {
                        d dVar = d.this;
                    }
                    Map map = d.f;
                    if (map.containsKey("0_" + a.this.unitId)) {
                        Map map2 = d.f;
                        map2.remove("0_" + a.this.unitId);
                    }
                    if (a.this.f > 0) {
                        if (campaignUnit.ads.size() <= a.this.f) {
                            a.this.c = campaignUnit.ads.size();
                        } else {
                            a aVar2 = a.this;
                            aVar2.c = aVar2.f;
                        }
                    } else if (a.this.f == -1) {
                        a.this.c = 0;
                    } else if (a.this.f == -3) {
                        a.this.c = campaignUnit.ads.size();
                    } else if (a.this.f == -2) {
                        if (campaignUnit.getTemplate() == 3) {
                            if (a.this.e != 0) {
                                a aVar3 = a.this;
                                aVar3.c = aVar3.e;
                            }
                        } else if (a.this.d != 0) {
                            a aVar4 = a.this;
                            aVar4.c = aVar4.d;
                        }
                        if (a.this.c <= 0) {
                            a.this.c = ((Integer) d.i.get(a.this.unitId)).intValue();
                        }
                    }
                    if (campaignUnit.ads.size() < a.this.c) {
                        a.this.c = campaignUnit.ads.size();
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < campaignUnit.ads.size(); i3++) {
                        CampaignEx campaignEx = campaignUnit.ads.get(i3);
                        campaignEx.setCampaignUnitId(a.this.unitId);
                        boolean c = ai.c(com.mbridge.msdk.foundation.controller.c.m().c(), campaignEx.getPackageName());
                        d dVar2 = d.this;
                        com.mbridge.msdk.foundation.controller.c.m().c();
                        if (arrayList.size() < a.this.c && campaignEx.getOfferType() != 99) {
                            if (ai.c(campaignEx)) {
                                if (c) {
                                    i = 1;
                                } else {
                                    i = 2;
                                }
                                campaignEx.setRtinsType(i);
                            }
                            if (com.mbridge.msdk.foundation.same.b.a(com.mbridge.msdk.foundation.controller.c.m().c(), campaignEx)) {
                                arrayList.add(campaignEx);
                                if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                    arrayList2.add(campaignEx);
                                }
                            } else {
                                ai.a(a.this.unitId, campaignEx, com.mbridge.msdk.foundation.same.a.x);
                            }
                            a.a(a.this, campaignEx, null, null);
                        }
                        d dVar3 = d.this;
                        dVar3.a(dVar3.t, campaignEx);
                    }
                    a aVar5 = a.this;
                    d.a(d.this, arrayList2, aVar5.unitId);
                    if (campaignUnit.getAds().get(0) != null) {
                        i2 = campaignUnit.getAds().get(0).getType();
                    }
                    com.mbridge.msdk.mbnative.a.b<String, List<Campaign>> a = com.mbridge.msdk.mbnative.a.c.a(i2);
                    if (a != null) {
                        a.a((com.mbridge.msdk.mbnative.a.b<String, List<Campaign>>) a.this.unitId, (String) arrayList);
                    }
                    d.a(a.this.b, a.this.unitId);
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                    if (campaignUnit.getAds().get(0) != null) {
                        com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().c(), campaignUnit.getAds().get(0).getMaitve(), campaignUnit.getAds().get(0).getMaitve_src());
                    }
                }
            }));
        }

        @Override // com.mbridge.msdk.mbnative.f.a.b
        public final void a(final int i, final String str) {
            d.this.a(new Thread(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.d.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!a.this.h) {
                        if (a.this.i != null) {
                            a aVar = a.this;
                            d.this.a.removeCallbacks(aVar.i);
                        }
                        if (a.this.b() == 1 || a.this.j) {
                            a aVar2 = a.this;
                            d dVar = d.this;
                            String str2 = str;
                            int b = aVar2.b();
                            a aVar3 = a.this;
                            dVar.a(str2, b, aVar3.unitId, aVar3.placementId, aVar3.k);
                        }
                    } else if (a.this.j) {
                        a aVar4 = a.this;
                        d dVar2 = d.this;
                        String str3 = str;
                        int b2 = aVar4.b();
                        a aVar5 = a.this;
                        dVar2.a(str3, b2, aVar5.unitId, aVar5.placementId, aVar5.k);
                    }
                    if (i == -1) {
                        d.b(a.this.b, a.this.unitId);
                    }
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                }
            }));
        }

        public final void a(Runnable runnable) {
            this.i = runnable;
        }

        public static /* synthetic */ void a(a aVar, final CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.d.b bVar, final com.mbridge.msdk.foundation.same.report.d.a.a aVar2) {
            try {
                final Context c = com.mbridge.msdk.foundation.controller.c.m().c();
                com.mbridge.msdk.foundation.same.b.a(campaignEx, c, bVar, new b.a() { // from class: com.mbridge.msdk.mbnative.controller.d.a.2
                    @Override // com.mbridge.msdk.foundation.same.b.a
                    public final void a(String str, com.mbridge.msdk.foundation.same.report.d.b bVar2) {
                        com.mbridge.msdk.mbnative.e.a.a(str, bVar2, campaignEx, c, aVar2);
                    }
                });
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        private int b;
        private com.mbridge.msdk.foundation.same.e.d c;
        private int d;
        private String e;
        private String f;
        private com.mbridge.msdk.b.a.a g;
        private boolean h = false;

        public b(int i, com.mbridge.msdk.foundation.same.e.d dVar, int i2, String str, String str2) {
            this.b = i;
            this.c = dVar;
            this.d = i2;
            this.e = str;
            this.f = str2;
        }

        public final void a(boolean z) {
            this.h = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.a(true);
            int i = this.b;
            if (i != 1) {
                if (i == 2) {
                    d.this.a("REQUEST_TIMEOUT", this.d, this.e, this.f, this.g);
                    return;
                }
                return;
            }
            d.this.w = true;
            if (this.h || this.d == 1) {
                d.this.a("REQUEST_TIMEOUT", this.d, this.e, this.f, this.g);
            }
        }

        public final void a(com.mbridge.msdk.b.a.a aVar) {
            this.g = aVar;
        }

        public final void a(String str) {
            this.e = str;
        }
    }

    public d() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.a = new Handler() { // from class: com.mbridge.msdk.mbnative.controller.d.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
            }
        };
    }

    public static /* synthetic */ void a(d dVar, List list, String str) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    try {
                        int i2 = MBMediaView.f0;
                        Object invoke = com.mbridge.msdk.videocommon.download.b.class.getMethod(QuickDownloadConfigProvider.METHOD_GET_INSTANCE, null).invoke(null, null);
                        if (invoke != null) {
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, com.mbridge.msdk.videocommon.listener.a.class).invoke(invoke, com.mbridge.msdk.foundation.controller.c.m().c(), str, new CopyOnWriteArrayList(list), 1, null);
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("load", String.class).invoke(invoke, str);
                        }
                    } catch (Exception unused) {
                        ad.b(e, "please import the videocommon aar");
                    }
                }
            } catch (Exception e2) {
                ad.b(e, com.mbridge.msdk.mbnative.b.a.a(e2));
            }
        }
    }

    public static void b(int i2, String str) {
        if (h.containsKey(str)) {
            k kVar = h.get(str);
            if (i2 == 1) {
                kVar.a(0);
            } else if (i2 == 2) {
                kVar.b(0);
            }
            h.put(str, kVar);
        }
    }

    public static Map<String, k> c() {
        return h;
    }

    public static Map<String, Integer> d() {
        return i;
    }

    public static Map<String, Integer> e() {
        return j;
    }

    public static Map<String, Boolean> b() {
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02f6 A[Catch: Exception -> 0x006a, TryCatch #3 {Exception -> 0x006a, blocks: (B:3:0x0020, B:6:0x002b, B:8:0x004f, B:13:0x006d, B:16:0x0074, B:18:0x007a, B:19:0x0086, B:21:0x008a, B:23:0x009d, B:25:0x00a3, B:26:0x00af, B:28:0x00b5, B:29:0x00bd, B:31:0x00c5, B:33:0x00d3, B:35:0x00ff, B:37:0x0105, B:39:0x0119, B:40:0x0120, B:42:0x0131, B:46:0x0139, B:57:0x016a, B:59:0x017b, B:61:0x0181, B:63:0x018b, B:65:0x01a1, B:67:0x01a7, B:69:0x01af, B:70:0x01bd, B:72:0x01c1, B:73:0x01c8, B:75:0x01e1, B:76:0x01e7, B:79:0x01f1, B:81:0x01f9, B:86:0x020d, B:88:0x0229, B:90:0x022f, B:91:0x023c, B:93:0x0242, B:94:0x024e, B:96:0x0252, B:98:0x0258, B:99:0x0265, B:101:0x026b, B:102:0x0282, B:118:0x02e5, B:120:0x02f6, B:122:0x0300, B:159:0x041b, B:56:0x0163, B:22:0x009a, B:123:0x0309, B:125:0x031f, B:127:0x033a, B:129:0x0342, B:131:0x0348, B:132:0x034a, B:134:0x0358, B:135:0x035e, B:137:0x0368, B:139:0x036e, B:141:0x037a, B:143:0x0380, B:146:0x038a, B:147:0x0390, B:149:0x0396, B:151:0x03a6, B:152:0x03a9, B:153:0x03ab, B:155:0x03b1, B:47:0x0143, B:49:0x0149, B:51:0x0158, B:52:0x015a, B:54:0x0160), top: B:170:0x0020, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x031f A[Catch: all -> 0x0411, TryCatch #3 {Exception -> 0x006a, blocks: (B:3:0x0020, B:6:0x002b, B:8:0x004f, B:13:0x006d, B:16:0x0074, B:18:0x007a, B:19:0x0086, B:21:0x008a, B:23:0x009d, B:25:0x00a3, B:26:0x00af, B:28:0x00b5, B:29:0x00bd, B:31:0x00c5, B:33:0x00d3, B:35:0x00ff, B:37:0x0105, B:39:0x0119, B:40:0x0120, B:42:0x0131, B:46:0x0139, B:57:0x016a, B:59:0x017b, B:61:0x0181, B:63:0x018b, B:65:0x01a1, B:67:0x01a7, B:69:0x01af, B:70:0x01bd, B:72:0x01c1, B:73:0x01c8, B:75:0x01e1, B:76:0x01e7, B:79:0x01f1, B:81:0x01f9, B:86:0x020d, B:88:0x0229, B:90:0x022f, B:91:0x023c, B:93:0x0242, B:94:0x024e, B:96:0x0252, B:98:0x0258, B:99:0x0265, B:101:0x026b, B:102:0x0282, B:118:0x02e5, B:120:0x02f6, B:122:0x0300, B:159:0x041b, B:56:0x0163, B:22:0x009a, B:123:0x0309, B:125:0x031f, B:127:0x033a, B:129:0x0342, B:131:0x0348, B:132:0x034a, B:134:0x0358, B:135:0x035e, B:137:0x0368, B:139:0x036e, B:141:0x037a, B:143:0x0380, B:146:0x038a, B:147:0x0390, B:149:0x0396, B:151:0x03a6, B:152:0x03a9, B:153:0x03ab, B:155:0x03b1, B:47:0x0143, B:49:0x0149, B:51:0x0158, B:52:0x015a, B:54:0x0160), top: B:170:0x0020, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x041b A[Catch: Exception -> 0x006a, TRY_LEAVE, TryCatch #3 {Exception -> 0x006a, blocks: (B:3:0x0020, B:6:0x002b, B:8:0x004f, B:13:0x006d, B:16:0x0074, B:18:0x007a, B:19:0x0086, B:21:0x008a, B:23:0x009d, B:25:0x00a3, B:26:0x00af, B:28:0x00b5, B:29:0x00bd, B:31:0x00c5, B:33:0x00d3, B:35:0x00ff, B:37:0x0105, B:39:0x0119, B:40:0x0120, B:42:0x0131, B:46:0x0139, B:57:0x016a, B:59:0x017b, B:61:0x0181, B:63:0x018b, B:65:0x01a1, B:67:0x01a7, B:69:0x01af, B:70:0x01bd, B:72:0x01c1, B:73:0x01c8, B:75:0x01e1, B:76:0x01e7, B:79:0x01f1, B:81:0x01f9, B:86:0x020d, B:88:0x0229, B:90:0x022f, B:91:0x023c, B:93:0x0242, B:94:0x024e, B:96:0x0252, B:98:0x0258, B:99:0x0265, B:101:0x026b, B:102:0x0282, B:118:0x02e5, B:120:0x02f6, B:122:0x0300, B:159:0x041b, B:56:0x0163, B:22:0x009a, B:123:0x0309, B:125:0x031f, B:127:0x033a, B:129:0x0342, B:131:0x0348, B:132:0x034a, B:134:0x0358, B:135:0x035e, B:137:0x0368, B:139:0x036e, B:141:0x037a, B:143:0x0380, B:146:0x038a, B:147:0x0390, B:149:0x0396, B:151:0x03a6, B:152:0x03a9, B:153:0x03ab, B:155:0x03b1, B:47:0x0143, B:49:0x0149, B:51:0x0158, B:52:0x015a, B:54:0x0160), top: B:170:0x0020, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.util.Map<java.lang.String, java.lang.Object> r25, int r26) {
        /*
            Method dump skipped, instructions count: 1067
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(java.util.Map, int):void");
    }

    private int a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i2);
                    if (2 == jSONObject.optInt("id", 0)) {
                        return jSONObject.optInt("ad_num");
                    }
                }
            }
        } catch (Exception e2) {
            ad.b(e, com.mbridge.msdk.mbnative.b.a.a(e2));
        }
        return 0;
    }

    private void a(int i2, com.mbridge.msdk.c.k kVar, String str, String str2, com.mbridge.msdk.b.a.a aVar) {
        Queue<Integer> queue = this.b;
        if (queue == null || queue.size() <= 0) {
            return;
        }
        try {
            int intValue = this.b.poll().intValue();
            long j2 = MBridgeConstans.REQUEST_TIME_OUT;
            Queue<Long> queue2 = this.c;
            if (queue2 != null && queue2.size() > 0) {
                j2 = this.c.poll().longValue();
            }
            ad.c(e, "preload start queue adsource = " + intValue);
            a(intValue, j2, str, str2, this.q, i2, kVar, aVar);
        } catch (Throwable unused) {
            ad.b(e, "queue poll exception");
        }
    }

    private void a(int i2, long j2, String str, String str2, Map<String, Object> map, int i3, com.mbridge.msdk.c.k kVar, com.mbridge.msdk.b.a.a aVar) {
        com.mbridge.msdk.mbnative.a.b<String, List<Campaign>> a2;
        if (i2 != 1 && (a2 = com.mbridge.msdk.mbnative.a.c.a(i2)) != null) {
            List<Campaign> b2 = a2.b(str, this.y);
            if (b2 != null && b2.size() > 0) {
                a(true, aVar, (String) null);
                return;
            }
        }
        if (i2 == 1) {
            a(i2, j2, i3, kVar, str, str2, true, aVar);
        } else if (i2 != 2) {
            a(i2, j2, i3, kVar, str, str2, aVar, false);
        } else {
            a(2, j2, i3, kVar, str, str2, aVar, false);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:103:0x0239
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    @Override // com.mbridge.msdk.mbnative.controller.b
    public final void a(int r25, long r26, int r28, com.mbridge.msdk.c.k r29, java.lang.String r30, java.lang.String r31, com.mbridge.msdk.b.a.a r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(int, long, int, com.mbridge.msdk.c.k, java.lang.String, java.lang.String, com.mbridge.msdk.b.a.a, boolean):void");
    }

    public static void a(int i2, String str) {
        k kVar;
        if (h.containsKey(str)) {
            kVar = h.get(str);
        } else {
            kVar = new k();
        }
        int intValue = i.get(str).intValue();
        int intValue2 = j.containsKey(str) ? j.get(str).intValue() : 1;
        if (i2 == 1) {
            int a2 = intValue + kVar.a();
            kVar.a(a2 <= intValue2 ? a2 : 0);
        } else if (i2 == 2) {
            int b2 = intValue + kVar.b();
            kVar.b(b2 <= intValue2 ? b2 : 0);
        }
        h.put(str, kVar);
    }

    public final void a(String str, int i2, String str2, String str3, com.mbridge.msdk.b.a.a aVar) {
        Log.e(e, str);
        try {
            Queue<Integer> queue = this.b;
            if (queue != null) {
                if (queue.size() > 0) {
                }
                a(false, aVar, str);
            }
            if (this.b != null) {
                a(i2, this.n, str2, str3, aVar);
                return;
            }
            a(false, aVar, str);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public static Map<String, Map<Long, Object>> a() {
        return f;
    }

    public final void a(boolean z, com.mbridge.msdk.b.a.a aVar, String str) {
        if (z) {
            if (aVar == null || aVar.a()) {
                return;
            }
            aVar.a(true);
            aVar.onPreloadSucceed();
        } else if (aVar == null || aVar.a()) {
        } else {
            aVar.a(true);
            aVar.onPreloadFaild(str);
        }
    }

    public final void a(boolean z, Campaign campaign) {
        if (campaign == null) {
            return;
        }
        if (z && campaign.getIconDrawable() == null) {
            campaign.loadIconUrlAsyncWithBlock(null);
        }
        if (z && campaign.getBigDrawable() == null) {
            campaign.loadImageUrlAsyncWithBlock(null);
        }
    }

    public final void a(Thread thread) {
        if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD) {
            thread.run();
        } else {
            thread.start();
        }
    }
}
