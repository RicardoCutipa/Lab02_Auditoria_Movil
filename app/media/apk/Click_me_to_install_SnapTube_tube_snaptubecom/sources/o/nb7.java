package o;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class nb7 {
    public final Context a;
    public Dialog b;

    public nb7(Context context, DialogInterface.OnCancelListener onCancelListener, boolean z) {
        Dialog dialog;
        this.a = context;
        if (this.b == null && context != null) {
            Dialog dialog2 = new Dialog(context, R.style.no_frame_dialog);
            this.b = dialog2;
            dialog2.setCancelable(z);
            Dialog dialog3 = this.b;
            if (dialog3 != null) {
                dialog3.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.mb7
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        nb7.b(nb7.this, dialogInterface);
                    }
                });
            }
            if (onCancelListener != null && (dialog = this.b) != null) {
                dialog.setOnCancelListener(onCancelListener);
            }
            Dialog dialog4 = this.b;
            if (dialog4 != null) {
                dialog4.setContentView(R.layout.dialog_simple_progress);
                return;
            }
            return;
        }
        c();
    }

    public static final void b(nb7 nb7Var, DialogInterface dialogInterface) {
        cr3.f(nb7Var, "this$0");
        nb7Var.b = null;
    }

    public final void c() {
        try {
            Dialog dialog = this.b;
            if (dialog != null) {
                dialog.dismiss();
            }
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        this.b = null;
    }

    public final void d() {
        Window window;
        if (!vv7.U(this.a)) {
            return;
        }
        Dialog dialog = this.b;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        Dialog dialog2 = this.b;
        if (dialog2 != null) {
            dialog2.show();
        }
    }
}
