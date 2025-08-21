package o;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.share.e;
import com.snaptube.premium.share.model.ShareParamsConfig;
import com.snaptube.premium.share.request.SharelinkResponse;
import com.snaptube.premium.views.CommonPopupView;
/* loaded from: classes4.dex */
public class nu7 extends mu7 {
    public int J = -1;
    public com.snaptube.premium.share.e K;

    public static SnaptubeDialog Z(Context context, String str, boolean z, CommonPopupView.f fVar) {
        nu7 nu7Var = new nu7();
        nu7Var.a0(str, fVar);
        SnaptubeDialog n = new SnaptubeDialog.c(context).w(R.style.Theme_NoTitleTransparentDialog).o(true).p(true).s(80).q(new cc0()).r(nu7Var).t(z).v("Sys Snanptube Dialog").n();
        n.show();
        return n;
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean F() {
        ShareParamsConfig shareParamsConfig = com.snaptube.premium.share.f.g;
        if (shareParamsConfig != null) {
            this.v = shareParamsConfig.getLinkUrl();
            this.y = shareParamsConfig.getTitle();
            this.z = shareParamsConfig.getShareText();
            return true;
        }
        return true;
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public void G(String str) {
        com.snaptube.premium.share.c.b("share_succeed", this.l).u("snaptube_app").p("<url>").l(this.v).q(com.snaptube.premium.share.c.a(str)).o(com.snaptube.premium.share.c.a(this.e)).w();
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public void J(SharelinkResponse sharelinkResponse) {
        if (!TextUtils.isEmpty(sharelinkResponse.content)) {
            this.y = sharelinkResponse.content;
        } else if (!TextUtils.isEmpty(sharelinkResponse.message) && TextUtils.isEmpty(this.y)) {
            this.y = sharelinkResponse.message;
        }
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean P(String str, String str2, Intent intent) {
        if (this.J == -1) {
            this.b = false;
            return false;
        } else if (TextUtils.isEmpty(this.v)) {
            this.b = true;
            bv8.h(R.string.share_toast_processing, 0);
            return false;
        } else {
            this.b = false;
            this.K.j(str, str2, intent, this.v);
            return true;
        }
    }

    @Override // o.mu7
    public void Y(y67 y67Var) {
        this.J = 1;
        if (y67Var != null) {
            B(this.h, y67Var);
        }
    }

    public void a0(String str, CommonPopupView.f fVar) {
        this.l = str;
        this.k = "https://dl-master.snaptube.app/installer/snaptube/latest/Click_me_to_install_SnapTube_tube_sns_share.apk";
        this.j = SharePopupFragment.ShareType.TYPE_SNAPTUBE;
        this.i = fVar;
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public void b() {
        this.K.i();
    }

    @Override // o.mu7, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public View c(Context context, SnaptubeDialog snaptubeDialog) {
        View c = super.c(context, snaptubeDialog);
        com.snaptube.premium.share.e h = new e.c().i(context).n(this).j(this.l).o(this.j).k(null).m(true).l(true).h();
        this.K = h;
        h.h(null, null);
        return c;
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public void e() {
        super.e();
        this.K.i();
    }

    @Override // o.aa3
    public void f() {
        u("apk", "https://dl-master.snaptube.app/installer/snaptube/latest/Click_me_to_install_SnapTube_tube_sns_share.apk", this.l, "snaptube_app");
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public String x() {
        if (!TextUtils.isEmpty(this.z)) {
            return this.z;
        }
        return this.h.getString(R.string.share_link_msg_text);
    }
}
