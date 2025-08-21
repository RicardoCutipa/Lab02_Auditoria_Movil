package com.mbridge.msdk.newreward.function.c.b.a;

import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.newreward.function.common.MBridgeDailyPlayModel;
import com.mbridge.msdk.newreward.function.common.MBridgeOffsetManager;
import com.mbridge.msdk.out.MBridgeIds;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import java.util.Map;
/* loaded from: classes3.dex */
public final class b implements com.mbridge.msdk.newreward.function.c.b.b {
    @Override // com.mbridge.msdk.newreward.function.c.b.b
    public final void a(Object obj) {
        char c;
        try {
            Map map = (Map) obj;
            com.mbridge.msdk.newreward.function.c.d dVar = (com.mbridge.msdk.newreward.function.c.d) map.get(DbParams.KEY_CHANNEL_RESULT);
            Map map2 = (Map) map.get("obj_map");
            String str = (String) map.get("type");
            int hashCode = str.hashCode();
            if (hashCode == -2057274110) {
                if (str.equals("bridge_ids")) {
                    c = 2;
                }
                c = 65535;
            } else if (hashCode != -1019779949) {
                if (hashCode == 95346201 && str.equals("daily")) {
                    c = 0;
                }
                c = 65535;
            } else {
                if (str.equals("offset")) {
                    c = 1;
                }
                c = 65535;
            }
            if (c == 0) {
                if (a("daily", dVar, map2)) {
                    return;
                }
                MBridgeDailyPlayModel mBridgeDailyPlayModel = new MBridgeDailyPlayModel(((Integer) map.get("mb_ad_type")).intValue(), (String) map.get("mb_ad_pid"), (String) map.get("mb_ad_unit_id"));
                map2.put("daily", mBridgeDailyPlayModel);
                dVar.a(mBridgeDailyPlayModel);
            } else if (c != 1) {
                if (c == 2 && !a("bridge_ids", dVar, map2)) {
                    MBridgeIds mBridgeIds = new MBridgeIds((String) map.get("mb_ad_pid"), (String) map.get("mb_ad_unit_id"));
                    map2.put("bridge_ids", mBridgeIds);
                    dVar.a(mBridgeIds);
                }
            } else if (a("offset", dVar, map2)) {
            } else {
                MBridgeOffsetManager mBridgeOffsetManager = new MBridgeOffsetManager();
                map2.put("offset", mBridgeOffsetManager);
                dVar.a(mBridgeOffsetManager);
            }
        } catch (Exception e) {
            ad.a("CreateObjectReceiver", "action", e);
        }
    }

    private boolean a(String str, com.mbridge.msdk.newreward.function.c.d dVar, Map map) {
        if (map.get(str) != null) {
            dVar.a(map.get(str));
            return true;
        }
        return false;
    }
}
