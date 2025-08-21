package o;

import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.utils.PluginContextUtil;
/* loaded from: classes3.dex */
public class jz {
    public static void a(int i, String str, String str2, long j) {
        vh6.k().setEventName("Api").setAction("fail").setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "/api/availability").setProperty("error_no", String.valueOf(i)).setProperty("error", str).setProperty("extra_info", str2).setProperty(IntentUtil.DURATION, Long.valueOf(j)).reportEvent();
    }

    public static void b(int i, long j, long j2) {
        mf3 property = vh6.k().setEventName("Api").setAction("ok").setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "/api/availability").setProperty("error_no", String.valueOf(i)).setProperty("extra_info", String.valueOf(j)).setProperty(IntentUtil.DURATION, Long.valueOf(j2));
        property.setProperty("arg1", "SimCountry:" + xv7.e(PluginContextUtil.getAppContext()) + "|ServerCountry:" + gm3.d().f().k()).reportEvent();
    }
}
