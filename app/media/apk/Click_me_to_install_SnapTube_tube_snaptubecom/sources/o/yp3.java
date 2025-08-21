package o;

import android.content.Intent;
/* loaded from: classes3.dex */
public abstract class yp3 {
    public static final String a(Intent intent) {
        cr3.f(intent, "<this>");
        String uri = intent.toUri(1);
        cr3.e(uri, "this.toUri(Intent.URI_INTENT_SCHEME)");
        return uri;
    }
}
