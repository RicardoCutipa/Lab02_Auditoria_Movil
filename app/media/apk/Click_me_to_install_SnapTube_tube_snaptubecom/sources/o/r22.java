package o;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$style;
/* loaded from: classes4.dex */
public abstract class r22 extends Dialog implements DialogInterface {
    public r22(Context context) {
        this(context, R$style.bottom_sheet_no_frame_dialog);
    }

    public int c() {
        return 0;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (vv7.U(getContext()) && isShowing()) {
            super.dismiss();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (vv7.U(getContext())) {
            try {
                super.show();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(new RuntimeException("isActivityValid:" + vv7.U(getContext()), e));
            }
            a();
        }
    }

    public r22(Context context, int i) {
        super(context, i);
        int c = c();
        if (c != 0) {
            setContentView(c);
        }
        d();
    }

    public void a() {
    }

    public void d() {
    }
}
