package o;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public class sy4 {
    public static Dialog a;

    /* loaded from: classes4.dex */
    public class a implements DialogInterface.OnDismissListener {
        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            sy4.a = null;
        }
    }

    public static synchronized void b() {
        synchronized (sy4.class) {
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
    }

    public static synchronized void c(Context context, String str, DialogInterface.OnCancelListener onCancelListener, boolean z) {
        synchronized (sy4.class) {
            try {
                if (!vv7.U(context)) {
                    return;
                }
                Dialog dialog = a;
                if (dialog == null) {
                    Dialog dialog2 = new Dialog(context, R.style.Theme_Translucent_Dialog);
                    a = dialog2;
                    dialog2.setCancelable(z);
                    a.setOnDismissListener(new a());
                    if (onCancelListener != null) {
                        a.setOnCancelListener(onCancelListener);
                    }
                    a.setContentView(R.layout.music_info_center_progress);
                    ((TextView) a.findViewById(R.id.title)).setText(str);
                } else {
                    try {
                        dialog.dismiss();
                    } catch (IllegalArgumentException e) {
                        e.printStackTrace();
                    }
                }
                try {
                    a.show();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
