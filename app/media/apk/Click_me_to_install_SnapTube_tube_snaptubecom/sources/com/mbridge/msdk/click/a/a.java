package com.mbridge.msdk.click.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.firebase.perf.FirebasePerformance;
import com.mbridge.msdk.c.g;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.same.report.l;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ao;
import java.net.URLEncoder;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes2.dex */
public final class a {
    public static String a = "mtg_retry_report=1";
    public static int b = 10000;
    public static int c = 3;
    public static int d = 50;
    public static int e = 600000;
    public static int f = 0;
    public static int g = 1;
    public static int h = 2;
    public static int i = 3;
    public static int j = 4;
    public static int k = 5;
    private static String l = "RetryReportControl";

    /* renamed from: o  reason: collision with root package name */
    private static int f272o;
    private static int p;
    private ConcurrentHashMap<String, com.mbridge.msdk.click.a.b> m;
    private c n;
    private BroadcastReceiver q;
    private final Handler r;

    /* renamed from: com.mbridge.msdk.click.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0283a {
        private static a a = new a();
    }

    /* loaded from: classes2.dex */
    public static class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                if (i == 2) {
                    a.a(a.a());
                    return;
                }
                return;
            }
            Object obj = message.obj;
            if (obj instanceof String) {
                a.a().a((String) obj, com.mbridge.msdk.click.a.b.a);
            }
        }
    }

    private a() {
        this.m = new ConcurrentHashMap<>();
        this.n = new c(d);
        this.r = new b(Looper.getMainLooper());
        g a2 = h.a().a(com.mbridge.msdk.foundation.controller.c.m().k());
        c = a2.af();
        b = a2.ah() * 1000;
        e = a2.ai() * 1000;
        f272o = a2.ae();
        p = a2.ag();
        try {
            if (this.q == null) {
                this.q = new BroadcastReceiver() { // from class: com.mbridge.msdk.click.a.a.2
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                            a.this.r.sendEmptyMessage(2);
                        }
                    }
                };
                Context c2 = com.mbridge.msdk.foundation.controller.c.m().c();
                if (c2 != null) {
                    c2.registerReceiver(this.q, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static a a() {
        return C0283a.a;
    }

    private void a(com.mbridge.msdk.click.a.b bVar) {
        String str;
        String str2;
        try {
            CampaignEx f2 = bVar.f();
            if (f2 != null) {
                String requestId = f2.getRequestId();
                str2 = f2.getRequestIdNotice();
                str = requestId;
            } else {
                str = "";
                str2 = str;
            }
            a(com.mbridge.msdk.foundation.controller.c.m().c(), bVar.i().toString(), bVar.g(), str, str2, bVar.d());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private boolean b(int i2) {
        return i2 == g || i2 == h;
    }

    private static void a(Context context, String str, String str2, String str3, String str4, int i2) {
        if (af.a().a("metrics", "e_t_l", af.a().a("e_t_l", 1)) == 1) {
            l.a().a(context, str, str2, str3, str4, i2);
        } else if (context != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("key=2000105&");
                stringBuffer.append("url=" + URLEncoder.encode(str2, "utf-8") + "&");
                stringBuffer.append("type=" + i2 + "&");
                if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.U)) {
                    stringBuffer.append("b=" + com.mbridge.msdk.foundation.same.a.U + "&");
                }
                if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                    stringBuffer.append("c=" + com.mbridge.msdk.foundation.same.a.g + "&");
                }
                if (!TextUtils.isEmpty(str3)) {
                    stringBuffer.append("rid=");
                    stringBuffer.append(str3);
                    stringBuffer.append("&");
                }
                if (!TextUtils.isEmpty(str3)) {
                    stringBuffer.append("rid_n=");
                    stringBuffer.append(str4);
                    stringBuffer.append("&");
                }
                stringBuffer.append("reason=" + URLEncoder.encode(str, "utf-8"));
                if (j.a().b()) {
                    j.a().a(stringBuffer.toString());
                } else {
                    a(context, stringBuffer.toString());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private static void a(final Context context, final String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            new com.mbridge.msdk.foundation.same.report.e.a(context).post(0, d.f().c, q.a(str, context), new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.click.a.a.1
                @Override // com.mbridge.msdk.foundation.same.report.e.b
                public final void onFailed(String str2) {
                    com.mbridge.msdk.foundation.entity.l lVar = new com.mbridge.msdk.foundation.entity.l();
                    lVar.a(str);
                    lVar.a(System.currentTimeMillis());
                    lVar.a(0);
                    lVar.b(FirebasePerformance.HttpMethod.POST);
                    lVar.c(d.f().c);
                    n.a(com.mbridge.msdk.foundation.db.h.a(context)).a(lVar);
                }

                @Override // com.mbridge.msdk.foundation.same.report.e.b
                public final void onSuccess(String str2) {
                    ad.b(a.l, str2);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            ad.b(l, e2.getMessage());
        }
    }

    private void a(String str) {
        Message obtainMessage = this.r.obtainMessage();
        obtainMessage.what = 1;
        obtainMessage.obj = str;
        this.r.sendMessageDelayed(obtainMessage, b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i2) {
        String str2;
        c cVar = this.n;
        if (cVar != null) {
            com.mbridge.msdk.click.a.b b2 = cVar.b(str);
            this.n.a(str);
            if (b2 != null) {
                if (System.currentTimeMillis() <= b2.j() + e) {
                    b2.a(i2);
                    this.m.put(str, b2);
                    if (ao.c(str) == 0) {
                        str2 = str + "?" + a;
                    } else {
                        str2 = str + "&" + a;
                    }
                    com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().c(), b2.f(), b2.e(), str2, b2.a(), b2.b(), b2.d());
                    return;
                } else if (i2 != com.mbridge.msdk.click.a.b.b) {
                    a(b2);
                    return;
                } else {
                    return;
                }
            }
            com.mbridge.msdk.click.a.b bVar = this.m.get(str);
            if (bVar == null || System.currentTimeMillis() > bVar.j() + e || bVar.h() >= c || i2 == com.mbridge.msdk.click.a.b.b) {
                return;
            }
            a(str);
        }
    }

    private boolean a(int i2) {
        return i2 == j || i2 == i;
    }

    public final void a(String str, String str2, CampaignEx campaignEx, String str3, boolean z, boolean z2, int i2) {
        if ((a(i2) || b(i2) || i2 == k) && !TextUtils.isEmpty(str)) {
            String replace = str.replace("?" + a, "");
            String replace2 = replace.replace("&" + a, "");
            if (this.m == null) {
                this.m = new ConcurrentHashMap<>();
            }
            com.mbridge.msdk.click.a.b remove = this.m.remove(replace2);
            if (remove == null) {
                remove = new com.mbridge.msdk.click.a.b(str, str2);
                remove.b(i2);
                remove.a(z);
                remove.b(z2);
                remove.a(campaignEx);
                remove.a(str3);
            } else if (remove.c() != com.mbridge.msdk.click.a.b.b) {
                remove.b(str2);
            }
            if ((a(i2) && f272o != 0) || ((b(i2) && p != 0) || i2 == k)) {
                if (System.currentTimeMillis() < remove.j() + e) {
                    if (this.n == null) {
                        this.n = new c(d);
                    }
                    this.n.a(replace2, remove);
                    if (remove.c() == com.mbridge.msdk.click.a.b.a) {
                        if (remove.h() <= c) {
                            a(replace2);
                            return;
                        } else {
                            a(remove);
                            return;
                        }
                    }
                    return;
                } else if (remove.c() == com.mbridge.msdk.click.a.b.a) {
                    a(remove);
                    return;
                } else {
                    return;
                }
            }
            a(remove);
        }
    }

    public static /* synthetic */ void a(a aVar) {
        c cVar = aVar.n;
        if (cVar != null) {
            for (String str : cVar.a()) {
                aVar.a(str, com.mbridge.msdk.click.a.b.b);
            }
        }
    }
}
