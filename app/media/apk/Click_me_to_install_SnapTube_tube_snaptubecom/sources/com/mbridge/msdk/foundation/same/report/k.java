package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.e.w;
import com.mbridge.msdk.foundation.db.BatchReportDao;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.foundation.tools.z;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class k {
    private static final String a = "k";
    private static String b = "roas";
    private static volatile k c;
    private AtomicInteger d;
    private BatchReportDao e;
    private int f;
    private long g;
    private String h;
    private volatile int i;
    private boolean j;
    private Executor k = Executors.newSingleThreadExecutor();
    private Handler l;
    private Stack<Long> m;
    private com.mbridge.msdk.e.m n;

    private k() {
        com.mbridge.msdk.c.a n;
        boolean z;
        com.mbridge.msdk.e.o oVar;
        String str;
        this.f = 1;
        this.g = 0L;
        this.h = com.mbridge.msdk.foundation.same.net.g.d.f().F;
        this.i = 0;
        this.j = false;
        com.mbridge.msdk.c.g b2 = com.mbridge.msdk.c.h.a().b(com.mbridge.msdk.foundation.controller.c.m().k());
        if (b2 != null && (n = b2.n()) != null) {
            this.f = n.a();
            this.g = n.c() * 1000;
            this.h = com.mbridge.msdk.foundation.same.net.g.d.f().F;
            this.i = n.b();
            if (n.d() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.j = z;
            if (z && this.i != 1) {
                int a2 = af.a().a("bcp", "type", af.a().a("t_r_t", 1));
                if (a2 != 0 && a2 != 1) {
                    a2 = 0;
                }
                w.a a3 = new w.a().a(new h()).a(new u());
                if (a2 == 1) {
                    oVar = new com.mbridge.msdk.e.o(new t((byte) 2), com.mbridge.msdk.foundation.same.net.g.d.f().k, com.mbridge.msdk.foundation.same.net.g.d.f().f295o);
                } else {
                    oVar = new com.mbridge.msdk.e.o(new com.mbridge.msdk.e.a.a.g(), com.mbridge.msdk.foundation.same.net.g.d.f().F, 0);
                }
                this.n = com.mbridge.msdk.e.m.a(b, com.mbridge.msdk.foundation.controller.c.m().c(), a3.a(a2, oVar).e(af.a().a("t_m_e_t", 604800000)).a(af.a().a("t_m_e_s", 50)).d(af.a().a("t_m_r_c", 50)).b(af.a().a("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS)).c(af.a().a("t_m_r_t_s", 2)).a());
                JSONObject a4 = g.a();
                try {
                    if (z.v(com.mbridge.msdk.foundation.controller.c.m().c())) {
                        str = "pad";
                    } else {
                        str = AttributeType.PHONE;
                    }
                    a4.put("device_type", str);
                    if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_OTHER)) {
                        a4.put(com.mbridge.msdk.foundation.same.net.h.e.g, z.n());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.n.a(a4);
                this.n.a();
            }
        }
        String str2 = a;
        ad.a(str2, "初始化批量上报： " + this.h + " " + this.f + " " + this.g + " " + this.i);
        this.d = new AtomicInteger(0);
        this.m = new Stack<>();
        this.e = BatchReportDao.getInstance(com.mbridge.msdk.foundation.controller.c.m().c());
        HandlerThread handlerThread = new HandlerThread("mb_revenue_batch_report_thread");
        handlerThread.start();
        this.l = new Handler(handlerThread.getLooper()) { // from class: com.mbridge.msdk.foundation.same.report.k.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i = message.what;
                int i2 = 0;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                Bundle data = message.getData();
                                if (k.this.l != null && k.this.e != null && data != null && k.this.j) {
                                    k.this.l.removeMessages(4);
                                    ArrayList<BatchReportMessage> batchReportMessages = k.this.e.getBatchReportMessages(System.currentTimeMillis(), 2);
                                    if (batchReportMessages != null && batchReportMessages.size() > 0) {
                                        for (int i3 = 0; i3 < batchReportMessages.size(); i3++) {
                                            BatchReportMessage batchReportMessage = batchReportMessages.get(i3);
                                            k.a(k.this, batchReportMessage.getReportMessage(), batchReportMessage.getTimestamp());
                                        }
                                    }
                                    String str3 = k.a;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("切换上报lib，需要上报的数据： ");
                                    if (batchReportMessages != null) {
                                        i2 = batchReportMessages.size();
                                    }
                                    sb.append(i2);
                                    ad.a(str3, sb.toString());
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        Bundle data2 = message.getData();
                        if (data2 != null) {
                            k.b(k.this, data2.getParcelableArrayList("report_message"), data2.getLong("last_report_time"));
                            return;
                        }
                        return;
                    }
                    Bundle data3 = message.getData();
                    if (k.this.l != null && k.this.e != null && data3 != null) {
                        k.this.l.removeMessages(1);
                        long j = data3.getLong("last_report_time");
                        ArrayList<BatchReportMessage> batchReportMessages2 = k.this.e.getBatchReportMessages(j, 2);
                        k.a(k.this, batchReportMessages2, j);
                        String str4 = k.a;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("队列上报触发了，需要上报的数据： ");
                        if (batchReportMessages2 != null) {
                            i2 = batchReportMessages2.size();
                        }
                        sb2.append(i2);
                        ad.a(str4, sb2.toString());
                        return;
                    }
                    return;
                }
                Bundle data4 = message.getData();
                if (k.this.l != null && k.this.e != null && data4 != null) {
                    k.this.l.removeMessages(2);
                    long currentTimeMillis = System.currentTimeMillis();
                    ArrayList<BatchReportMessage> batchReportMessages3 = k.this.e.getBatchReportMessages(currentTimeMillis, 2);
                    k.a(k.this, batchReportMessages3, currentTimeMillis);
                    k.this.d.set(0);
                    String str5 = k.a;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("超时上报触发了，需要上报的数据： ");
                    if (batchReportMessages3 != null) {
                        i2 = batchReportMessages3.size();
                    }
                    sb3.append(i2);
                    ad.a(str5, sb3.toString());
                }
            }
        };
    }

    private JSONObject b(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            for (String str2 : str.split("&")) {
                String[] split = str2.split("=");
                if (split.length == 2) {
                    jSONObject.put(split[0], split[1]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(RemoteConfigConstants$ResponseFieldKey.STATE, i + "");
        if (i == 2) {
            hashMap.put("reason", str);
        }
        l.a().a("m_ad_rev_s_s", "roas", "", "", hashMap);
    }

    public static synchronized k a() {
        k kVar;
        synchronized (k.class) {
            try {
                if (c == null) {
                    c = new k();
                }
                kVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return kVar;
    }

    public final synchronized void a(final String str) {
        try {
            if (this.i == 1) {
                return;
            }
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.k.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (k.this.e != null) {
                        String str2 = k.a;
                        ad.a(str2, "接收到上报数据： " + str);
                        if (k.this.j) {
                            k.a(k.this, str, 0L);
                            if (((Integer) al.a(com.mbridge.msdk.foundation.controller.c.m().c(), "roas_use_event", 0)).intValue() == 0) {
                                al.b(com.mbridge.msdk.foundation.controller.c.m().c(), "roas_use_event", 1);
                                k.this.l.sendEmptyMessage(4);
                            }
                        } else if (k.this.i != 1) {
                            k.a(k.this, str);
                        }
                    }
                }
            };
            com.mbridge.msdk.foundation.controller.d.a();
            Executor executor = this.k;
            if (executor != null) {
                executor.execute(runnable);
            } else {
                runnable.run();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b() {
        Handler handler = this.l;
        if (handler == null || handler.hasMessages(1) || this.i == 1 || this.j) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        this.l.sendMessageDelayed(obtain, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public static /* synthetic */ void b(k kVar, final ArrayList arrayList, final long j) {
        if (arrayList != null && arrayList.size() > 0) {
            String str = a;
            ad.a(str, "需要上报的数据条数： " + arrayList.size());
            Context c2 = com.mbridge.msdk.foundation.controller.c.m().c();
            if (c2 == null) {
                return;
            }
            com.mbridge.msdk.foundation.same.net.h.e a2 = q.a(c2);
            a2.a("app_id", com.mbridge.msdk.foundation.controller.c.m().k());
            a2.a("m_sdk", "msdk");
            a2.a("lqswt", String.valueOf(1));
            a2.a("device_type", z.v(c2) ? "pad" : AttributeType.PHONE);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_OTHER)) {
                a2.a(com.mbridge.msdk.foundation.same.net.h.e.g, z.n());
            }
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                try {
                    BatchReportMessage batchReportMessage = (BatchReportMessage) arrayList.get(i);
                    if (batchReportMessage != null) {
                        sb.append(batchReportMessage.getReportMessage() + "&ts=" + batchReportMessage.getTimestamp());
                        if (i >= 0 && i < size - 1) {
                            sb.append("\n");
                        }
                    }
                } catch (Throwable th) {
                    ad.b(a, th.getMessage());
                }
            }
            try {
                String encode = URLEncoder.encode(sb.toString(), "utf-8");
                a2.a("data", encode);
                String str2 = a;
                ad.a(str2, "需要批量上报的数据： " + encode);
                com.mbridge.msdk.foundation.same.report.e.a aVar = new com.mbridge.msdk.foundation.same.report.e.a(com.mbridge.msdk.foundation.controller.c.m().c());
                kVar.a(0, "");
                aVar.post(0, kVar.h, a2, new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.k.2
                    @Override // com.mbridge.msdk.foundation.same.report.e.b
                    public final void onFailed(String str3) {
                        Stack stack;
                        String str4 = k.a;
                        ad.a(str4, "批量上报失败： " + str3);
                        k.this.a(2, str3);
                        synchronized (k.this.m) {
                            try {
                                k.this.m.add(Long.valueOf(j));
                                if (k.this.e != null) {
                                    k.this.e.updateMessagesReportState(arrayList);
                                }
                                if (k.this.m.size() >= 5) {
                                    ad.a(k.a, "批量上报失败，上报失败的数据超过阈值");
                                    try {
                                        k.this.m.pop();
                                        long longValue = ((Long) k.this.m.pop()).longValue();
                                        k.this.m.clear();
                                        if (k.this.e != null) {
                                            k.this.e.deleteBatchReportMessagesByTimestamp(longValue);
                                        }
                                        stack = k.this.m;
                                    } catch (Exception e) {
                                        ad.b(k.a, e.getMessage());
                                        stack = k.this.m;
                                    }
                                    stack.clear();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.e.b
                    public final void onSuccess(String str3) {
                        ad.a(k.a, "批量上报成功");
                        k.this.a(1, "");
                        try {
                            if (k.this.e != null) {
                                k.this.e.deleteBatchReportMessagesByTimestamp(j);
                            }
                        } catch (Exception e) {
                            ad.b(k.a, e.getMessage());
                        }
                        synchronized (k.this.m) {
                            k.this.m.clear();
                        }
                    }
                });
                return;
            } catch (Exception e) {
                ad.b(a, e.getMessage());
                return;
            }
        }
        ad.a(a, "需要上报的数据条数： 0");
    }

    public static /* synthetic */ void a(k kVar, ArrayList arrayList, long j) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Message obtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("report_message", arrayList);
        bundle.putLong("last_report_time", j);
        obtain.setData(bundle);
        obtain.what = 3;
        kVar.l.sendMessage(obtain);
    }

    public static /* synthetic */ void a(k kVar, String str, long j) {
        if (kVar.n != null) {
            com.mbridge.msdk.e.e eVar = new com.mbridge.msdk.e.e("roas");
            eVar.a(true);
            if (j != 0) {
                eVar.a(j);
            }
            eVar.b(1);
            try {
                eVar.a(kVar.b(str));
            } catch (Exception e) {
                e.printStackTrace();
            }
            kVar.n.a(eVar);
        }
    }

    public static /* synthetic */ void a(k kVar, String str) {
        kVar.e.addReportMessage(str, 2);
        Handler handler = kVar.l;
        if (handler != null && !handler.hasMessages(1)) {
            Message obtain = Message.obtain();
            obtain.what = 1;
            kVar.l.sendMessageDelayed(obtain, kVar.g);
        }
        if (kVar.d.incrementAndGet() < kVar.f || kVar.l == null) {
            return;
        }
        Message obtain2 = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putLong("last_report_time", System.currentTimeMillis());
        obtain2.setData(bundle);
        obtain2.what = 2;
        kVar.l.sendMessage(obtain2);
        kVar.d.set(0);
    }
}
