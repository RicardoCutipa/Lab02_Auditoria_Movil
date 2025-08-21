package com.snaptube.plugin;

import android.text.TextUtils;
import com.dayuwuxian.em.api.proto.PluginInfo;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import o.d03;
import o.ny5;
/* loaded from: classes3.dex */
public final class PluginInfoCache {
    public final Map a = new ConcurrentHashMap();

    public static String a(String str) {
        return "PLUGIN_INFO_" + str;
    }

    public PluginInfo b(PluginId pluginId) {
        if (pluginId == null) {
            return null;
        }
        PluginInfo pluginInfo = (PluginInfo) this.a.get(pluginId.getName());
        if (pluginInfo != null) {
            return pluginInfo;
        }
        String string = Config.c0().getString(a(pluginId.getName()), "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            PluginInfo pluginInfo2 = (PluginInfo) d03.c(string, new TypeToken<PluginInfo>() { // from class: com.snaptube.plugin.PluginInfoCache.1
            }.getType());
            if (pluginInfo2 != null && ny5.w(pluginInfo2) && ny5.y(pluginId.getRequiredMinVersion(), pluginInfo2.version)) {
                this.a.put(pluginInfo2.name, pluginInfo2);
            }
            return pluginInfo2;
        } catch (JsonParseException e) {
            e.printStackTrace();
            return null;
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
            return null;
        }
    }

    public boolean c() {
        Map map = this.a;
        if (map != null && !map.isEmpty()) {
            return true;
        }
        return false;
    }

    public void d(PluginInfo pluginInfo) {
        if (pluginInfo != null && ny5.w(pluginInfo)) {
            this.a.put(pluginInfo.name, pluginInfo);
            String a = a(pluginInfo.name);
            try {
                Config.c0().edit().putString(a, d03.h(pluginInfo)).apply();
            } catch (Exception e) {
                ProductionEnv.logException("ToJsonException", e);
            }
        }
    }
}
