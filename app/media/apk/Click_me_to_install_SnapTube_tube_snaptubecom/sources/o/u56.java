package o;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public class u56 {
    public static Dialog a;

    public static Dialog a(Context context, int i, DialogInterface.OnDismissListener onDismissListener) {
        if (!vv7.U(context)) {
            return null;
        }
        Dialog dialog = new Dialog(context, R.style.loading_dialog);
        dialog.setContentView(LayoutInflater.from(context).inflate(i, (ViewGroup) null));
        Window window = dialog.getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        dialog.setOnDismissListener(onDismissListener);
        dialog.show();
        return dialog;
    }

    public static void b() {
        Dialog dialog = a;
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
            a = null;
        }
    }

    public static void c(Context context, Dialog dialog) {
        if (vv7.U(context) && dialog != null && dialog.isShowing()) {
            try {
                dialog.dismiss();
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
        }
    }

    public static void d(Context context, Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (vv7.U(context) && dialog != null) {
            dialog.setOnDismissListener(onDismissListener);
            if (!dialog.isShowing()) {
                dialog.show();
            }
        }
    }
}
