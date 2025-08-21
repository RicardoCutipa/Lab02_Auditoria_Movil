package o;

import android.content.Intent;
/* loaded from: classes3.dex */
public abstract class zp3 {
    public static final void a(Intent intent, String str, String str2) {
        cr3.f(intent, "<this>");
        cr3.f(str, "key");
        if (str2 != null) {
            intent.putExtra(str, str2);
        }
    }
}
