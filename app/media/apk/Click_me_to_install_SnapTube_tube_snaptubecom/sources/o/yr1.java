package o;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.mixed_list.R$drawable;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.R$string;
import java.util.List;
/* loaded from: classes3.dex */
public final class yr1 extends zx4 {
    public Fragment B;
    public String C;
    public String D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr1(Fragment fragment, String str, yc3 yc3Var, zf3 zf3Var, wc3 wc3Var, int i, int i2) {
        super(fragment, str, yc3Var, zf3Var, wc3Var, i, i2);
        cr3.f(fragment, "fragment");
        this.B = fragment;
        this.C = str;
    }

    @Override // o.zx4
    public void D() {
        Z();
    }

    @Override // o.zx4
    public void Q(String str) {
        this.D = str;
    }

    public final void Z() {
        List u = u();
        if (u.size() >= 0) {
            this.j.X(this.B, u, this.D, this.u, this.C, this.x, this.w);
        }
    }

    @Override // o.zx4
    public void j() {
        FragmentActivity activity = this.B.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // o.zx4
    public int k() {
        return R$drawable.download_icon_selector;
    }

    @Override // o.zx4
    public String l() {
        String string = this.e.getResources().getString(R$string.download);
        cr3.e(string, "actionButton.resources.g…a.base.R.string.download)");
        return string;
    }

    @Override // o.zx4
    public String m() {
        String str;
        Context context = this.B.getContext();
        if (context == null) {
            context = this.B.getActivity();
        }
        if (context != null) {
            str = context.getString(R$string.download_playlist_title);
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // o.zx4
    public int t() {
        return R$string.batch_download_count;
    }

    @Override // o.zx4
    public String v() {
        return NativeAdPresenter.DOWNLOAD;
    }

    @Override // o.zx4
    public void W() {
    }
}
