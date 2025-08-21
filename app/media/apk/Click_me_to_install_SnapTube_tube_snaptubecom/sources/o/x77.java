package o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.share.e;
import com.snaptube.premium.share.model.ShareParamsConfig;
import com.snaptube.premium.share.request.SharelinkResponse;
import com.snaptube.premium.share.view.AbsShareDialogLayoutImpl;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import o.y77;
/* loaded from: classes4.dex */
public class x77 extends d77 {
    public Intent X;
    public com.snaptube.premium.share.e Z;
    public TextView c0;
    public Group d0;
    public o77 W = null;
    public boolean Y = true;
    public int a0 = -1;
    public List b0 = new ArrayList();

    /* loaded from: classes4.dex */
    public class a implements cg3 {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // o.cg3
        public void a(boolean z, o77 o77Var) {
            String packageName;
            x77.this.W = o77Var;
            if (!z) {
                x77 x77Var = x77.this;
                if (x77Var.X != null && o77Var.a != null) {
                    x77Var.k();
                    x77.this.X.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(o77Var.a)));
                    long max = Math.max(di2.H(o77Var.a), 26214400L);
                    if (!vv7.b(max)) {
                        Context y = PhoenixApplication.y();
                        q48.m(y, y.getString(R.string.no_enough_space_with_size, e08.m(max)));
                        return;
                    }
                    if (x77.this.X.getComponent() == null) {
                        packageName = null;
                    } else {
                        packageName = x77.this.X.getComponent().getPackageName();
                    }
                    if (TextUtils.equals("com.whatsapp", packageName)) {
                        String r = AbsShareDialogLayoutImpl.r(x77.this.v(), x77.this.x(), x77.this.v);
                        Context context = this.a;
                        x77 x77Var2 = x77.this;
                        com.snaptube.premium.share.f.c(context, x77Var2.X, x77Var2.W, r, x77.this.Y);
                    }
                    NavigationManager.q1(this.a, x77.this.X);
                    x77 x77Var3 = x77.this;
                    com.snaptube.premium.share.f.N(x77Var3.l, x77Var3.j, x77Var3.X.getPackage(), "SnapTube", x77.this.A);
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements bg3 {
        public b() {
        }

        @Override // o.bg3
        public void a(boolean z, String str) {
            if (x77.this.W != null) {
                x77.this.W.b = str;
            }
        }
    }

    public static SnaptubeDialog q0(Context context, String str, String str2, String str3, SharePopupFragment.ShareType shareType, SharePopupFragment.DialogType dialogType, boolean z) {
        x77 x77Var = new x77();
        x77Var.s0(str);
        x77Var.V = str3;
        SnaptubeDialog n = new SnaptubeDialog.c(context).w(R.style.Theme_NoTitleTransparentDialog).o(true).p(true).s(80).q(new cc0()).r(x77Var).t(z).v("Share Snaptube Dialog").n();
        n.show();
        com.snaptube.premium.share.f.L(str, shareType, dialogType);
        com.snaptube.premium.share.c.b("click_share", str).r(str2).u("snaptube_app").c(str3).w();
        return n;
    }

    public static SnaptubeDialog r0(Context context, String str, String str2, String str3, boolean z) {
        return q0(context, str, str2, str3, SharePopupFragment.ShareType.TYPE_SNAPTUBE, SharePopupFragment.DialogType.DIALOG_TYPE_SNAPTUBE, z);
    }

    private void w0(String str) {
        com.snaptube.premium.share.c.b(str, this.l).u("snaptube_app").c(this.V).w();
    }

    @Override // o.d77, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean A() {
        return false;
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public void D() {
        super.D();
        ju7.L.a(this.h, this.l, true);
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean F() {
        ShareParamsConfig shareParamsConfig = com.snaptube.premium.share.f.g;
        if (shareParamsConfig != null) {
            this.v = shareParamsConfig.getLinkUrl();
            this.y = shareParamsConfig.getTitle();
            this.z = shareParamsConfig.getShareText();
            this.Y = shareParamsConfig.isShareApk();
            return true;
        }
        return true;
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public void G(String str) {
        String str2;
        if (!TextUtils.equals(str, "system share") && !TextUtils.equals(str, "system share apk")) {
            str2 = "share_succeed";
        } else {
            str2 = "click_system_share";
        }
        com.snaptube.premium.share.c.b(str2, this.l).u("snaptube_app").p("<url>").q(str).l(this.v).o(this.e).c(this.V).w();
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public void J(SharelinkResponse sharelinkResponse) {
        if (!TextUtils.isEmpty(sharelinkResponse.content)) {
            this.y = sharelinkResponse.content;
        } else if (!TextUtils.isEmpty(sharelinkResponse.message) && TextUtils.isEmpty(this.y)) {
            this.y = sharelinkResponse.message;
        }
        if (!TextUtils.isEmpty(sharelinkResponse.img)) {
            this.Z.g(sharelinkResponse.img, new b());
        }
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean P(String str, String str2, Intent intent) {
        String str3;
        this.X = null;
        if (TextUtils.isEmpty(this.v)) {
            str3 = GlobalConfig.getSnaptubeHomePageUrl();
        } else {
            str3 = this.v;
        }
        int i = this.a0;
        if (i == -1) {
            this.b = false;
            return false;
        } else if (i == 0) {
            this.b = false;
            o77 o77Var = this.W;
            if (o77Var != null && !TextUtils.isEmpty(o77Var.a)) {
                if (TextUtils.equals("com.whatsapp", str)) {
                    com.snaptube.premium.share.f.c(this.h, intent, this.W, AbsShareDialogLayoutImpl.r(v(), x(), str3), this.Y);
                    return true;
                }
                com.snaptube.premium.share.f.f(this.h, intent, this.W.a, di2.a);
                return true;
            }
            this.X = intent;
            bv8.h(R.string.share_toast_processing, 0);
            return false;
        } else if (TextUtils.isEmpty(str3)) {
            this.b = true;
            bv8.h(R.string.share_toast_processing, 0);
            return false;
        } else {
            this.b = false;
            if (TextUtils.equals("com.whatsapp", str)) {
                com.snaptube.premium.share.f.c(this.h, intent, this.W, AbsShareDialogLayoutImpl.r(v(), x(), str3), false);
                return true;
            }
            this.Z.j(str, str2, intent, str3);
            return true;
        }
    }

    @Override // o.d77
    public void W(View view) {
        super.W(view);
        this.c0 = (TextView) view.findViewById(R.id.tv_about_home_page_url);
        this.d0 = (Group) view.findViewById(R.id.group_logo);
    }

    @Override // o.d77
    public List X() {
        this.b0 = com.snaptube.premium.share.f.k(this.h);
        List n = com.snaptube.premium.share.f.n(this.h, "text/plain", com.snaptube.premium.share.f.d);
        n.add(new y77.a().k("system share apk").h(com.snaptube.premium.share.f.u("system share apk")).f(com.snaptube.premium.share.f.y("system share apk")).g(com.snaptube.premium.share.f.z(null, "system share apk")).j(new y67("system share apk", "system share apk")).i());
        n.add(new y77.a().k("system share").h(com.snaptube.premium.share.f.u("system share")).f(com.snaptube.premium.share.f.y("system share")).g(com.snaptube.premium.share.f.z(null, "system share")).j(new y67("system share", "system share")).i());
        n.addAll(0, this.b0);
        v0(n);
        return n;
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public void b() {
        this.Z.i();
        w0("share_popup_close");
    }

    @Override // o.d77, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public View c(Context context, SnaptubeDialog snaptubeDialog) {
        View c = super.c(context, snaptubeDialog);
        com.snaptube.premium.share.e h = new e.c().i(context).n(this).j(this.l).o(this.j).k(null).m(true).l(true).h();
        this.Z = h;
        h.h(this.W, new a(context));
        final String snaptubeHomePageUrl = GlobalConfig.getSnaptubeHomePageUrl();
        try {
            this.c0.setText(aj8.a(snaptubeHomePageUrl));
        } catch (URISyntaxException unused) {
            this.c0.setText(snaptubeHomePageUrl);
        }
        TextView textView = this.c0;
        textView.setPaintFlags(textView.getPaintFlags() | 8);
        this.c0.setOnClickListener(new View.OnClickListener() { // from class: o.w77
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x77.this.t0(snaptubeHomePageUrl, view);
            }
        });
        this.M.setText(context.getResources().getString(R.string.drawer_title_share));
        this.P.setVisibility(8);
        this.N.setVisibility(8);
        this.Q.setVisibility(8);
        this.d0.setVisibility(0);
        return c;
    }

    @Override // o.d77
    public String c0(String str) {
        return "snaptube_apk";
    }

    @Override // o.d77, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public void e() {
        super.e();
        this.Z.i();
    }

    @Override // o.aa3
    public void f() {
        u("apk", "https://dl-master.snaptube.app/installer/snaptube/latest/Click_me_to_install_SnapTube_tube_sns_share.apk", this.l, "snaptube_app");
        w0("share_popup_open");
    }

    @Override // o.d77
    public void j0(y77 y77Var) {
        if (this.b0.contains(y77Var)) {
            if (TextUtils.isEmpty(this.v)) {
                F();
            }
            u0(0, y77Var);
            return;
        }
        u0(1, y77Var);
    }

    @Override // o.d77
    public void k0(y77 y77Var) {
        u0(1, y77Var);
    }

    public void s0(String str) {
        this.l = str;
        this.k = "https://dl-master.snaptube.app/installer/snaptube/latest/Click_me_to_install_SnapTube_tube_sns_share.apk";
        this.j = SharePopupFragment.ShareType.TYPE_SNAPTUBE;
    }

    public final /* synthetic */ void t0(String str, View view) {
        y57.a.q("new_setting");
        NavigationManager.V(this.h, str);
    }

    public void u0(int i, y77 y77Var) {
        this.a0 = i;
        this.X = null;
        if (y77Var != null) {
            B(this.h, y77Var.e);
        }
    }

    public final void v0(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(list.size());
        linkedHashSet.addAll(list);
        list.clear();
        list.addAll(linkedHashSet);
        linkedHashSet.clear();
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public String x() {
        if (!TextUtils.isEmpty(this.z)) {
            return this.z;
        }
        return this.h.getString(R.string.share_link_msg_text);
    }
}
