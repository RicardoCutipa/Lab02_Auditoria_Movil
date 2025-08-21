package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import java.io.IOException;
/* loaded from: classes.dex */
public class ypP implements pi<Float> {
    public static final ypP EW = new ypP();

    private ypP() {
    }

    @Override // com.bytedance.adsdk.NP.oA.pi
    /* renamed from: EW */
    public Float NP(JsonReader jsonReader, float f) throws IOException {
        return Float.valueOf(du.NP(jsonReader) * f);
    }
}
