package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import java.io.IOException;
/* loaded from: classes.dex */
public class UtC implements pi<Integer> {
    public static final UtC EW = new UtC();

    private UtC() {
    }

    @Override // com.bytedance.adsdk.NP.oA.pi
    /* renamed from: EW */
    public Integer NP(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(du.NP(jsonReader) * f));
    }
}
