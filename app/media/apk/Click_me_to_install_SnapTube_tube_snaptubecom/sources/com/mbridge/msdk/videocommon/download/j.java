package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.k;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.an;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.videocommon.download.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
/* loaded from: classes3.dex */
public final class j {
    private com.mbridge.msdk.videocommon.listener.a e;
    private ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> g;
    private Context j;
    private ExecutorService k;
    private String m;
    private com.mbridge.msdk.videocommon.d.c n;
    private int p;
    private i q;
    private boolean r;
    private List<CampaignEx> c = new ArrayList();
    private boolean d = true;
    private String f = "";
    private c h = new c() { // from class: com.mbridge.msdk.videocommon.download.j.1
        @Override // com.mbridge.msdk.videocommon.download.c
        public final void a(long j, int i) {
            if (i == 5 || i == 4) {
                j.this.d = true;
                j.this.a();
            }
            if (i == 2) {
                j.this.d = true;
            }
        }
    };
    private CopyOnWriteArrayList<Map<String, a>> i = new CopyOnWriteArrayList<>();
    private long l = 3600;

    /* renamed from: o  reason: collision with root package name */
    private int f345o = 1;
    k a = null;
    k b = null;

    public j(Context context, List<CampaignEx> list, ExecutorService executorService, String str, int i) {
        this.p = 1;
        try {
            boolean a = h.a.a.a(i);
            this.r = a;
            if (a) {
                this.m = str;
                this.p = i;
                this.q = new i(list, str, i);
                return;
            }
        } catch (Exception unused) {
            this.q = null;
            this.r = false;
        }
        this.j = com.mbridge.msdk.foundation.controller.c.m().c();
        List<CampaignEx> list2 = this.c;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        this.k = executorService;
        this.m = str;
        this.p = i;
        b(this.c);
    }

