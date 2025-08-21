package o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.share.e;
import java.io.File;
import java.util.List;
/* loaded from: classes4.dex */
public final class ju7 extends mu7 {
    public static final a L = new a(null);
    public Intent J;
    public o77 K;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final SnaptubeDialog a(Context context, String str, boolean z) {
            ju7 ju7Var = new ju7();
            ju7Var.b0(str);
            SnaptubeDialog n = new SnaptubeDialog.c(context).w(R.style.Theme_NoTitleTransparentDialog).o(true).p(true).s(80).q(new cc0()).r(ju7Var).t(z).v("Sys Snanptube Apk Dialog").n();
            n.show();
            cr3.e(n, "dialog");
            return n;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void a0(ju7 ju7Var, Context context, boolean z, o77 o77Var) {
        String str;
        String str2;
        cr3.f(ju7Var, "this$0");
        ju7Var.K = o77Var;
        if (!z && ju7Var.J != null && (str = o77Var.a) != null && str.length() != 0) {
            ju7Var.k();
            Intent intent = ju7Var.J;
            if (intent != null) {
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(o77Var.a)));
            }
            long d = tb6.d(di2.H(o77Var.a), 26214400L);
            if (!vv7.b(d)) {
                Context y = PhoenixApplication.y();
                q48.m(y, y.getString(R.string.no_enough_space_with_size, e08.m(d)));
                return;
            }
            NavigationManager.q1(context, ju7Var.J);
            String str3 = ju7Var.l;
            SharePopupFragment.ShareType shareType = ju7Var.j;
            Intent intent2 = ju7Var.J;
            if (intent2 != null) {
                str2 = intent2.getPackage();
            } else {
                str2 = null;
            }
            com.snaptube.premium.share.f.N(str3, shareType, str2, "SnapTube", ju7Var.A);
        }
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public void G(String str) {
        com.snaptube.premium.share.c.b("share_succeed", this.l).u("snaptube_apk").p("snaptube_apk").l(this.v).q(com.snaptube.premium.share.c.a(str)).o(com.snaptube.premium.share.c.a(this.e)).w();
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean P(String str, String str2, Intent intent) {
        String str3;
        o77 o77Var = this.K;
        if (o77Var != null && (str3 = o77Var.a) != null) {
            com.snaptube.premium.share.f.f(this.h, intent, str3, di2.a);
            return true;
        }
        this.J = intent;
        bv8.h(R.string.share_toast_processing, 0);
        return false;
    }

    @Override // o.mu7
    public List V() {
        List g = com.snaptube.premium.share.f.g(this.h);
        cr3.e(g, "getAvailableApkOptionListWithOutCopyUrl(context)");
        return g;
    }

    @Override // o.mu7
    public void Y(y67 y67Var) {
        if (y67Var != null) {
            B(this.h, y67Var);
        }
    }

    public final void b0(String str) {
        this.l = str;
        this.k = "https://dl-master.snaptube.app/installer/snaptube/latest/Click_me_to_install_SnapTube_tube_sns_share.apk";
        this.j = SharePopupFragment.ShareType.TYPE_SNAPTUBE;
    }

    @Override // o.mu7, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public View c(final Context context, SnaptubeDialog snaptubeDialog) {
        com.snaptube.premium.share.e h = new e.c().i(context).n(this).j(this.l).o(this.j).k(null).m(false).l(true).h();
        this.C = h;
        h.h(this.K, new cg3() { // from class: o.iu7
            @Override // o.cg3
            public final void a(boolean z, o77 o77Var) {
                ju7.a0(ju7.this, context, z, o77Var);
            }
        });
        View c = super.c(context, snaptubeDialog);
        cr3.e(c, "super.createView(context, snaptubeDialog)");
        return c;
    }

    @Override // o.aa3
    public void f() {
        u("apk", "https://dl-master.snaptube.app/installer/snaptube/latest/Click_me_to_install_SnapTube_tube_sns_share.apk", this.l, "snaptube_app");
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public String x() {
        String str = this.z;
        if (str != null && str.length() != 0) {
            return this.z;
        }
        return this.h.getString(R.string.share_link_msg_text);
    }
}
