package o;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.share.SharePopupFragment;
import java.util.List;
/* loaded from: classes4.dex */
public class gu7 extends mu7 {
    public static SnaptubeDialog Z(Context context, SharePopupFragment.ShareType shareType, String str, String str2, String str3, int i, String str4, String str5) {
        gu7 gu7Var = new gu7();
        gu7Var.b0(shareType, str, str2, str3, i, str4, str5);
        return a0(context, gu7Var, false);
    }

    public static SnaptubeDialog a0(Context context, gu7 gu7Var, boolean z) {
        SnaptubeDialog n = new SnaptubeDialog.c(context).w(R.style.Theme_NoTitleTransparentDialog).o(true).p(true).s(80).q(new cc0()).r(gu7Var).t(z).v("Sys Local Media Dialog").n();
        n.show();
        return n;
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public void G(String str) {
        com.snaptube.premium.share.c.h(this.t, "share_succeed", com.snaptube.premium.share.c.d(this.j), "myfiles_download", com.snaptube.premium.share.c.a(str), com.snaptube.premium.share.c.a(this.e));
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean P(String str, String str2, Intent intent) {
        return R(intent);
    }

    @Override // o.mu7
    public List V() {
        return com.snaptube.premium.share.f.r(this.h);
    }

    @Override // o.mu7
    public void Y(y67 y67Var) {
        if (y67Var != null) {
            B(this.h, y67Var);
        }
    }

    public void b0(SharePopupFragment.ShareType shareType, String str, String str2, String str3, int i, String str4, String str5) {
        this.j = shareType;
        this.l = str;
        this.k = str2;
        this.m = str3;
        this.r = i;
        this.q = str4;
        this.t = str5;
    }

    @Override // o.mu7, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public View c(Context context, SnaptubeDialog snaptubeDialog) {
        this.y = this.m;
        return super.c(context, snaptubeDialog);
    }

    @Override // o.aa3
    public void f() {
        String str;
        if (TextUtils.isEmpty(this.k)) {
            str = "apk";
        } else {
            str = "watch_video";
        }
        s(str, this.k, this.m, this.r, this.l, null, null, null, null, com.snaptube.premium.share.c.d(this.j));
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public String x() {
        if (this.j == SharePopupFragment.ShareType.TYPE_AUDIO) {
            return Config.P1(this.h.getString(R.string.share_link_msg_text));
        }
        return Config.Q1(this.h.getString(R.string.share_link_msg_text));
    }
}
