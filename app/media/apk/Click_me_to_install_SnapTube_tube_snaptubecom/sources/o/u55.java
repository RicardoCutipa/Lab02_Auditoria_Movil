package o;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowManager;
import com.dayuwuxian.clean.guide.view.WindowSettingsGuideView;
import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes2.dex */
public final class u55 extends WindowSettingsGuideView {
    public static final a g = new a(null);
    public final WindowManager.LayoutParams e;
    public View f;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u55(Context context, String str, int i, WindowManager.LayoutParams layoutParams, Bundle bundle) {
        super(context, str, i, bundle);
        cr3.f(context, "context");
        cr3.f(str, "title");
        cr3.f(layoutParams, "param");
        this.e = layoutParams;
    }

    @Override // com.dayuwuxian.clean.guide.view.c
    public boolean a() {
        if (AppUtil.k()) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.e.type = 2038;
            } else {
                this.e.type = 2002;
            }
        } else if (!h()) {
            return false;
        } else {
            if (Build.VERSION.SDK_INT < 25) {
                this.e.type = 2005;
            } else {
                this.e.type = 2002;
            }
        }
        WindowManager.LayoutParams layoutParams = this.e;
        layoutParams.flags |= 34;
        layoutParams.dimAmount = 0.5f;
        try {
            this.f = e();
            Object systemService = d().getSystemService("window");
            cr3.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            g((WindowManager) systemService, this.f, this.e);
            return true;
        } catch (Exception e) {
            ProductionEnv.errorLog("NormalSettingsGuideView", e);
            return false;
        }
    }

    @Override // com.dayuwuxian.clean.guide.view.WindowSettingsGuideView, com.dayuwuxian.clean.guide.view.c
    public boolean b() {
        if (pl6.l() || Build.VERSION.SDK_INT > 28) {
            return false;
        }
        return true;
    }

    @Override // com.dayuwuxian.clean.guide.view.c
    public void dismiss() {
        ViewParent viewParent;
        View view = this.f;
        if (view != null) {
            viewParent = view.getParent();
        } else {
            viewParent = null;
        }
        try {
            if (viewParent != null) {
                try {
                    Object systemService = d().getSystemService("window");
                    cr3.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    ((WindowManager) systemService).removeView(this.f);
                } catch (Exception e) {
                    ProductionEnv.errorLog("NormalSettingsGuideView", e);
                }
            }
        } finally {
            this.f = null;
        }
    }

    public final void g(WindowManager windowManager, View view, WindowManager.LayoutParams layoutParams) {
        if (view != null && view.getParent() == null) {
            windowManager.addView(view, layoutParams);
        }
    }

    public final boolean h() {
        return false;
    }
}
