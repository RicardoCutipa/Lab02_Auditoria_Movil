package o;

import android.app.Presentation;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.dayuwuxian.clean.guide.view.WindowSettingsGuideView;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$style;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes2.dex */
public final class j36 extends WindowSettingsGuideView {
    public static final a g = new a(null);
    public static final oc0[] h = {new oc0("Meizu", "PRO 6 Plus")};
    public final WindowManager.LayoutParams e;
    public Presentation f;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j36(Context context, String str, int i, WindowManager.LayoutParams layoutParams, Bundle bundle) {
        super(context, str, i, bundle);
        cr3.f(context, "context");
        cr3.f(str, "title");
        cr3.f(layoutParams, "param");
        this.e = layoutParams;
    }

    @Override // com.dayuwuxian.clean.guide.view.c
    public boolean a() {
        WindowManager.LayoutParams layoutParams = this.e;
        layoutParams.type = 2037;
        layoutParams.flags |= 2;
        layoutParams.dimAmount = 0.6f;
        try {
            Object systemService = d().getSystemService("window");
            cr3.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            this.f = g((WindowManager) systemService, e(), this.e);
            return true;
        } catch (Exception e) {
            ProductionEnv.errorLog("PresentationSettingsGui", e);
            return false;
        }
    }

    @Override // com.dayuwuxian.clean.guide.view.WindowSettingsGuideView, com.dayuwuxian.clean.guide.view.c
    public boolean b() {
        if (Build.VERSION.SDK_INT < 26 || ArraysKt___ArraysKt.s(h, oc0.c)) {
            return false;
        }
        return super.b();
    }

    @Override // com.dayuwuxian.clean.guide.view.c
    public void dismiss() {
        Presentation presentation = this.f;
        if (presentation != null) {
            presentation.dismiss();
        }
    }

    public final Presentation g(WindowManager windowManager, View view, WindowManager.LayoutParams layoutParams) {
        Display defaultDisplay;
        if (view != null && view.getParent() == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                defaultDisplay = d().getDisplay();
            } else {
                defaultDisplay = windowManager.getDefaultDisplay();
            }
            Presentation presentation = new Presentation(view.getContext(), defaultDisplay, R$style.bottom_sheet_no_frame_dialog);
            presentation.setContentView(view);
            Window window = presentation.getWindow();
            if (window != null) {
                window.setAttributes(layoutParams);
            }
            presentation.setCanceledOnTouchOutside(true);
            presentation.show();
            return presentation;
        }
        return null;
    }
}
