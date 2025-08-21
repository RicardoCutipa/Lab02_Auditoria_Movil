package o;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class ws0 extends Dialog {
    public IPlayerGuide a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws0(Context context) {
        super(context, R.style.no_frame_dialog);
        cr3.f(context, "context");
    }

    public static final void c(ws0 ws0Var, View view) {
        cr3.f(ws0Var, "this$0");
        ws0Var.dismiss();
        ws0Var.b().e(PlayerGuideAdPos.ClEANER_UPGRADE_HOME_DIALOG);
    }

    public final IPlayerGuide b() {
        IPlayerGuide iPlayerGuide = this.a;
        if (iPlayerGuide != null) {
            return iPlayerGuide;
        }
        cr3.w("playerGuide");
        return null;
    }

    public final void d(IPlayerGuide iPlayerGuide) {
        cr3.f(iPlayerGuide, "<set-?>");
        this.a = iPlayerGuide;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_cleaner_dialog);
        m03.b0().j(PlayerGuideAdPos.ClEANER_UPGRADE_HOME_DIALOG, findViewById(R.id.ll_cleaner_upgrade));
        IPlayerGuide b0 = m03.b0();
        cr3.e(b0, "playerGuide()");
        d(b0);
        findViewById(R.id.cta).setOnClickListener(new View.OnClickListener() { // from class: o.vs0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ws0.c(ws0.this, view);
            }
        });
    }
}
