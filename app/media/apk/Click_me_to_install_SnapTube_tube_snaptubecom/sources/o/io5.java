package o;

import android.content.Intent;
import android.net.Uri;
/* loaded from: classes3.dex */
public abstract class io5 {
    public static Intent a(String str) {
        return new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + str));
    }
}
