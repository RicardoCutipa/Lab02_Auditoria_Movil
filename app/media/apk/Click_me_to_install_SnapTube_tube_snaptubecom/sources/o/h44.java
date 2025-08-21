package o;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.premium.base.ui.R$drawable;
import com.wandoujia.base.R$string;
import java.util.List;
/* loaded from: classes3.dex */
public final class h44 extends zx4 {
    public Fragment B;
    public String C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h44(Fragment fragment, String str, yc3 yc3Var, zf3 zf3Var, wc3 wc3Var, int i, int i2) {
        super(fragment, str, yc3Var, zf3Var, wc3Var, i, i2);
        cr3.f(fragment, "fragment");
        this.B = fragment;
    }

    @Override // o.zx4
    public void D() {
        jw5.a(this.C);
        FragmentActivity activity = this.B.getActivity();
        if (activity != null) {
            Z(activity);
        }
        a0(this.w);
        j();
    }

    @Override // o.zx4
    public void Q(String str) {
        this.C = str;
    }

    public final void Z(Activity activity) {
        this.j.F0(activity);
    }

    public final void a0(String str) {
        List u = u();
        cr3.e(u, "selectedItems");
        this.j.B(u, true, str);
    }

    @Override // o.zx4
    public void j() {
        super.j();
        FragmentActivity activity = this.B.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // o.zx4
    public int k() {
        return R$drawable.ic_play_audio_listen_selector;
    }

    @Override // o.zx4
    public String l() {
        String string = this.B.getResources().getString(R$string.listen);
        cr3.e(string, "fragment.resources.getSt…jia.base.R.string.listen)");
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
            str = context.getString(R$string.playlist_detail);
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
        return R$string.batch_listen_count;
    }

    @Override // o.zx4
    public String v() {
        return "background_play";
    }

    @Override // o.zx4
    public void W() {
    }
}
