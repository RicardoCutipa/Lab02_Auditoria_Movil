package o;

import android.net.Uri;
/* loaded from: classes2.dex */
public abstract /* synthetic */ class f41 {
    public static long a(g41 g41Var) {
        return g41Var.get("exo_len", -1L);
    }

    public static Uri b(g41 g41Var) {
        String str = g41Var.get("exo_redir", (String) null);
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }
}
