package com.bytedance.adsdk.NP.oA;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
/* loaded from: classes.dex */
public class KW implements pi<PointF> {
    public static final KW EW = new KW();

    private KW() {
    }

    @Override // com.bytedance.adsdk.NP.oA.pi
    /* renamed from: EW */
    public PointF NP(JsonReader jsonReader, float f) throws IOException {
        JsonToken peek = jsonReader.peek();
        if (peek == JsonToken.BEGIN_ARRAY) {
            return du.NP(jsonReader, f);
        }
        if (peek == JsonToken.BEGIN_OBJECT) {
            return du.NP(jsonReader, f);
        }
        if (peek == JsonToken.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(String.valueOf(peek)));
    }
}
