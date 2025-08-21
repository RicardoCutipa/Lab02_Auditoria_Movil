package com.bytedance.adsdk.ugeno.Zd;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Zd.NP;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dZO {
    public static NP.EW EW(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        NP.EW ew = new NP.EW();
        Uri parse = Uri.parse(com.bytedance.adsdk.ugeno.lc.NP.EW(str, jSONObject));
        if (parse == null) {
            return null;
        }
        if (!TextUtils.isEmpty(parse.getScheme())) {
            ew.EW(parse.getScheme());
        }
        String authority = parse.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            authority = parse.getPath();
        }
        ew.NP(authority);
        HashMap hashMap = new HashMap();
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() > 0) {
            for (String str2 : queryParameterNames) {
                hashMap.put(str2, com.bytedance.adsdk.ugeno.lc.NP.EW(parse.getQueryParameter(str2), jSONObject));
            }
        }
        ew.EW(hashMap);
        return ew;
    }
}
