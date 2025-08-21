package o;

import android.content.Context;
import android.view.View;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.share.view.ShareNetworkMediaDialogLayoutImpl;
import com.snaptube.premium.views.CommonPopupView;
import java.util.List;
/* loaded from: classes4.dex */
public class l77 extends ShareNetworkMediaDialogLayoutImpl {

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

    public static SnaptubeDialog I0(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, CommonPopupView.f fVar, boolean z, boolean z2) {
        l77 l77Var = new l77();
        l77Var.V = str13;
        l77Var.x0(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, fVar);
        l77Var.T = z;
        l77Var.U = z2;
        return o0(context, l77Var, false);
    }

    public static SnaptubeDialog o0(Context context, ShareNetworkMediaDialogLayoutImpl shareNetworkMediaDialogLayoutImpl, boolean z) {
        SnaptubeDialog n = new SnaptubeDialog.c(context).w(R.style.Theme_NoTitleTransparentDialog).o(true).p(true).s(80).q(new cc0()).r(shareNetworkMediaDialogLayoutImpl).t(z).v("Share Network Dialog").n();
        n.show();
        return n;
    }

    @Override // o.d77, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean A() {
        return false;
    }

    @Override // com.snaptube.premium.share.view.ShareNetworkMediaDialogLayoutImpl, o.d77
    public List X() {
        int i = a.a[this.j.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return com.snaptube.premium.share.f.i(this.h);
            }
            return com.snaptube.premium.share.f.s(this.h);
        }
        return com.snaptube.premium.share.f.l(this.h);
    }

    @Override // com.snaptube.premium.share.view.ShareNetworkMediaDialogLayoutImpl, o.d77, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public View c(Context context, SnaptubeDialog snaptubeDialog) {
        View c = super.c(context, snaptubeDialog);
        this.P.setVisibility(8);
        this.N.setText(R.string.share_video_via);
        this.Q.setVisibility(8);
        return c;
    }

    @Override // com.snaptube.premium.share.view.ShareNetworkMediaDialogLayoutImpl, o.d77
    public void j0(y77 y77Var) {
        if (y77Var == null) {
            return;
        }
        k();
        E0(y77Var);
    }
}
