package j3;

import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import java.util.Map;
/* compiled from: InitWorkflowHelper.kt */
/* loaded from: classes.dex */
public final class d {
    public static final long a(PluginConfig pluginConfig) {
        String str;
        Map<String, PluginConfig.FileInfo> map;
        PluginConfig.FileInfo fileInfo;
        if (pluginConfig != null && (map = pluginConfig.plugins) != null && (fileInfo = map.get("vidmate")) != null) {
            str = fileInfo.pluginVersion;
        } else {
            str = null;
        }
        if (str == null) {
            return 0L;
        }
        Long v5 = e5.f.v(str);
        if (v5 == null) {
            Long v6 = e5.f.v(e5.g.y(str, ".", ""));
            if (v6 != null) {
                return v6.longValue();
            }
            return -1L;
        }
        return v5.longValue();
    }

    public static final String b(PluginConfig pluginConfig) {
        String str;
        if (pluginConfig == null) {
            return "null";
        }
        PluginConfig.FileInfo fileInfo = pluginConfig.plugins.get("vidmate");
        if (fileInfo != null) {
            str = fileInfo.pluginVersion;
        } else {
            str = null;
        }
        if (str == null) {
            return "noPlugin";
        }
        return str;
    }

    public static final long c(d3.b bVar) {
        String str;
        boolean z5 = c.f2079a;
        if (bVar != null) {
            str = bVar.f1137a;
        } else {
            str = null;
        }
        if (str == null) {
            return 0L;
        }
        return c.f(str);
    }
}
