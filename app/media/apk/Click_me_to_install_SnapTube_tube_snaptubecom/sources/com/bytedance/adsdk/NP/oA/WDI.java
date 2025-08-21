package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
/* loaded from: classes.dex */
public class WDI implements pi<com.bytedance.adsdk.NP.oIF.lc> {
    public static final WDI EW = new WDI();

    private WDI() {
    }

    @Override // com.bytedance.adsdk.NP.oA.pi
    /* renamed from: EW */
    public com.bytedance.adsdk.NP.oIF.lc NP(JsonReader jsonReader, float f) throws IOException {
        boolean z;
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jsonReader.beginArray();
        }
        float nextDouble = (float) jsonReader.nextDouble();
        float nextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z) {
            jsonReader.endArray();
        }
        return new com.bytedance.adsdk.NP.oIF.lc((nextDouble / 100.0f) * f, (nextDouble2 / 100.0f) * f);
    }
}
