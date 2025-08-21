package com.snaptube.premium.selfupgrade;

import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import o.cr3;
import o.es1;
import o.nf1;
import o.nf3;
import o.vv7;
/* loaded from: classes4.dex */
public final class a {
    public static final a a = new a();
    public static boolean b;
    public static boolean c;
    public static RunnableC0432a d;

    /* renamed from: com.snaptube.premium.selfupgrade.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class RunnableC0432a implements Runnable {
        public final PopupWindow a;

        public RunnableC0432a(PopupWindow popupWindow) {
            cr3.f(popupWindow, "popupWindow");
            this.a = popupWindow;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.isShowing() && this.a.getContentView() != null && vv7.U(this.a.getContentView().getContext())) {
                this.a.dismiss();
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public final String a;
        public final boolean b;

        public b() {
            this(null, false, 3, null);
        }

        public final String a() {
            return this.a;
        }

        public final boolean b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                return cr3.a(this.a, bVar.a) && this.b == bVar.b;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = this.a.hashCode() * 31;
            boolean z = this.b;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return hashCode + i;
        }

        public String toString() {
            String str = this.a;
            boolean z = this.b;
            return "UpgradeSnackBarData(from=" + str + ", isShowAction=" + z + ")";
        }

        public b(String str, boolean z) {
            cr3.f(str, "from");
            this.a = str;
            this.b = z;
        }

        public /* synthetic */ b(String str, boolean z, int i, nf1 nf1Var) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z);
        }
    }

    public static final void i(View view, b bVar, View view2) {
        cr3.f(view, "$view");
        cr3.f(bVar, "$config");
        NavigationManager.F0(view.getContext(), bVar.a());
        a.d("click_no_enough_space_guide_popup_clean_up");
    }

    public static final void j(View view) {
        cr3.f(view, "$view");
        Handler handler = view.getHandler();
        if (handler != null) {
            handler.removeCallbacks(a.c());
        }
    }

    public final RunnableC0432a c() {
        RunnableC0432a runnableC0432a = d;
        if (runnableC0432a != null) {
            return runnableC0432a;
        }
        cr3.w("closeRunnable");
        return null;
    }

    public final void d(String str) {
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Upgrade");
        e.setAction(str);
        es1.a(e);
        e.reportEvent();
    }

    public final void e(boolean z) {
        b = z;
    }

    public final void f(boolean z) {
        c = z;
    }

    public final void g(RunnableC0432a runnableC0432a) {
        cr3.f(runnableC0432a, "<set-?>");
        d = runnableC0432a;
    }

    public final void h(final View view, final b bVar) {
        int i;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(bVar, "config");
        if (view.getContext() != null && vv7.U(view.getContext())) {
            PopupWindow popupWindow = new PopupWindow(view, -1, -2, true);
            View inflate = LayoutInflater.from(view.getContext()).inflate(R.layout.popup_install_apk_tips, (ViewGroup) null);
            View findViewById = inflate.findViewById(R.id.popup_action);
            cr3.e(findViewById, "actionView");
            if (bVar.b()) {
                i = 0;
            } else {
                i = 8;
            }
            findViewById.setVisibility(i);
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.ee8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.snaptube.premium.selfupgrade.a.i(view, bVar, view2);
                }
            });
            popupWindow.setOutsideTouchable(false);
            popupWindow.setAnimationStyle(R.style.popUpWindow_anim_style);
            popupWindow.setBackgroundDrawable(new ColorDrawable(805306368));
            popupWindow.setContentView(inflate);
            popupWindow.showAtLocation(view, 80, 0, 0);
            d("no_enough_space_guide_popup");
            g(new RunnableC0432a(popupWindow));
            view.getHandler().postDelayed(c(), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: o.fe8
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    com.snaptube.premium.selfupgrade.a.j(view);
                }
            });
        }
    }
}
