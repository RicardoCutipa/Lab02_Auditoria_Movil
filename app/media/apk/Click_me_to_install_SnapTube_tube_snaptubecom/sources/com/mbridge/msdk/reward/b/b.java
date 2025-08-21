package com.mbridge.msdk.reward.b;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.reward.b.a;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes3.dex */
public final class b extends Handler {
    private final a a;

    public b(a aVar) {
        super(Looper.getMainLooper());
        this.a = aVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        boolean z;
        String str;
        int i;
        int i2 = message.what;
        Object obj = message.obj;
        com.mbridge.msdk.foundation.same.report.d.b a = this.a.a(message);
        CopyOnWriteArrayList<CampaignEx> e = this.a.e();
        List<CampaignEx> f = this.a.f();
        com.mbridge.msdk.reward.adapter.c g = this.a.g();
        boolean h = this.a.h();
        String j = this.a.j();
        String i3 = this.a.i();
        a.c k = this.a.k();
        InterVideoOutListener l = this.a.l();
        boolean m = this.a.m();
        MBridgeIds n = this.a.n();
        boolean o2 = this.a.o();
        switch (i2) {
            case 8:
                if (e != null && e.size() > 0) {
                    if (f != null && f.size() > 0) {
                        z = !TextUtils.isEmpty(f.get(0).getCMPTEntryUrl());
                    } else {
                        z = false;
                    }
                    int nscpt = e.get(0).getNscpt();
                    if (g != null && g.a(e, z, nscpt)) {
                        if (k != null && h) {
                            k.a(j, i3, a);
                            return;
                        }
                        return;
                    } else if (k != null && h) {
                        com.mbridge.msdk.videocommon.a.c(i3);
                        com.mbridge.msdk.videocommon.a.a();
                        com.mbridge.msdk.foundation.c.b b = com.mbridge.msdk.foundation.c.a.b(880010, "load timeout");
                        if (a != null) {
                            a.a(b);
                        }
                        k.a(b, a);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                if (l != null && h) {
                    if (m) {
                        this.a.c();
                    }
                    l.onVideoLoadSuccess(n);
                    return;
                }
                return;
            case 16:
            case 18:
                if (l != null && h) {
                    if (obj instanceof String) {
                        str = obj.toString();
                    } else {
                        str = "";
                    }
                    if (a != null && a.o() != null) {
                        str = a.o().b();
                    }
                    com.mbridge.msdk.videocommon.a.c(i3);
                    com.mbridge.msdk.videocommon.a.a();
                    if (m) {
                        this.a.c();
                    }
                    l.onVideoLoadFail(n, str);
                    return;
                }
                return;
            case 17:
                if (l != null && h) {
                    if (m) {
                        this.a.c();
                    }
                    l.onLoadSuccess(n);
                    return;
                }
                return;
            case 1001001:
                com.mbridge.msdk.foundation.same.report.d.c a2 = com.mbridge.msdk.foundation.same.report.d.c.a();
                if (o2) {
                    i = 287;
                } else {
                    i = 94;
                }
                this.a.a(false, a2.a(0, i, i3, true, 1));
                return;
            case 1001002:
                if (g != null) {
                    if (g.b()) {
                        if (k != null) {
                            CopyOnWriteArrayList<CampaignEx> d = g.d();
                            if (d != null && d.size() == 0) {
                                d = g.e();
                            }
                            this.a.a(d);
                            com.mbridge.msdk.foundation.same.report.d.b a3 = this.a.a(d, a);
                            if (a3 != null) {
                                a3.b(d);
                            }
                            k.b(j, i3, a3);
                            return;
                        }
                        return;
                    } else if (g.h(false)) {
                        if (g.b()) {
                            if (k != null) {
                                g.f(false);
                                CopyOnWriteArrayList<CampaignEx> d2 = g.d();
                                if (d2 != null && d2.size() == 0) {
                                    d2 = g.e();
                                }
                                this.a.a(d2);
                                com.mbridge.msdk.foundation.same.report.d.b a4 = this.a.a(d2, a);
                                if (a4 != null) {
                                    a4.b(d2);
                                }
                                k.b(j, i3, a4);
                                return;
                            }
                            return;
                        }
                        g.g(false);
                        if (g.h(true)) {
                            if (g.b()) {
                                if (k != null) {
                                    g.f(true);
                                    CopyOnWriteArrayList<CampaignEx> d3 = g.d();
                                    if (d3 != null && d3.size() == 0) {
                                        d3 = g.e();
                                    }
                                    this.a.a(d3);
                                    com.mbridge.msdk.foundation.same.report.d.b a5 = this.a.a(d3, a);
                                    if (a5 != null) {
                                        a5.b(d3);
                                    }
                                    k.b(j, i3, a5);
                                    return;
                                }
                                return;
                            }
                            g.g(true);
                            return;
                        }
                        return;
                    } else if (g.h(true)) {
                        if (g.b()) {
                            if (k != null) {
                                g.f(true);
                                CopyOnWriteArrayList<CampaignEx> d4 = g.d();
                                if (d4 != null && d4.size() == 0) {
                                    d4 = g.e();
                                }
                                this.a.a(d4);
                                com.mbridge.msdk.foundation.same.report.d.b a6 = this.a.a(d4, a);
                                if (a6 != null) {
                                    a6.b(d4);
                                }
                                k.b(j, i3, a6);
                                return;
                            }
                            return;
                        }
                        g.g(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }
}
