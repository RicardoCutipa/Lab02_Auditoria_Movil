package o;

import androidx.fragment.app.Fragment;
/* loaded from: classes3.dex */
public final class sx4 {
    public static final sx4 a = new sx4();

    public static final zx4 a(String str, Fragment fragment, String str2, yc3 yc3Var, zf3 zf3Var, wc3 wc3Var, int i, int i2) {
        cr3.f(fragment, "fragment");
        if ("snaptube.intent.action.LISTEN_ALL".equals(str)) {
            return new h44(fragment, str2, yc3Var, zf3Var, wc3Var, i, i2);
        }
        return new yr1(fragment, str2, yc3Var, zf3Var, wc3Var, i, i2);
    }
}
