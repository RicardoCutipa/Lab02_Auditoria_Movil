package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.google.firebase.perf.FirebasePerformance;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.z;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.File;
import java.net.URLEncoder;
/* loaded from: classes3.dex */
public class o {
    public static final String a = "o";
    private final Context b;
    private int c;

    public o(Context context, int i) {
        this.b = context;
        this.c = i;
    }

    public final void a(com.mbridge.msdk.foundation.entity.l lVar) {
    }

    public final void b(String str, String str2, String str3, String str4, String str5, boolean z) {
        try {
            if (!TextUtils.isEmpty(str5)) {
                com.mbridge.msdk.foundation.same.report.e.a aVar = new com.mbridge.msdk.foundation.same.report.e.a(this.b);
                StringBuilder sb = new StringBuilder();
                if (z) {
                    sb.append("hb=");
                    sb.append(1);
                    sb.append("&");
                }
                sb.append("key");
                sb.append("=");
                sb.append(URLEncoder.encode("2000066", "utf-8"));
                sb.append("&");
                sb.append("rid");
                sb.append("=");
                sb.append(URLEncoder.encode(str, "utf-8"));
                sb.append("&");
                sb.append("rid_n");
                sb.append("=");
                sb.append(URLEncoder.encode(str2, "utf-8"));
                sb.append("&");
                sb.append(BidResponsedEx.KEY_CID);
                sb.append("=");
                sb.append(URLEncoder.encode(str3, "utf-8"));
                sb.append("&");
                sb.append("unit_id");
                sb.append("=");
                sb.append(URLEncoder.encode(str4, "utf-8"));
                sb.append("&");
                sb.append("err_method");
                sb.append("=");
                sb.append(str5);
                if (j.a().b()) {
                    j.a().a(sb.toString());
                    return;
                }
                aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.f().c, q.a(sb.toString(), this.b, str4), new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.o.2
                    @Override // com.mbridge.msdk.foundation.same.report.e.b
                    public final void onFailed(String str6) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.e.b
                    public final void onSuccess(String str6) {
                    }
                });
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public final void a(String str, com.mbridge.msdk.foundation.entity.e eVar, String str2) {
        com.mbridge.msdk.foundation.same.report.e.a aVar = new com.mbridge.msdk.foundation.same.report.e.a(this.b);
        String a2 = com.mbridge.msdk.foundation.entity.e.a(eVar);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        if (j.a().b()) {
            j.a().a(a2);
            return;
        }
        aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.f().c, q.a(a2, this.b, str2), new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.o.9
            @Override // com.mbridge.msdk.foundation.same.report.e.b
            public final void onFailed(String str3) {
            }

            @Override // com.mbridge.msdk.foundation.same.report.e.b
            public final void onSuccess(String str3) {
            }
        });
    }

    public o(Context context) {
        this.c = 0;
        this.b = context.getApplicationContext();
    }

    public final void a(final String str, String str2, String str3, Frame frame) {
        com.mbridge.msdk.foundation.same.report.e.a aVar = new com.mbridge.msdk.foundation.same.report.e.a(this.b);
        com.mbridge.msdk.foundation.same.net.h.e a2 = q.a(str2, this.b, str3);
        if (frame != null) {
            a2.a("session_id", frame.getSessionId());
            a2.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_PARENT_SESSION_ID, frame.getParentSessionId());
        }
        aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.f().c, a2, new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.o.10
            @Override // com.mbridge.msdk.foundation.same.report.e.b
            public final void onFailed(String str4) {
            }

            @Override // com.mbridge.msdk.foundation.same.report.e.b
            public final void onSuccess(String str4) {
                if ("click_duration".equals(str) || "load_duration".equals(str)) {
                    com.mbridge.msdk.foundation.same.f.b.g().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.o.10.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.mbridge.msdk.foundation.controller.d.a().b();
                        }
                    });
                }
            }
        });
    }

    public final void a(int i, int i2, String str, String str2, String str3) {
        Context context = this.b;
        try {
            com.mbridge.msdk.foundation.same.report.e.a aVar = new com.mbridge.msdk.foundation.same.report.e.a(context);
            StringBuilder sb = new StringBuilder();
            sb.append("key");
            sb.append("=");
            sb.append(URLEncoder.encode("2000058", "utf-8"));
            sb.append("&");
            sb.append("appid");
            sb.append("=");
            sb.append(URLEncoder.encode(com.mbridge.msdk.foundation.controller.c.m().k(), "utf-8"));
            sb.append("&");
            sb.append("dl_type");
            sb.append("=");
            sb.append(URLEncoder.encode(i + "", "utf-8"));
            sb.append("&");
            sb.append("dl_link_type");
            sb.append("=");
            sb.append(URLEncoder.encode(i2 + "", "utf-8"));
            sb.append("&");
            sb.append("rid");
            sb.append("=");
            sb.append(URLEncoder.encode(str, "utf-8"));
            sb.append("&");
            sb.append("rid_n");
            sb.append("=");
            sb.append(URLEncoder.encode(str2, "utf-8"));
            sb.append("&");
            sb.append(BidResponsedEx.KEY_CID);
            sb.append("=");
            sb.append(URLEncoder.encode(str3, "utf-8"));
            sb.append("&");
            sb.append("tgt_v");
            sb.append("=");
            sb.append(URLEncoder.encode(z.t(context) + "", "utf-8"));
            sb.append("&");
            sb.append("app_v_n");
            sb.append("=");
            sb.append(URLEncoder.encode(z.p(context) + "", "utf-8"));
            sb.append("&");
            sb.append("app_v_c");
            sb.append("=");
            sb.append(URLEncoder.encode(z.q(context) + "", "utf-8"));
            if (!j.a().b()) {
                aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.f().c, q.a(sb.toString(), context, ""), new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.p.1
                    @Override // com.mbridge.msdk.foundation.same.report.e.b
                    public final void onFailed(String str4) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.e.b
                    public final void onSuccess(String str4) {
                    }
                });
            } else {
                j.a().a(sb.toString());
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                ad.b("ReportControllerDiff", e.getMessage());
            }
        }
    }

    public final void a(String str, final File file) {
        new com.mbridge.msdk.foundation.same.report.e.a(this.b).post(0, com.mbridge.msdk.foundation.same.net.g.d.f().c, q.a(this.b, str), new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.o.11
            @Override // com.mbridge.msdk.foundation.same.report.e.b
            public final void onFailed(String str2) {
            }

            @Override // com.mbridge.msdk.foundation.same.report.e.b
            public final void onSuccess(String str2) {
                File file2 = file;
                if (file2 != null) {
                    file2.delete();
                }
            }
        });
    }

    public final void a(String str, String str2, String str3, String str4, String str5, boolean z) {
        try {
            com.mbridge.msdk.foundation.same.report.e.a aVar = new com.mbridge.msdk.foundation.same.report.e.a(this.b);
            StringBuilder sb = new StringBuilder();
            if (z) {
                sb.append("hb=");
                sb.append(1);
                sb.append("&");
            }
            sb.append("key");
            sb.append("=");
            sb.append(URLEncoder.encode("2000065", "utf-8"));
            sb.append("&");
            sb.append("rid");
            sb.append("=");
            sb.append(URLEncoder.encode(str, "utf-8"));
            sb.append("&");
            sb.append("rid_n");
            sb.append("=");
            sb.append(URLEncoder.encode(str2, "utf-8"));
            sb.append("&");
            sb.append(BidResponsedEx.KEY_CID);
            sb.append("=");
            sb.append(URLEncoder.encode(str3, "utf-8"));
            sb.append("&");
            sb.append("unit_id");
            sb.append("=");
            sb.append(URLEncoder.encode(str4, "utf-8"));
            sb.append("&");
            sb.append(CampaignEx.JSON_KEY_CLICK_URL);
            sb.append("=");
            sb.append(URLEncoder.encode(str5, "utf-8"));
            if (j.a().b()) {
                j.a().a(sb.toString());
                return;
            }
            aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.f().c, q.a(sb.toString(), this.b, str4), new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.o.1
                @Override // com.mbridge.msdk.foundation.same.report.e.b
                public final void onFailed(String str6) {
                }

                @Override // com.mbridge.msdk.foundation.same.report.e.b
                public final void onSuccess(String str6) {
                }
            });
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public final void a(final com.mbridge.msdk.foundation.entity.l lVar, final Boolean bool) {
        if (lVar != null) {
            if (lVar.b().equals(FirebasePerformance.HttpMethod.GET)) {
                new com.mbridge.msdk.foundation.same.report.e.a(this.b).get(0, lVar.f(), null, new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.o.3
                    @Override // com.mbridge.msdk.foundation.same.report.e.b
                    public final void onFailed(String str) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.e.b
                    public final void onSuccess(String str) {
                        com.mbridge.msdk.foundation.same.f.b.g().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.o.3.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    if (o.this.b != null) {
                                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                        if (lVar != null) {
                                            com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(o.this.b)).a(lVar.f());
                                            if (bool.booleanValue() && com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(o.this.b)).b() > 20) {
                                                com.mbridge.msdk.foundation.controller.d.a().b();
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    if (MBridgeConstans.DEBUG) {
                                        ad.a(o.a, "reportNetError", e);
                                    }
                                }
                            }
                        });
                    }
                });
            } else if (lVar.b().equals(FirebasePerformance.HttpMethod.POST)) {
                com.mbridge.msdk.foundation.same.report.e.a aVar = new com.mbridge.msdk.foundation.same.report.e.a(this.b);
                if (TextUtils.isEmpty(lVar.a())) {
                    return;
                }
                com.mbridge.msdk.foundation.same.net.h.e a2 = q.a(lVar.a(), this.b, lVar.e());
                if (lVar.d() > 0) {
                    a2.a("retry", lVar.d() + "");
                }
                aVar.post(0, lVar.f(), a2, new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.o.4
                    @Override // com.mbridge.msdk.foundation.same.report.e.b
                    public final void onFailed(String str) {
                        com.mbridge.msdk.foundation.same.f.b.g().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.o.4.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (o.this.b != null) {
                                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                    if (lVar != null) {
                                        com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(o.this.b)).a(lVar);
                                    }
                                }
                            }
                        });
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.e.b
                    public final void onSuccess(String str) {
                        com.mbridge.msdk.foundation.same.f.b.g().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.o.4.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (o.this.b != null) {
                                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                    if (lVar != null) {
                                        try {
                                            com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(o.this.b)).a(lVar.a(), lVar.f(), lVar.c());
                                            if (bool.booleanValue() && com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(o.this.b)).a() > 0) {
                                                com.mbridge.msdk.foundation.controller.d.a().b();
                                            }
                                        } catch (Exception e) {
                                            if (MBridgeConstans.DEBUG) {
                                                ad.a(o.a, "reportNetError", e);
                                            }
                                        }
                                    }
                                }
                            }
                        });
                    }
                });
            }
        }
    }

    public final void a(String str, String str2, String str3, String str4, String str5) {
        try {
            com.mbridge.msdk.foundation.same.report.e.a aVar = new com.mbridge.msdk.foundation.same.report.e.a(this.b);
            StringBuilder sb = new StringBuilder();
            int l = z.l(this.b);
            sb.append("key");
            sb.append("=");
            sb.append(URLEncoder.encode("2000071", "utf-8"));
            sb.append("&");
            sb.append("rid");
            sb.append("=");
            sb.append(URLEncoder.encode(str, "utf-8"));
            sb.append("&");
            sb.append("rid_n");
            sb.append("=");
            sb.append(URLEncoder.encode(str2, "utf-8"));
            sb.append("&");
            sb.append(BidResponsedEx.KEY_CID);
            sb.append("=");
            sb.append(URLEncoder.encode(str3, "utf-8"));
            sb.append("&");
            sb.append("unit_id");
            sb.append("=");
            sb.append(URLEncoder.encode(str4, "utf-8"));
            sb.append("&");
            sb.append("reason");
            sb.append("=");
            sb.append(URLEncoder.encode(str5, "utf-8"));
            sb.append("&");
            sb.append("network_type");
            sb.append("=");
            sb.append(URLEncoder.encode(l + "", "utf-8"));
            sb.append("&");
            sb.append(DbParams.KEY_CHANNEL_RESULT);
            sb.append("=");
            sb.append(URLEncoder.encode(MBridgeConstans.ENDCARD_URL_TYPE_PL, "utf-8"));
            if (j.a().b()) {
                j.a().a(sb.toString());
                return;
            }
            aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.f().c, q.a(sb.toString(), this.b, str4), new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.o.5
                @Override // com.mbridge.msdk.foundation.same.report.e.b
                public final void onFailed(String str6) {
                }

                @Override // com.mbridge.msdk.foundation.same.report.e.b
                public final void onSuccess(String str6) {
                }
            });
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public final void a() {
        try {
            if (q.a()) {
                com.mbridge.msdk.foundation.same.report.e.a aVar = new com.mbridge.msdk.foundation.same.report.e.a(this.b);
                String k = com.mbridge.msdk.foundation.controller.c.m().k();
                com.mbridge.msdk.c.g b = com.mbridge.msdk.c.h.a().b(k);
                if (b == null) {
                    com.mbridge.msdk.c.h.a();
                    b = com.mbridge.msdk.c.i.a();
                }
                int K = b.K();
                String str = "key=2000053&Appid=" + k + "&uptips2=" + b.at() + "&info_status=" + com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().h() + "&iseu=" + K;
                String c = com.mbridge.msdk.foundation.tools.e.c();
                if (!TextUtils.isEmpty(c)) {
                    str = str + "&gaid=" + c;
                }
                String str2 = str + "&GDPR_area=" + b.aG() + "&GDPR_consent=" + com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().g();
                if (j.a().b()) {
                    j.a().a(str2);
                    return;
                }
                aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.f().c, q.a(str2, this.b, ""), new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.o.6
                    @Override // com.mbridge.msdk.foundation.same.report.e.b
                    public final void onFailed(String str3) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.e.b
                    public final void onSuccess(String str3) {
                    }
                });
                q.b();
            }
        } catch (Throwable th) {
            ad.b(a, th.getMessage());
        }
    }

    public final void a(int i, String str) {
        new com.mbridge.msdk.foundation.same.report.e.a(this.b).post(0, com.mbridge.msdk.foundation.same.net.g.d.f().c, q.a(NotificationCompat.CATEGORY_EVENT, q.a((Campaign) null, i, AdActivity.REQUEST_KEY_EXTRA), this.b, str), new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.o.7
            @Override // com.mbridge.msdk.foundation.same.report.e.b
            public final void onFailed(String str2) {
            }

            @Override // com.mbridge.msdk.foundation.same.report.e.b
            public final void onSuccess(String str2) {
            }
        });
    }

    public final void a(String str, String str2, String str3) {
        try {
            com.mbridge.msdk.foundation.same.report.e.a aVar = new com.mbridge.msdk.foundation.same.report.e.a(this.b);
            String str4 = "click_type=" + URLEncoder.encode("1", "utf-8") + "&" + BidResponsedEx.KEY_CID + "=" + URLEncoder.encode(str, "utf-8") + "&unit_id=" + URLEncoder.encode(str2, "utf-8") + "&key=" + URLEncoder.encode("2000027", "utf-8") + "&http_url=" + URLEncoder.encode(str3, "utf-8");
            if (j.a().b()) {
                j.a().a(str4);
                return;
            }
            aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.f().c, q.a(str4, this.b, str2), new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.report.o.8
                @Override // com.mbridge.msdk.foundation.same.report.e.b
                public final void onFailed(String str5) {
                }

                @Override // com.mbridge.msdk.foundation.same.report.e.b
                public final void onSuccess(String str5) {
                }
            });
        } catch (Exception e) {
            ad.b(a, e.getMessage());
        }
    }
}
