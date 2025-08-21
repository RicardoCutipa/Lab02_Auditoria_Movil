package o;

import android.content.Context;
import android.content.DialogInterface;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.dialog.SnaptubeDialog;
/* loaded from: classes3.dex */
public class hx5 {
    public static boolean a = false;

    public static SnaptubeDialog a(Context context, gx5 gx5Var, DialogInterface.OnDismissListener onDismissListener) {
        SnaptubeDialog n = new SnaptubeDialog.c(context).w(R.style.Theme_NoTitleTransparentDialog).o(true).p(false).s(17).q(new qj0()).r(gx5Var).u(onDismissListener).v("Plugin Dialog").n();
        n.show();
        return n;
    }

    public static void b(PluginId pluginId, String str) {
        PhoenixApplication.H().Q(pluginId, str);
    }
}
