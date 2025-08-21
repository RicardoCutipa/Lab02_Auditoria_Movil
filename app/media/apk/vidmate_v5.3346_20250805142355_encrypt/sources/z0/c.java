package z0;

import a1.f0;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.video.fun.app.R;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
@Deprecated
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d  reason: collision with root package name */
    public static final Object f4829d = new Object();
    @GuardedBy("sLock")
    public static c e;

    /* renamed from: a  reason: collision with root package name */
    public final String f4830a;

    /* renamed from: b  reason: collision with root package name */
    public final Status f4831b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f4832c;

    public c(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("google_app_measurement_enable", "integer", resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
        if (identifier != 0) {
            this.f4832c = !(resources.getInteger(identifier) != 0);
        } else {
            this.f4832c = false;
        }
        f0.a(context);
        String str = f0.f58c;
        if (str == null) {
            Resources resources2 = context.getResources();
            int identifier2 = resources2.getIdentifier("google_app_id", "string", resources2.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
            if (identifier2 == 0) {
                str = null;
            } else {
                str = resources2.getString(identifier2);
            }
        }
        if (TextUtils.isEmpty(str)) {
            this.f4831b = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
            this.f4830a = null;
            return;
        }
        this.f4830a = str;
        this.f4831b = Status.e;
    }

    public static c a(String str) {
        c cVar;
        synchronized (f4829d) {
            cVar = e;
            if (cVar == null) {
                StringBuilder sb = new StringBuilder(str.length() + 34);
                sb.append("Initialize must be called before ");
                sb.append(str);
                sb.append(".");
                throw new IllegalStateException(sb.toString());
            }
        }
        return cVar;
    }
}
