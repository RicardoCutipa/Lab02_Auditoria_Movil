package com.snaptube.dataadapter.plugin.cache;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import o.di6;
import o.gk6;
import o.gy5;
import o.iq3;
/* loaded from: classes3.dex */
class CommonParamInterceptor implements iq3 {
    private static final String[] defaultDomains = {"snaptube.app", "snaptubevideo.com", "snaptube.in", IntentUtil.INTERNAL_URL_HOST, "dayuwuxian.com", "getsnap.link", "xxxtube.in"};
    private static List<String> domains;
    private final Context appContext;

    public CommonParamInterceptor(Context context) {
        this.appContext = context.getApplicationContext();
    }

    private static List<String> getDefaultDomains() {
        return Arrays.asList(defaultDomains);
    }

    private static List<String> getDomains() {
        List<String> list = domains;
        if (list == null || list.isEmpty()) {
            domains = getDefaultDomains();
        }
        return domains;
    }

    private static boolean isOurHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (domains == null) {
            domains = getDomains();
        }
        for (String str2 : domains) {
            if (str.endsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) throws IOException {
        String m73Var;
        int checkSelfPermission;
        di6 request = aVar.request();
        if (isOurHost(request.k().i())) {
            di6.a i = request.i();
            i.t(ReqParamUtils.addCommonParam(request.k()));
            request = i.b();
        }
        try {
            return aVar.a(request);
        } catch (SecurityException e) {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 23) {
                checkSelfPermission = this.appContext.checkSelfPermission("android.permission.INTERNET");
                if (checkSelfPermission != 0) {
                    z = false;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("INTERNET permission granted: ");
            sb.append(z);
            sb.append(", url: ");
            if (request.k() == null) {
                m73Var = null;
            } else {
                m73Var = request.k().toString();
            }
            sb.append(m73Var);
            IOException iOException = new IOException(sb.toString(), e);
            gy5.b(iOException);
            throw iOException;
        }
    }
}
