package o;

import android.os.Bundle;
import org.json.JSONArray;
/* loaded from: classes3.dex */
public final class j53 implements oh6 {
    public static final j53 a = new j53();

    @Override // o.oh6
    public boolean a(JSONArray jSONArray, Bundle bundle) {
        cr3.f(jSONArray, "condition");
        cr3.f(bundle, "bundle");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            if (cr3.a(jSONArray.optString(i), vl5.b(bundle))) {
                return true;
            }
        }
        return false;
    }
}
