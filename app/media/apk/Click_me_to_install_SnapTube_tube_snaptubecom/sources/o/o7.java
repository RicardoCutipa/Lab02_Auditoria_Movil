package o;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public class o7 {
    public final Context a;
    public Map b = new HashMap();

    public o7(Context context) {
        this.a = context.getApplicationContext();
    }

    public u9 a(String str) {
        return (u9) this.b.get(str);
    }

    public u9 b(String str, PubnativeAdModel pubnativeAdModel) {
        return (u9) this.b.put(str, u9.c(this.a, str, pubnativeAdModel));
    }

    public u9 c(String str) {
        return (u9) this.b.remove(str);
    }
}
