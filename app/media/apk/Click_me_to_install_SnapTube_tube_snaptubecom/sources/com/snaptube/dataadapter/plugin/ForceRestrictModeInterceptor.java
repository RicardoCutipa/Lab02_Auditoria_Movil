package com.snaptube.dataadapter.plugin;

import android.text.TextUtils;
import com.snaptube.dataadapter.utils.CookieUtil;
import com.snaptube.dataadapter.youtube.Constants;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o.di6;
import o.gk6;
import o.iq3;
import o.m73;
import o.p51;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ForceRestrictModeInterceptor implements iq3 {
    private String buildCookieString(List<p51> list) {
        if (list == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (p51 p51Var : list) {
            arrayList.add(p51Var.toString());
        }
        return TextUtils.join("; ", arrayList);
    }

    private List<p51> parseCookies(m73 m73Var, String str) {
        if (m73Var != null && !TextUtils.isEmpty(str)) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : str.split(";\\s*")) {
                p51 j = p51.j(m73Var, str2.trim());
                if (j != null) {
                    arrayList.add(j);
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    private void updateCookieValue(List<p51> list, p51 p51Var, String str) {
        list.remove(p51Var);
        list.add(new p51.a().b(p51Var.e()).d(p51Var.f()).g(p51Var.i()).h(p51Var.k()).j(str).a());
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) throws IOException {
        String str;
        di6 request = aVar.request();
        request.k().d();
        if (Constants.MUSIC_HOST.equals(request.k().i())) {
            return aVar.a(request);
        }
        String q = request.k().q(Constants.QUERY_FORCE_RESTRICT_MODE_NAME);
        if (request.d(HttpHeader.KEY_COOKIE) != null) {
            str = request.d(HttpHeader.KEY_COOKIE);
        } else {
            str = "";
        }
        if (q != null && !TextUtils.isEmpty(str)) {
            List<p51> parseCookies = parseCookies(request.k(), str);
            if (parseCookies != null && !parseCookies.isEmpty()) {
                p51 prefCookie = CookieUtil.getPrefCookie(parseCookies);
                if (prefCookie == null) {
                    return aVar.a(request);
                }
                updateCookieValue(parseCookies, prefCookie, CookieUtil.buildPrefValue(prefCookie, true));
                return aVar.a(request.i().t(request.k().k().D(Constants.QUERY_FORCE_RESTRICT_MODE_NAME).f()).l(HttpHeader.KEY_COOKIE).a(HttpHeader.KEY_COOKIE, buildCookieString(parseCookies)).b());
            }
            return aVar.a(request);
        }
        return aVar.a(request);
    }
}
