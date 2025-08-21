package o;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.share.ShareDetailInfo;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.views.CommonPopupView;
/* loaded from: classes4.dex */
public class hu7 extends mu7 {
    public String J;
    public String K;
    public String L;
    public String M;
    public boolean N = false;

    public static SnaptubeDialog Z(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, CommonPopupView.f fVar) {
        hu7 hu7Var = new hu7();
        hu7Var.b0(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, fVar);
        return a0(context, hu7Var, z);
    }

    public static SnaptubeDialog a0(Context context, hu7 hu7Var, boolean z) {
        SnaptubeDialog n = new SnaptubeDialog.c(context).w(R.style.Theme_NoTitleTransparentDialog).o(true).p(true).s(80).q(new cc0()).r(hu7Var).t(z).v("Sys Network Media Dialog").n();
        n.show();
        return n;
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public void G(String str) {
        String str2;
        ShareDetailInfo shareDetailInfo = this.A;
        String str3 = null;
        if (shareDetailInfo == null) {
            str2 = null;
        } else {
            str2 = shareDetailInfo.a;
        }
        if (shareDetailInfo != null) {
            str3 = shareDetailInfo.i;
        }
        com.snaptube.premium.share.c.b("share_succeed", this.l).e(og8.g(this.k)).f(this.k).t(this.m).l(this.v).p("<url>").o(com.snaptube.premium.share.c.a(this.e)).q(com.snaptube.premium.share.c.a(str)).d(str2).b(str3).w();
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean P(String str, String str2, Intent intent) {
        return R(intent);
    }

    @Override // o.mu7
    public void Y(y67 y67Var) {
        if (y67Var != null) {
            B(this.h, y67Var);
        }
    }

    public void b0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, CommonPopupView.f fVar) {
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        this.N = false;
        this.l = str;
        this.j = SharePopupFragment.ShareType.TYPE_URL;
        this.k = str3;
        this.m = str4;
        this.q = str5;
        this.r = (int) e08.z(str6);
        this.s = str6;
        this.J = str2;
        this.K = str7;
        this.L = str8;
        this.M = str9;
        this.f468o = str11;
        this.p = str10;
        this.x = str12;
        this.i = fVar;
    }

    @Override // o.aa3
    public void f() {
        String str = this.J;
        String str2 = this.k;
        String str3 = this.m;
        int i = this.r;
        String str4 = this.l;
        s(str, str2, str3, i, str4, this.K, this.L, this.M, this.x, com.snaptube.premium.share.c.c(str4, str2));
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public String x() {
        return Config.Q1(this.h.getString(R.string.share_link_msg_text));
    }
}
