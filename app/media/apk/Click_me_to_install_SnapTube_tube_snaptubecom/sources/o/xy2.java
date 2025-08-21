package o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Map;
/* loaded from: classes4.dex */
public abstract class xy2 {
    public static final void a(Context context, Intent intent) {
        Uri data;
        cr3.f(context, "context");
        if (intent != null && (data = intent.getData()) != null) {
            Uri.Builder buildUpon = data.buildUpon();
            for (Map.Entry entry : kf8.b(data).entrySet()) {
                if (TextUtils.equals((CharSequence) entry.getValue(), "*|google_form_udid|*")) {
                    cr3.e(buildUpon, "fillUriBuilder");
                    kf8.c(buildUpon, (String) entry.getKey(), eb8.g(context));
                }
            }
            intent.setData(buildUpon.build());
        }
    }
}
