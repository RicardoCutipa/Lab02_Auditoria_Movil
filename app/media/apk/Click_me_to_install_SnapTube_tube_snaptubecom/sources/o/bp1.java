package o;

import android.util.Log;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.wandoujia.base.config.DomainKey;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class bp1 {
    public static Map b;
    public static final bp1 a = new bp1();
    public static final List c = vu0.m("online-config.thejeu.com", "online-config.nexttop.net");

    public static final String b() {
        return GlobalConfig.getGenericSharedPrefs().getString("key_online_domain", "online-config.thejeu.com");
    }

    public static final void e() {
        DomainKey[] values;
        Map map;
        String prefContentConfigString = GlobalConfig.getPrefContentConfigString("key.new_host_config");
        if (prefContentConfigString != null && !wq7.A(prefContentConfigString)) {
            try {
                JSONObject jSONObject = new JSONObject(prefContentConfigString);
                b = new LinkedHashMap();
                for (DomainKey domainKey : DomainKey.values()) {
                    JSONArray optJSONArray = jSONObject.optJSONArray(domainKey.getRemoteKey());
                    if (optJSONArray != null && (map = b) != null) {
                        List list = (List) map.put(domainKey.getRemoteKey(), a.f(optJSONArray));
                    }
                }
            } catch (JSONException e) {
                Log.d("DomainConfig", "getRemoteNewHostConfig: ex=" + e.getMessage());
            }
        }
    }

    public static final void h(String str) {
        if (str != null) {
            GlobalConfig.getGenericSharedPrefs().edit().putString("key_online_domain", str).apply();
        }
    }

    public final String a(String str, List list) {
        cr3.f(str, "remoteKey");
        cr3.f(list, "remoteBackupDomainList");
        String string = GlobalConfig.getGenericSharedPrefs().getString(str + "_local", null);
        if (string != null && !wq7.A(string) && list.contains(string)) {
            return string;
        }
        if (list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    public final List c() {
        return c;
    }

    public final Map d() {
        return b;
    }

    public final List f(JSONArray jSONArray) {
        if (jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList(jSONArray.length());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.optString(i));
            }
            return arrayList;
        }
        return vu0.j();
    }

    public final void g(String str, String str2) {
        cr3.f(str, "remoteKey");
        cr3.f(str2, SiteExtractLog.INFO_HOST);
        GlobalConfig.getGenericSharedPrefs().edit().putString(str + "_local", str2).apply();
    }
}
