package com.snaptube.premium.share.request;

import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.share.c;
import com.snaptube.premium.share.f;
import o.c87;
import o.fb1;
import o.q18;
import o.u67;
import o.u87;
import o.un;
import o.w3;
import o.yh;
/* loaded from: classes4.dex */
public class a implements c87 {

    /* renamed from: com.snaptube.premium.share.request.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0439a implements w3 {
        public C0439a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(SharelinkResponse sharelinkResponse) {
            if (sharelinkResponse != null && sharelinkResponse.getResultStatus() != null && !f.I(sharelinkResponse.getResultStatus().statusCode)) {
                sharelinkResponse.shortenUrl = sharelinkResponse.originalUrl;
            }
        }
    }

    public static /* synthetic */ void i(String str, String str2, long j, String str3, String str4, u87 u87Var) {
        String str5;
        if (u87Var == null) {
            str5 = "sharelinkResponse is null";
        } else if (u87Var.getResultStatus() != null && !f.I(u87Var.getResultStatus().statusCode)) {
            str5 = u87Var.getResultStatus().statusDescription;
        } else {
            str5 = null;
        }
        if (str5 != null) {
            c.b("share_url_produce_failed", str).k(str5).u(str2).j(System.currentTimeMillis() - j).p(str3).l(str4).w();
            return;
        }
        if (u87Var instanceof SharelinkResponse) {
            str4 = ((SharelinkResponse) u87Var).shortenUrl;
        }
        c.b("share_url_produce_success", str).j(System.currentTimeMillis() - j).u(str2).p(str3).l(str4).w();
    }

    public static /* synthetic */ void j(String str, long j, String str2, String str3, String str4, Throwable th) {
        c.b("share_url_produce_failed", str).k(th.getMessage()).j(System.currentTimeMillis() - j).u(str2).p(str3).l(str4).w();
    }

    @Override // o.c87
    public rx.c a(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9) {
        return b(str, str2, str3, str4, i, str5, str6, str7, str8, null, null, str9, true);
    }

    @Override // o.c87
    public rx.c b(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z) {
        if ("user".equals(str2)) {
            return f(str, str2, str5, str6, str11);
        }
        return g(str2, str, str3, str4, i, str5, str6, str7, str8, str9, str10, str11, z);
    }

    public final String e() {
        if (u67.a.a()) {
            return "newsharelink";
        }
        return "oldsharelink";
    }

    public final rx.c f(String str, String str2, String str3, String str4, String str5) {
        return h(((un) fb1.a(PhoenixApplication.y())).d().a(str, str2, str4, str3, "stShare", str5).x0(q18.c).W(yh.c()), str3, str5, "", "");
    }

    public final rx.c g(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z) {
        String e;
        if ("apk".equalsIgnoreCase(str)) {
            e = "shareapp";
        } else {
            e = e();
        }
        rx.c w = ((un) fb1.a(PhoenixApplication.y())).d().b(str, str2, str3, str4, i, str5, str6, str7, str8, "stShare", str9, str10, str11, e).x0(q18.c).W(yh.c()).w(new C0439a());
        if (z) {
            return h(w, str5, str11, str3, "");
        }
        return w;
    }

    public final rx.c h(rx.c cVar, final String str, final String str2, final String str3, final String str4) {
        final long currentTimeMillis = System.currentTimeMillis();
        return cVar.w(new w3() { // from class: o.wh5
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.premium.share.request.a.i(str, str2, currentTimeMillis, str4, str3, (u87) obj);
            }
        }).v(new w3() { // from class: o.xh5
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.premium.share.request.a.j(str, currentTimeMillis, str2, str4, str3, (Throwable) obj);
            }
        });
    }
}