    private void d() {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
        if ((this.r && this.q != null) || af.a().a("u_n_c_e_d", true) || (copyOnWriteArrayList = this.i) == null) {
            return;
        }
        try {
            synchronized (copyOnWriteArrayList) {
                long currentTimeMillis = System.currentTimeMillis();
                int i = 0;
                while (i < this.i.size()) {
                    Map<String, a> map = this.i.get(i);
                    for (Map.Entry<String, a> entry : map.entrySet()) {
                        a value = entry.getValue();
                        if (value != null) {
                            if (currentTimeMillis - value.g() > this.l * 1000 && value.k() == 1) {
                                value.b(MBridgeError.ERROR_MESSAGE_DOWNLOAD_DOWNLOAD_TIMEOUT);
                                value.a(this.f345o);
                                value.s();
                                this.i.remove(map);
                                i--;
                            }
                            if (value.k() != 1 && value.k() != 5 && value.k() != 0) {
                                value.s();
                                this.i.remove(map);
                                i--;
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void e() {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList = this.i;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    int i = 0;
                    while (i < this.i.size()) {
                        Map<String, a> map = this.i.get(i);
                        for (Map.Entry<String, a> entry : map.entrySet()) {
                            a value = entry.getValue();
                            if (value != null && value.l() != null && value.f()) {
                                value.r();
                                this.i.remove(map);
                                i--;
                            }
                        }
                        i++;
                    }
                }
            } catch (Throwable unused) {
                ad.b("UnitCacheCtroller", "cleanDisplayTask ERROR");
            }
        }
    }

    private void f(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                com.mbridge.msdk.foundation.same.report.d.d dVar = new com.mbridge.msdk.foundation.same.report.d.d();
                dVar.a("cache", 1);
                dVar.a(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(b(campaignEx)));
                if (b(campaignEx) == 100) {
                    dVar.a("resumed_breakpoint", MBridgeConstans.API_REUQEST_CATEGORY_APP);
                } else {
                    dVar.a("resumed_breakpoint", "1");
                }
                dVar.a("resource_type", 4);
                dVar.a("scenes", "1");
                dVar.a("url", campaignEx.getVideoUrlEncode());
                com.mbridge.msdk.foundation.same.report.d.c.a().a("m_download_start", campaignEx, dVar);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    public final CopyOnWriteArrayList<Map<String, a>> c() {
        i iVar;
        if (this.r && (iVar = this.q) != null) {
            return iVar.d();
        }
        return this.i;
    }

    private void b(List<CampaignEx> list) {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
        if (list == null || list.size() == 0) {
            return;
        }
        if (list.get(0) != null) {
            this.f = list.get(0).getCurrentLocalRid();
        }
        e();
        d();
        int i = this.p;
        if (i != 1) {
            if (i != 287) {
                if (i == 298) {
                    k b = com.mbridge.msdk.c.h.a().b(com.mbridge.msdk.foundation.controller.c.m().k(), this.m);
                    this.b = b;
                    if (b == null) {
                        this.b = com.mbridge.msdk.c.h.a().a(com.mbridge.msdk.foundation.controller.c.m().k(), this.m);
                    }
                    k kVar = this.b;
                    if (kVar != null) {
                        this.l = kVar.j();
                        this.f345o = this.b.k();
                    }
                } else if (i != 94) {
                    if (i == 95) {
                        try {
                            if (!TextUtils.isEmpty(this.m)) {
                                k d = com.mbridge.msdk.c.h.a().d(com.mbridge.msdk.foundation.controller.c.m().k(), this.m);
                                if (d == null) {
                                    d = k.e(this.m);
                                }
                                if (d != null) {
                                    this.l = d.j();
                                    this.f345o = d.k();
                                }
                            }
                        } catch (Exception unused) {
                            ad.b("UnitCacheCtroller", "make sure your had put feeds jar into your project");
                            return;
                        }
                    }
                }
            }
            try {
                com.mbridge.msdk.videocommon.d.a b2 = com.mbridge.msdk.videocommon.d.b.a().b();
                if (b2 == null) {
                    com.mbridge.msdk.videocommon.d.b.a().c();
                }
                if (b2 != null) {
                    this.l = b2.g();
                }
                if (!TextUtils.isEmpty(this.m)) {
                    this.n = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.c.m().k(), this.m);
                }
                com.mbridge.msdk.videocommon.d.c cVar = this.n;
                if (cVar != null) {
                    this.f345o = cVar.w();
                }
            } catch (Exception unused2) {
                ad.b("UnitCacheCtroller", "make sure your had put reward jar into your project");
                return;
            }
        } else {
            try {
                if (!TextUtils.isEmpty(this.m)) {
                    k d2 = com.mbridge.msdk.c.h.a().d(com.mbridge.msdk.foundation.controller.c.m().k(), this.m);
                    this.a = d2;
                    if (d2 == null) {
                        this.a = k.d(this.m);
                    }
                    k kVar2 = this.a;
                    if (kVar2 != null) {
                        this.l = kVar2.j();
                        this.f345o = this.a.k();
                    }
                }
            } catch (Exception unused3) {
                ad.b("UnitCacheCtroller", "make sure your had put native video jar into your project");
                return;
            }
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx = list.get(i2);
            if (campaignEx != null) {
                int i3 = this.p;
                String str = (i3 != 94 && i3 != 287) ? campaignEx.getId() + campaignEx.getVideoUrlEncode() + campaignEx.getBidToken() : campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode();
                if ((c(campaignEx) || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) && (copyOnWriteArrayList = this.i) != null) {
                    synchronized (copyOnWriteArrayList) {
                        int i4 = 0;
                        while (true) {
                            try {
                                if (i4 < this.i.size()) {
                                    Map<String, a> map = this.i.get(i4);
                                    if (map == null || !map.containsKey(str)) {
                                        i4++;
                                    } else {
                                        a aVar = map.get(str);
                                        if (aVar != null) {
                                            aVar.a(campaignEx);
                                            aVar.a(this.f345o);
                                            aVar.e(false);
                                            map.remove(str);
                                            map.put(str, aVar);
                                            this.i.set(i4, map);
                                        }
                                        f(campaignEx);
                                    }
                                } else {
                                    a aVar2 = new a(this.j, campaignEx, this.m, this.f345o);
                                    aVar2.a(this.f345o);
                                    aVar2.d(this.p);
                                    HashMap hashMap = new HashMap();
                                    hashMap.put(str, aVar2);
                                    this.i.add(hashMap);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        List<CampaignEx> list2 = this.c;
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        this.c.clear();
    }

    public final void a(com.mbridge.msdk.videocommon.listener.a aVar) {
        i iVar;
        if (this.r && (iVar = this.q) != null) {
            iVar.a(aVar);
        } else {
            this.e = aVar;
        }
    }

    private boolean c(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                return campaignEx.getPlayable_ads_without_video() == 2;
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                    return false;
                }
                return false;
            }
        }
        return false;
    }

    public final void a(String str, com.mbridge.msdk.videocommon.listener.a aVar) {
        i iVar;
        if (this.r && (iVar = this.q) != null) {
            iVar.a(str, aVar);
            return;
        }
        if (this.g == null) {
            this.g = new ConcurrentHashMap<>();
        }
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.g.put(str, aVar);
    }

    public final void a(List<CampaignEx> list) {
        i iVar;
        if (this.r && (iVar = this.q) != null) {
            iVar.a(list);
            return;
        }
        List<CampaignEx> list2 = this.c;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        b(this.c);
    }

    private int e(CampaignEx campaignEx) {
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.b == null) {
                    this.b = com.mbridge.msdk.c.h.a().c(com.mbridge.msdk.foundation.controller.c.m().k(), this.m);
                }
                return this.b.p();
            } else if (campaignEx.getAdType() == 42) {
                return d(null);
            } else {
                if (this.n == null) {
                    this.n = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.c.m().k(), this.m, false);
                }
                return this.n.r();
            }
        } catch (Throwable th) {
            ad.a("UnitCacheCtroller", th.getMessage(), th);
            return 100;
        }
    }

    public final void a(CampaignEx campaignEx) {
        i iVar;
        if (this.r && (iVar = this.q) != null) {
            iVar.a(campaignEx);
            return;
        }
        List<CampaignEx> list = this.c;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        b(this.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x01f1, code lost:
        if (r29 != 94) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e8, code lost:
        if (r15.isBidCampaign() == false) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.mbridge.msdk.videocommon.download.a> a(java.lang.String r28, int r29, boolean r30, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r31, boolean r32, com.mbridge.msdk.foundation.same.report.d.d r33) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.j.a(java.lang.String, int, boolean, java.util.List, boolean, com.mbridge.msdk.foundation.same.report.d.d):java.util.List");
    }

    private int d(CampaignEx campaignEx) {
        try {
            k kVar = this.a;
            if (kVar != null) {
                return kVar.p();
            }
            return 100;
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                ad.b("UnitCacheCtroller", e.getMessage());
                return 100;
            }
            return 100;
        }
    }

    public j(Context context, CampaignEx campaignEx, ExecutorService executorService, String str, int i) {
        this.p = 1;
        try {
            boolean a = h.a.a.a(i);
            this.r = a;
            if (a) {
                this.m = str;
                this.p = i;
                this.q = new i(campaignEx, str, i);
                return;
            }
        } catch (Exception unused) {
            this.q = null;
            this.r = false;
        }
        this.j = com.mbridge.msdk.foundation.controller.c.m().c();
        List<CampaignEx> list = this.c;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        this.k = executorService;
        this.m = str;
        this.p = i;
        b(this.c);
    }

    private int b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (campaignEx.getReady_rate() != -1) {
                return campaignEx.getReady_rate();
            }
            return e(campaignEx);
        }
        return -1;
    }

    private boolean b(String str, CampaignEx campaignEx) {
        if (campaignEx.isMraid() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (campaignEx.getLoadTimeoutState() != 1 || c(campaignEx)) {
            if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
                return an.b(H5DownLoadManager.getInstance().getH5ResAddress(str)) || an.b(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str));
            }
            ad.c("UnitCacheCtroller", "Is not check endCard download status : " + str);
            return true;
        }
        return true;
    }

    public final a b(int i, boolean z) {
        i iVar;
        if (this.r && (iVar = this.q) != null) {
            return iVar.c();
        }
        try {
            return a(i, z);
        } catch (Throwable th) {
            ad.a("UnitCacheCtroller", th.getMessage(), th);
            return null;
        }
    }

    public final void b() {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
        if ((!this.r || this.q == null) && (copyOnWriteArrayList = this.i) != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    Iterator<Map<String, a>> it2 = this.i.iterator();
                    while (it2.hasNext()) {
                        Map<String, a> next = it2.next();
                        if (next != null) {
                            for (Map.Entry<String, a> entry : next.entrySet()) {
                                a value = entry.getValue();
                                if (value != null && value.k() == 1) {
                                    value.b("playing and stop download");
                                    value.s();
                                    this.i.remove(next);
                                    return;
                                }
                            }
                            continue;
                        }
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    ad.b("UnitCacheCtroller", th.getMessage());
                }
            }
        }
    }

