package com.bytedance.sdk.openadsdk.core.dms.NP;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.dms.NP.lc;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW extends lc implements Comparable<EW> {
    public long EW;

    /* renamed from: com.bytedance.sdk.openadsdk.core.dms.NP.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0157EW {
        private final String EW;
        private final long NP;
        private lc.EnumC0158lc lc = lc.EnumC0158lc.TRACKING_URL;
        private boolean Zd = false;

        public C0157EW(String str, long j) {
            this.EW = str;
            this.NP = j;
        }

        public EW EW() {
            return new EW(this.NP, this.EW, this.lc, Boolean.valueOf(this.Zd));
        }
    }

    public EW(long j, String str, lc.EnumC0158lc enumC0158lc, Boolean bool) {
        super(str, enumC0158lc, bool);
        this.EW = j;
    }

    public static int EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        String[] split = str.split(":");
        if (split.length == 3) {
            try {
                return (int) ((Integer.parseInt(split[0]) * 3600000) + (Integer.parseInt(split[1]) * MBridgeCommon.DEFAULT_LOAD_TIMEOUT) + (Float.parseFloat(split[2]) * 1000.0f));
            } catch (Throwable unused) {
            }
        }
        return Integer.MIN_VALUE;
    }

    public boolean EW(long j) {
        return this.EW <= j && !oA();
    }

    @Override // java.lang.Comparable
    /* renamed from: EW */
    public int compareTo(EW ew) {
        if (ew != null) {
            long j = this.EW;
            long j2 = ew.EW;
            if (j > j2) {
                return 1;
            }
            return j < j2 ? -1 : 0;
        }
        return 1;
    }

    public JSONObject EW() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", lc());
        jSONObject.put("trackingMilliseconds", this.EW);
        return jSONObject;
    }
}
