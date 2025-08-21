package o;

import android.util.Log;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes.dex */
public final class ph implements mb4 {
    public static final ph a = new ph();

    @Override // o.mb4
    public void a(String str, String str2) {
        cr3.f(str, Format.Fields.TAG);
        cr3.f(str2, "message");
        Log.d(str, str2);
    }
}
