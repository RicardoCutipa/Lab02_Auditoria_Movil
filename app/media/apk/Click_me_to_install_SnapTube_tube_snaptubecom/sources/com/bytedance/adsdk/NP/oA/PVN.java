package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
/* loaded from: classes.dex */
class PVN {
    public static com.bytedance.adsdk.NP.EW.NP.seu EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        boolean z;
        if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
            z = true;
        } else {
            z = false;
        }
        return new com.bytedance.adsdk.NP.EW.NP.seu(oif, fg.EW(jsonReader, oif, com.bytedance.adsdk.NP.bTk.bTk.EW(), MsH.EW, z, false));
    }
}
