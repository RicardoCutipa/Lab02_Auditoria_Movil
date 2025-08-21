package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.c.g;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.controller.a;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.same.net.n;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ag;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.foundation.tools.z;
import com.mbridge.msdk.interstitialvideo.out.MBInterstitialVideoHandler;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import java.util.List;
import java.util.Map;
/* loaded from: classes3.dex */
public class d {
    private static volatile d e;
    private int f;
    private Map<String, Object> g;
    private FastKV h;
    private String j;
    private String k;
    private String l;
    private Context m;
    private String n;

    /* renamed from: o  reason: collision with root package name */
    private com.mbridge.msdk.b.a f288o;
    private String p;
    public final int a = 4;
    public final int b = 5;
    public final int c = 2;
    private boolean i = false;
    Handler d = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.foundation.controller.d.6
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            List list;
            List list2;
            try {
                int i = message.what;
                if (i != 2) {
                    if (i != 7) {
                        if (i != 9) {
                            if (i != 4) {
                                if (i == 5) {
                                    String str = (String) message.obj;
                                    if (!TextUtils.isEmpty(str)) {
                                        if (j.a().b()) {
                                            j.a().a(str);
                                            return;
                                        } else {
                                            new o(d.this.m, 0).a("load_duration", str, null, null);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            String str2 = (String) message.obj;
                            if (!TextUtils.isEmpty(str2)) {
                                if (j.a().b()) {
                                    j.a().a(str2);
                                    return;
                                } else {
                                    new o(d.this.m, 0).a("click_duration", str2, null, null);
                                    return;
                                }
                            }
                            return;
                        }
                        g gVar = (g) message.obj;
                        com.mbridge.msdk.foundation.tools.g d = c.m().d();
                        if (d != null && d.b() && gVar != null && gVar.J() == 1) {
                            com.mbridge.msdk.foundation.same.report.b.d.a(d.this.m).b();
                        }
                        if (d != null && d.a()) {
                            com.mbridge.msdk.foundation.same.report.b.c.a();
                            return;
                        }
                        return;
                    }
                    Object obj = message.obj;
                    if (obj != null && (obj instanceof List) && (list2 = (List) obj) != null) {
                        list2.size();
                        return;
                    }
                    return;
                }
                Object obj2 = message.obj;
                if ((obj2 instanceof List) && (list = (List) obj2) != null && list.size() > 0) {
                    o oVar = new o(d.this.m, 0);
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        l lVar = (l) list.get(i2);
                        Boolean bool = Boolean.FALSE;
                        if (i2 == list.size() - 1) {
                            bool = Boolean.TRUE;
                        }
                        oVar.a(lVar, bool);
                    }
                }
            } catch (Exception unused) {
                ad.b("SDKController", "REPORT HANDLE ERROR!");
            }
        }
    };

    private d() {
    }

    public static d a() {
        if (e == null) {
            synchronized (d.class) {
                try {
                    if (e == null) {
                        e = new d();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e A[Catch: Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:7:0x000a, B:11:0x001c, B:20:0x0046, B:22:0x004c, B:23:0x005c, B:25:0x006e, B:26:0x0084, B:28:0x008e, B:30:0x0094, B:32:0x009a, B:33:0x00a3, B:35:0x00a9, B:38:0x00c7, B:40:0x01da, B:42:0x01e0, B:43:0x01e5, B:39:0x0169, B:44:0x0204, B:45:0x0208, B:14:0x0025, B:16:0x0033), top: B:51:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e A[Catch: Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:7:0x000a, B:11:0x001c, B:20:0x0046, B:22:0x004c, B:23:0x005c, B:25:0x006e, B:26:0x0084, B:28:0x008e, B:30:0x0094, B:32:0x009a, B:33:0x00a3, B:35:0x00a9, B:38:0x00c7, B:40:0x01da, B:42:0x01e0, B:43:0x01e5, B:39:0x0169, B:44:0x0204, B:45:0x0208, B:14:0x0025, B:16:0x0033), top: B:51:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.controller.d.b():void");
    }

    public final void c() {
        Handler handler = this.d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final void a(Map map, final Context context) {
        Object obj;
        String str;
        if (context != null) {
            if (!TextUtils.isEmpty(MBridgeConstans.DEVELOPER_CUSTOM_PACKAGE)) {
                c.m().f(MBridgeConstans.DEVELOPER_CUSTOM_PACKAGE);
            } else if (map.containsKey(MBridgeConstans.KEY_MBRIDGE_CUSTOM_PACKAGE_NAME) && (obj = map.get(MBridgeConstans.KEY_MBRIDGE_CUSTOM_PACKAGE_NAME)) != null) {
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    c.m().f(str2);
                }
            }
            if (map != null) {
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPID)) {
                    this.j = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPID);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPKEY)) {
                    this.k = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPKEY);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_WX_APPID)) {
                    this.p = (String) map.get(MBridgeConstans.ID_MBRIDGE_WX_APPID);
                }
                if (map.containsKey(MBridgeConstans.PACKAGE_NAME_MANIFEST)) {
                    this.l = (String) map.get(MBridgeConstans.PACKAGE_NAME_MANIFEST);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH)) {
                    this.n = (String) map.get(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH);
                }
            }
            this.m = context.getApplicationContext();
            c.m().b(this.m);
            c.m().d(this.j);
            c.m().e(this.k);
            c.m().a(this.p);
            c.m().c(this.l);
            c.m().a(new a.InterfaceC0290a() { // from class: com.mbridge.msdk.foundation.controller.d.4
            }, this.d);
            try {
                com.mbridge.msdk.foundation.same.net.g.d.f().e();
            } catch (Throwable th) {
                ad.b("SDKController", th.getMessage());
            }
            try {
                n.a(this.m);
            } catch (Exception e2) {
                ad.b("SDKController", e2.getMessage());
            }
            if (this.i) {
                return;
            }
            ag.a(this.m);
            Context applicationContext = this.m.getApplicationContext();
            try {
                if (this.h == null) {
                    try {
                        this.h = new FastKV.Builder(com.mbridge.msdk.foundation.same.b.e.a(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_CONFIG), x.a("H+tU+FeXHM==")).build();
                    } catch (Exception unused) {
                        this.h = null;
                    }
                }
                FastKV fastKV = this.h;
                String str3 = "";
                if (fastKV != null) {
                    String string = fastKV.getString(x.a("H+tU+bfPhM=="), "");
                    String string2 = this.h.getString(x.a("H+tU+Fz8"), "");
                    if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.U) && TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                        com.mbridge.msdk.foundation.same.a.U = com.mbridge.msdk.foundation.a.a.a.a().a("b");
                        com.mbridge.msdk.foundation.same.a.g = com.mbridge.msdk.foundation.a.a.a.a().a(com.snaptube.player_guide.c.a);
                    }
                    if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                        if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.U) || !TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                            this.h.putString(x.a("H+tU+bfPhM=="), com.mbridge.msdk.foundation.same.a.U);
                            this.h.putString(x.a("H+tU+Fz8"), com.mbridge.msdk.foundation.same.a.g);
                        }
                    } else {
                        com.mbridge.msdk.foundation.same.a.U = string;
                        com.mbridge.msdk.foundation.same.a.g = string2;
                        com.mbridge.msdk.foundation.a.a.a.a().a("b", com.mbridge.msdk.foundation.same.a.U);
                        com.mbridge.msdk.foundation.a.a.a.a().a(com.snaptube.player_guide.c.a, com.mbridge.msdk.foundation.same.a.g);
                    }
                } else {
                    SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(x.a("H+tU+FeXHM=="), 0);
                    if (sharedPreferences != null) {
                        str3 = sharedPreferences.getString(x.a("H+tU+bfPhM=="), "");
                        str = sharedPreferences.getString(x.a("H+tU+Fz8"), "");
                    } else {
                        str = "";
                    }
                    if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.U) && TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                        com.mbridge.msdk.foundation.same.a.U = com.mbridge.msdk.foundation.a.a.a.a().a("b");
                        com.mbridge.msdk.foundation.same.a.g = com.mbridge.msdk.foundation.a.a.a.a().a(com.snaptube.player_guide.c.a);
                    }
                    if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(str)) {
                        if ((!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.U) || !TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) && sharedPreferences != null) {
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            edit.putString(x.a("H+tU+bfPhM=="), com.mbridge.msdk.foundation.same.a.U);
                            edit.putString(x.a("H+tU+Fz8"), com.mbridge.msdk.foundation.same.a.g);
                            edit.apply();
                        }
                    } else {
                        com.mbridge.msdk.foundation.same.a.U = str3;
                        com.mbridge.msdk.foundation.same.a.g = str;
                        com.mbridge.msdk.foundation.a.a.a.a().a("b", com.mbridge.msdk.foundation.same.a.U);
                        com.mbridge.msdk.foundation.a.a.a.a().a(com.snaptube.player_guide.c.a, com.mbridge.msdk.foundation.same.a.g);
                    }
                }
            } catch (Throwable th2) {
                ad.a("SDKController", th2.getMessage(), th2);
            }
            try {
                com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.d.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Looper.prepare();
                        d.a(d.this);
                        d.b(d.this);
                        Looper.loop();
                    }
                });
                com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.d.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        d dVar = d.this;
                        d.a(dVar, dVar.j);
                        if (!TextUtils.isEmpty(d.this.j)) {
                            com.mbridge.msdk.foundation.a.a.a.a().a(MBridgeConstans.SDK_APP_ID, d.this.j);
                        }
                        new o(d.this.m).a();
                        d.this.b();
                    }
                });
                q.c();
            } catch (Exception unused2) {
                ad.b("SDKController", "get app setting failed");
            }
            this.i = true;
            z.f(context);
            long az = h.a().a(this.j).az();
            if (az != 1300) {
                this.d.postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.d.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        z.d(context);
                    }
                }, az);
            }
        }
    }

    public static /* synthetic */ void b(d dVar) {
        List<com.mbridge.msdk.foundation.entity.a> k;
        Object newInstance;
        Object newInstance2;
        try {
            g b = h.a().b(c.m().k());
            if (b == null || (k = b.k()) == null || k.size() <= 0) {
                return;
            }
            for (com.mbridge.msdk.foundation.entity.a aVar : k) {
                if (aVar.a() == 287) {
                    if (dVar.m != null && (newInstance = MBInterstitialVideoHandler.class.getConstructor(String.class, String.class).newInstance("", aVar.b())) != null) {
                        MBInterstitialVideoHandler.class.getMethod("loadFormSelfFilling", null).invoke(newInstance, null);
                    }
                } else if (aVar.a() == 94 && (newInstance2 = MBRewardVideoHandler.class.getConstructor(String.class, String.class).newInstance("", aVar.b())) != null) {
                    MBRewardVideoHandler.class.getMethod("loadFormSelfFilling", null).invoke(newInstance2, null);
                }
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0087 -> B:35:0x008a). Please submit an issue!!! */
    public final void a(Map<String, Object> map, int i) {
        if (MBridgeSDKFactory.getMBridgeSDK().getStatus() != MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            ad.b("SDKController", "preloaad failed,sdk do not inited");
            return;
        }
        this.g = map;
        this.f = i;
        c.m().k();
        if (map != null) {
            if (this.f288o == null) {
                this.f288o = new com.mbridge.msdk.b.a();
            }
            try {
                Map<String, Object> map2 = this.g;
                if (map2 != null && map2.size() > 0 && this.g.containsKey(MBridgeConstans.PROPERTIES_LAYOUT_TYPE)) {
                    int intValue = ((Integer) this.g.get(MBridgeConstans.PROPERTIES_LAYOUT_TYPE)).intValue();
                    if (intValue == 0) {
                        Map<String, Object> map3 = this.g;
                        int i2 = this.f;
                        try {
                            com.mbridge.msdk.mbnative.f.a.class.getMethod("preload", Map.class, Integer.TYPE).invoke(com.mbridge.msdk.mbnative.f.a.class.newInstance(), map3, Integer.valueOf(i2));
                        } catch (Exception unused) {
                        }
                    } else if (1 != intValue && 2 != intValue) {
                        ad.b("SDKController", "unknow layout type in preload");
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static /* synthetic */ void a(d dVar) {
        try {
            com.mbridge.msdk.d.b.class.getDeclaredMethod("start", null).invoke(com.mbridge.msdk.d.b.class.getMethod(QuickDownloadConfigProvider.METHOD_GET_INSTANCE, null).invoke(null, null), null);
        } catch (Throwable th) {
            ad.a("SDKController", th.getMessage(), th);
        }
    }

    public static /* synthetic */ void a(d dVar, final String str) {
        if (h.a() == null) {
            return;
        }
        h a = h.a();
        if (a != null) {
            g b = a.b(str);
            if (b != null) {
                MBridgeConstans.OMID_JS_SERVICE_URL = b.W();
                MBridgeConstans.OMID_JS_H5_URL = b.V();
                if (!TextUtils.isEmpty(b.y())) {
                    com.mbridge.msdk.foundation.same.net.g.d.f().h = b.y();
                    com.mbridge.msdk.foundation.same.net.g.d.f().b();
                }
                if (!TextUtils.isEmpty(b.z())) {
                    com.mbridge.msdk.foundation.same.net.g.d.f().l = b.z();
                    com.mbridge.msdk.foundation.same.net.g.d.f().c();
                }
            } else {
                MBridgeConstans.OMID_JS_SERVICE_URL = com.mbridge.msdk.c.a.b.b;
                MBridgeConstans.OMID_JS_H5_URL = com.mbridge.msdk.c.a.b.a;
            }
        }
        if (h.a().d(str) && h.a().a(str, 1, (String) null)) {
            if (com.mbridge.msdk.foundation.a.a.a.a().a("is_first_init", 0) == 0) {
                try {
                    com.mbridge.msdk.foundation.a.a.a.a().b("is_first_init", 1);
                    if (TextUtils.isEmpty(com.mbridge.msdk.foundation.tools.e.c())) {
                        dVar.d.postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.d.5
                            @Override // java.lang.Runnable
                            public final void run() {
                                new com.mbridge.msdk.c.j().a(d.this.m, str, d.this.k);
                            }
                        }, 350L);
                    } else {
                        new com.mbridge.msdk.c.j().a(dVar.m, str, dVar.k);
                    }
                    return;
                } catch (Throwable unused) {
                    new com.mbridge.msdk.c.j().a(dVar.m, str, dVar.k);
                    return;
                }
            }
            new com.mbridge.msdk.c.j().a(dVar.m, str, dVar.k);
        }
    }
}
