package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import com.bytedance.adsdk.NP.lc.NP.seu;
import java.io.IOException;
import o.nm;
/* loaded from: classes.dex */
class XiW {
    public static com.bytedance.adsdk.NP.lc.NP.seu EW(JsonReader jsonReader) throws IOException {
        String str = null;
        seu.EW ew = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3488:
                    if (nextName.equals("mm")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals(nm.a)) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    z = jsonReader.nextBoolean();
                    break;
                case 1:
                    ew = seu.EW.EW(jsonReader.nextInt());
                    break;
                case 2:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.NP.lc.NP.seu(str, ew, z);
    }
}
