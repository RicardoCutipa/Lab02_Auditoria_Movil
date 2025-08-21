package o;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.share.SharePopupFragment;
import java.util.List;
/* loaded from: classes4.dex */
public class e77 extends j77 {

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SharePopupFragment.ShareType.values().length];
            a = iArr;
            try {
                iArr[SharePopupFragment.ShareType.TYPE_AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static SnaptubeDialog B0(Context context, SharePopupFragment.ShareType shareType, LocalVideoAlbumInfo localVideoAlbumInfo, boolean z, boolean z2, boolean z3) {
        e77 e77Var = new e77();
        e77Var.T = z2;
        e77Var.U = z3;
        e77Var.w0(shareType, localVideoAlbumInfo);
        return o0(context, e77Var, z);
    }

    public static SnaptubeDialog o0(Context context, j77 j77Var, boolean z) {
        SnaptubeDialog n = new SnaptubeDialog.c(context).w(R.style.Theme_NoTitleTransparentDialog).o(true).p(true).s(80).q(new cc0()).r(j77Var).t(z).v("Share Local Media Dialog").n();
        n.show();
        return n;
    }

    public final boolean C0() {
        if (this.j == SharePopupFragment.ShareType.TYPE_AUDIO) {
            return true;
        }
        return false;
    }

    public final void D0() {
        k();
        m77.I0(vv7.i(this.h), this.l, "watch_video", this.k, this.m, this.q, String.valueOf(this.r), null, null, null, this.p, this.f468o, this.x, this.V, this.i, this.T, this.U, C0());
    }

    @Override // o.j77, o.d77
    public List X() {
        int i = a.a[this.j.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return com.snaptube.premium.share.f.j(this.h, "*/*", com.snaptube.premium.share.f.f);
            }
            return com.snaptube.premium.share.f.j(this.h, "video/*", com.snaptube.premium.share.f.e);
        }
        return com.snaptube.premium.share.f.j(this.h, "audio/*", com.snaptube.premium.share.f.e);
    }

    @Override // o.j77, o.d77
    public int Y() {
        return R.layout.dialog_share_snaptube_apk_link_view;
    }

    @Override // o.d77
    public List a0() {
        return com.snaptube.premium.share.f.w();
    }

    @Override // o.j77, o.d77, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public View c(Context context, SnaptubeDialog snaptubeDialog) {
        View c = super.c(context, snaptubeDialog);
        this.N.setVisibility(8);
        return c;
    }

    @Override // o.j77, o.d77
    public void k0(y77 y77Var) {
        if (y77Var == null) {
            return;
        }
        if (TextUtils.equals("copy link", y77Var.a)) {
            this.e = "copy link";
            C();
        } else if (TextUtils.equals("share link", y77Var.a)) {
            D0();
        }
    }
}
