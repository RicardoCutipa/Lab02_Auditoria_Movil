package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import o.nm;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class vWG {
    public static com.bytedance.adsdk.NP.lc.NP.Mw EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        ArrayList arrayList = new ArrayList();
        String str = null;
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
                case 3371:
                    if (nextName.equals("it")) {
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
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.NP.lc.NP.lc EW = dZO.EW(jsonReader, oif);
                        if (EW != null) {
                            arrayList.add(EW);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case 2:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.NP.lc.NP.Mw(str, arrayList, z);
    }
}
