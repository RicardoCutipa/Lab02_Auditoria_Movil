package o;

import com.snaptube.extractor.pluginlib.models.ExtractError;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public class km5 extends xw5 implements pd3 {
    public km5(Class cls, Object obj, Map map) {
        super(cls, obj, map);
    }

    private static Map h() {
        HashMap hashMap = new HashMap();
        xw5.e(hashMap, "onPartialExtractResultUpdated#String", String.class);
        return hashMap;
    }

    public static km5 i(Object obj) {
        if (obj == null) {
            return null;
        }
        Class<?> cls = obj.getClass();
        try {
            return new km5(cls, obj, xw5.g(cls, h()));
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // o.pd3
    public void a(ExtractResult extractResult) {
        if (extractResult != null && extractResult.b() == ExtractError.OK) {
            try {
                f("onPartialExtractResultUpdated#String", Void.class, null, extractResult.v().toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
