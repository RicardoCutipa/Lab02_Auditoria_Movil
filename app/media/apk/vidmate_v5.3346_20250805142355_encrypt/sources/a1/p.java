package a1;

import android.content.Context;
import android.content.res.Resources;
import com.video.fun.app.R;
import javax.annotation.Nullable;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f73a;

    /* renamed from: b  reason: collision with root package name */
    public final String f74b;

    public p(Context context) {
        n.g(context);
        Resources resources = context.getResources();
        this.f73a = resources;
        this.f74b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    @Nullable
    public final String a(String str) {
        int identifier = this.f73a.getIdentifier(str, "string", this.f74b);
        if (identifier == 0) {
            return null;
        }
        return this.f73a.getString(identifier);
    }
}
