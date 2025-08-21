package k3;

import e5.i;
/* compiled from: VdmPluginUpdateParam.kt */
/* loaded from: classes.dex */
public final class h extends d3.a {
    public h() {
        boolean z5;
        String e;
        this.f1127a = "shadowHost";
        String string = e3.d.f1205h.getString("mainPluginHost", "");
        boolean z6 = true;
        if (string != null && string.length() != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            e = "https://api.v-videoapp.com/api/dev/update/check";
        } else {
            y4.f.f(string, "<this>");
            if ((string.length() <= 0 || !c1.a.k(string.charAt(i.B(string)), '/', false)) ? false : false) {
                e = e.e(string, "api/dev/update/check");
            } else {
                e = e.e(string, "/api/dev/update/check");
            }
        }
        y4.f.f(e, "<set-?>");
        this.f1128b = e;
        this.f1131f = "vidmate";
    }
}