    public final void b(String str) {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
        i iVar;
        if (this.r && (iVar = this.q) != null) {
            iVar.b(str);
            return;
        }
        try {
            synchronized (this.i) {
                if (!TextUtils.isEmpty(str) && (copyOnWriteArrayList = this.i) != null && copyOnWriteArrayList.size() > 0) {
                    Iterator<Map<String, a>> it2 = this.i.iterator();
                    while (it2.hasNext()) {
                        Map<String, a> next = it2.next();
                        if (next != null) {
                            for (Map.Entry<String, a> entry : next.entrySet()) {
                                if (entry != null && TextUtils.equals(entry.getKey(), str)) {
                                    this.i.remove(next);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                ad.b("UnitCacheCtroller", e.getMessage());
            }
        }
    }

    public final boolean a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            CampaignEx campaignEx = list.get(i);
            if (campaignEx == null || !a(new a(com.mbridge.msdk.foundation.controller.c.m().c(), campaignEx, str, this.f345o), b(campaignEx), false) || !a(campaignEx.getendcard_url(), campaignEx)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x01e4, code lost:
        if (r5 != 94) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01f8 A[Catch: all -> 0x0033, Exception -> 0x0036, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x020b A[Catch: all -> 0x0033, Exception -> 0x0036, TRY_ENTER, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0084 A[Catch: all -> 0x0033, Exception -> 0x0036, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.mbridge.msdk.videocommon.download.a a(int r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.j.a(int, boolean):com.mbridge.msdk.videocommon.download.a");
    }

    public static boolean a(a aVar, int i) {
        long m = aVar.m();
        long j = aVar.j();
        if (TextUtils.isEmpty(aVar.e())) {
            ad.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        if (i == 0) {
            if (aVar.l() != null && !TextUtils.isEmpty(aVar.l().getVideoUrlEncode())) {
                return true;
            }
        } else if (j > 0 && m * 100 >= j * i) {
            if (i != 100 || aVar.k() == 5) {
                return true;
            }
            aVar.s();
            return false;
        }
        return false;
    }

    private static boolean a(a aVar, int i, boolean z) {
        long m = aVar.m();
        long j = aVar.j();
        if (TextUtils.isEmpty(aVar.e())) {
            ad.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        CampaignEx l = aVar.l();
        if (l != null) {
            if (l.getRsIgnoreCheckRule() != null && l.getRsIgnoreCheckRule().size() > 0 && l.getRsIgnoreCheckRule().contains(0)) {
                ad.c("UnitCacheCtroller", "Is not check video download status");
                return true;
            } else if (l.getIsTimeoutCheckVideoStatus() == 1 && l.getVideoCheckType() == 1) {
                return true;
            } else {
                if (z && l.getVideoCheckType() == 1) {
                    if (i == 0) {
                        return true;
                    }
                    if ((j != 0 || m != 0) && m >= (i / 100) * j) {
                        l.setIsTimeoutCheckVideoStatus(1);
                        return true;
                    }
                }
            }
        }
        return a(aVar, i);
    }

    private boolean a(String str, CampaignEx campaignEx) {
        try {
            if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
                return (campaignEx.isDynamicView() && !ai.l(str)) || an.a(str) || b(str, campaignEx);
            }
            ad.c("UnitCacheCtroller", "Is not check endCard download status : " + str);
            return true;
        } catch (Throwable th) {
            ad.a("UnitCacheCtroller", th.getMessage(), th);
            return false;
        }
    }

    private boolean a(int i, CampaignEx campaignEx, String str) {
        if (campaignEx.isDynamicView()) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
            ad.c("UnitCacheCtroller", "Is not check template download status");
            return true;
        }
        if (!TextUtils.isEmpty(str) && campaignEx.getLoadTimeoutState() == 0) {
            ad.a("UnitCacheCtroller", "check template 下载情况：" + H5DownLoadManager.getInstance().getH5ResAddress(str));
            if (H5DownLoadManager.getInstance().getH5ResAddress(str) == null) {
                return false;
            }
        }
        return true;
    }

    public final a a(String str) {
        i iVar;
        if (this.r && (iVar = this.q) != null) {
            return iVar.a(str);
        }
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList = this.i;
        if (copyOnWriteArrayList != null) {
            synchronized (copyOnWriteArrayList) {
                try {
                    Iterator<Map<String, a>> it2 = this.i.iterator();
                    while (it2.hasNext()) {
                        Map<String, a> next = it2.next();
                        if (next != null && next.containsKey(str)) {
                            return next.get(str);
                        }
                    }
                    return null;
                } finally {
                }
            }
        }
        return null;
    }

    private boolean a(CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList) {
        try {
            Iterator<Map<String, a>> it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                Map<String, a> next = it2.next();
                if (next != null) {
                    for (Map.Entry<String, a> entry : next.entrySet()) {
                        if (entry.getValue().k() == 1) {
                            return true;
                        }
                    }
                    continue;
                }
            }
            return false;
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
                return false;
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0042 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, blocks: (B:11:0x0016, B:13:0x001f, B:16:0x0025, B:17:0x002b, B:19:0x0031, B:22:0x003a, B:23:0x0042, B:25:0x0048, B:28:0x0058, B:31:0x005f, B:33:0x0065, B:34:0x0067, B:37:0x0073, B:38:0x0083, B:40:0x0094, B:42:0x0098, B:43:0x00a0, B:44:0x00a4, B:50:0x00b9, B:52:0x00bd, B:53:0x00d1, B:55:0x00d5, B:57:0x00db, B:59:0x00df, B:61:0x00e3, B:62:0x00f7, B:64:0x00fb, B:76:0x0129, B:78:0x012e, B:80:0x0134, B:84:0x016b, B:85:0x016f, B:87:0x0174, B:91:0x017c, B:95:0x0182, B:97:0x0186, B:98:0x018f, B:100:0x0193, B:104:0x019d, B:105:0x01a1, B:108:0x01ad, B:112:0x01b3, B:114:0x01b7, B:118:0x01c5, B:122:0x01ce, B:124:0x01d9, B:126:0x01dd, B:129:0x01e1, B:132:0x01e7, B:134:0x01f2, B:138:0x01fa, B:139:0x01ff, B:145:0x020c, B:144:0x0209, B:65:0x0100, B:67:0x0104, B:71:0x0119, B:72:0x011f, B:74:0x0123, B:146:0x0211), top: B:153:0x0016, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012e A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, blocks: (B:11:0x0016, B:13:0x001f, B:16:0x0025, B:17:0x002b, B:19:0x0031, B:22:0x003a, B:23:0x0042, B:25:0x0048, B:28:0x0058, B:31:0x005f, B:33:0x0065, B:34:0x0067, B:37:0x0073, B:38:0x0083, B:40:0x0094, B:42:0x0098, B:43:0x00a0, B:44:0x00a4, B:50:0x00b9, B:52:0x00bd, B:53:0x00d1, B:55:0x00d5, B:57:0x00db, B:59:0x00df, B:61:0x00e3, B:62:0x00f7, B:64:0x00fb, B:76:0x0129, B:78:0x012e, B:80:0x0134, B:84:0x016b, B:85:0x016f, B:87:0x0174, B:91:0x017c, B:95:0x0182, B:97:0x0186, B:98:0x018f, B:100:0x0193, B:104:0x019d, B:105:0x01a1, B:108:0x01ad, B:112:0x01b3, B:114:0x01b7, B:118:0x01c5, B:122:0x01ce, B:124:0x01d9, B:126:0x01dd, B:129:0x01e1, B:132:0x01e7, B:134:0x01f2, B:138:0x01fa, B:139:0x01ff, B:145:0x020c, B:144:0x0209, B:65:0x0100, B:67:0x0104, B:71:0x0119, B:72:0x011f, B:74:0x0123, B:146:0x0211), top: B:153:0x0016, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.j.a():void");
    }
}
