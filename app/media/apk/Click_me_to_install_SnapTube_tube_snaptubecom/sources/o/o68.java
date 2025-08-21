package o;

import android.text.TextUtils;
/* loaded from: classes4.dex */
public class o68 {
    public static final boolean a(nf3 nf3Var) {
        if (!TextUtils.equals(nf3Var.getEventName(), "VideoPlay")) {
            return false;
        }
        Object obj = nf3Var.getPropertyMap().get("position_source");
        if (!(obj instanceof String)) {
            return false;
        }
        return TextUtils.equals((CharSequence) obj, "music_background_playlist");
    }
}
