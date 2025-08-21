package o;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.view.BaseGuideView;
import com.snaptube.premium.R;
import java.util.Map;
/* loaded from: classes3.dex */
public class s55 extends BaseGuideView {
    public final u03 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s55(PlayerGuideAdPos playerGuideAdPos, u03 u03Var) {
        super(playerGuideAdPos);
        cr3.f(playerGuideAdPos, AdFbPostKey.AD_POS);
        this.f = u03Var;
    }

    public static final void l(s55 s55Var, View view) {
        Map map;
        cr3.f(s55Var, "this$0");
        IPlayerGuide d = s55Var.d();
        PlayerGuideAdPos c = s55Var.c();
        u03 u03Var = s55Var.f;
        if (u03Var != null) {
            map = u03Var.b();
        } else {
            map = null;
        }
        d.w(c, map);
        s55Var.e("click");
    }

    public static final void m(Dialog dialog, s55 s55Var, View view) {
        cr3.f(dialog, "$dialog");
        cr3.f(s55Var, "this$0");
        dialog.dismiss();
        s55Var.e("close");
    }

    public static final void n(s55 s55Var, DialogInterface dialogInterface) {
        cr3.f(s55Var, "this$0");
        u03 u03Var = s55Var.f;
        if (u03Var != null) {
            u03Var.a();
        }
    }

    @Override // com.snaptube.player_guide.view.BaseGuideView
    public boolean f() {
        if (b() == null) {
            return false;
        }
        View b = bv8.b(b(), R.layout.guide_normal_dialog);
        if (!d().k(c(), b, Boolean.TRUE)) {
            return false;
        }
        cr3.e(b, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        return k(b);
    }

    public final u03 j() {
        return this.f;
    }

    public final boolean k(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!uv7.b(b())) {
            return false;
        }
        Activity b = b();
        cr3.c(b);
        final Dialog dialog = new Dialog(b, R.style.no_frame_dialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(17170445);
        }
        TextView textView = (TextView) view.findViewById(R.id.guide_cta);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: o.p55
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    s55.l(s55.this, view2);
                }
            });
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.maybeLater);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.q55
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    s55.m(dialog, this, view2);
                }
            });
        }
        Boolean b2 = com.snaptube.player_guide.h.b(d().c().g(c()), IPlayerGuideConfig.Key.DISMISS_DIALOG_ON_TOUCH_OUTSIDE.getName(), Boolean.TRUE);
        cr3.e(b2, "cancel");
        dialog.setCanceledOnTouchOutside(b2.booleanValue());
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.r55
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                s55.n(s55.this, dialogInterface);
            }
        });
        dialog.show();
        e("show");
        return true;
    }
}
