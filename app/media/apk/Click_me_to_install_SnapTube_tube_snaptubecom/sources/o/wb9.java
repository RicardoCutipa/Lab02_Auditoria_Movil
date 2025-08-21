package o;

import android.content.Context;
import android.content.DialogInterface;
/* loaded from: classes4.dex */
public final class wb9 {
    public final Context a;
    public ea9 b;

    public wb9(Context context) {
        cr3.f(context, "context");
        this.a = context;
    }

    public static final void d(wb9 wb9Var, DialogInterface dialogInterface) {
        cr3.f(wb9Var, "this$0");
        wb9Var.b = null;
    }

    public final boolean b() {
        ea9 ea9Var = this.b;
        if (ea9Var != null) {
            return ea9Var.isShowing();
        }
        return false;
    }

    public final void c() {
        if (b()) {
            return;
        }
        ea9 ea9Var = new ea9(this.a);
        ea9Var.o();
        ea9Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.vb9
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                wb9.d(wb9.this, dialogInterface);
            }
        });
        ea9Var.show();
        this.b = ea9Var;
    }
}
