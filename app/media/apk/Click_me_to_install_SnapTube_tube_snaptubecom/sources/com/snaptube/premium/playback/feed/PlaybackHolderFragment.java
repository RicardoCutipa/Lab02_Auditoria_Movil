package com.snaptube.premium.playback.feed;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.base.BaseFragment;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.playback.window.WindowPlayerHelper;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.ae3;
import o.ce3;
import o.cr3;
import o.eb3;
import o.ef5;
import o.ic3;
import o.ie3;
import o.nt7;
import o.ra3;
import o.sa3;
import o.td3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0004¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010'J\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020.H\u0004¢\u0006\u0004\b0\u00101J\u0011\u00102\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b2\u0010%J\u000f\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\u0007J\u000f\u00104\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u0010\u0007J\u001f\u00107\u001a\u00020\b2\u0006\u00105\u001a\u00020.2\u0006\u00106\u001a\u00020.H\u0016¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020.H\u0016¢\u0006\u0004\b=\u00101J\u000f\u0010>\u001a\u000209H\u0016¢\u0006\u0004\b>\u0010;J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010\u0007J\u000f\u0010@\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010\u0007J\u000f\u0010A\u001a\u000209H\u0016¢\u0006\u0004\bA\u0010;R(\u0010F\u001a\u0004\u0018\u00010!2\b\u0010B\u001a\u0004\u0018\u00010!8D@BX\u0084\u000e¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010%R\"\u0010L\u001a\u0002098\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010;\"\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lcom/snaptube/premium/playback/feed/PlaybackHolderFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/ae3;", "Lo/eb3;", "Lo/ef5;", "Lo/ce3;", "<init>", "()V", "Lo/dd8;", "S2", "O2", "Landroidx/fragment/app/FragmentActivity;", "activity", "R2", "(Landroidx/fragment/app/FragmentActivity;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "N2", "()Landroidx/fragment/app/FragmentActivity;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lo/sa3;", "P2", "(Landroidx/fragment/app/FragmentActivity;)Lo/sa3;", "y0", "()Lo/sa3;", "S0", "()Landroid/view/ViewGroup;", "Lo/ic3;", "i2", "()Lo/ic3;", "playbackController", "k1", "(Lo/ic3;Lo/sa3;)V", "", "orientation", "Q2", "(I)V", "L0", "e0", "j1", "width", "height", "a", "(II)V", "", "onBackPressed", "()Z", "playMode", "Y1", "V0", "w0", "T", "v1", "<set-?>", f.c, "Lo/sa3;", "M2", "mPlaybackController", "g", "Z", "L2", "setActivityStatusBarVisibility", "(Z)V", "activityStatusBarVisibility", h.a, "Lo/ic3;", "mPortraitMediaContainer", "i", "Landroidx/fragment/app/FragmentActivity;", "mPendingActivity", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public class PlaybackHolderFragment extends BaseFragment implements ae3, eb3, ef5, ce3 {
    public sa3 f;
    public boolean g = true;
    public ic3 h;
    public FragmentActivity i;

    @Override // o.ae3
    public sa3 L0() {
        return M2();
    }

    public boolean L2() {
        return this.g;
    }

    public final sa3 M2() {
        sa3 sa3Var = this.f;
        if (sa3Var != null) {
            return sa3Var;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            activity = this.i;
        }
        if (activity == null) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("Get activity but found null"));
            return null;
        }
        sa3 P2 = P2(activity);
        getLifecycle().a(P2);
        getLifecycle().a(new WindowPlayerHelper.PlaybackLifecycleObserver(activity, P2));
        this.f = P2;
        return P2;
    }

    @Override // o.ce3
    public void N0() {
        ce3.a.h(this);
    }

    public final FragmentActivity N2() {
        if (getActivity() != null) {
            return getActivity();
        }
        return this.i;
    }

    public final void O2() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setFlags(1024, 1024);
        }
    }

    @Override // o.ce3
    public void P0() {
        ce3.a.a(this);
    }

    public sa3 P2(FragmentActivity fragmentActivity) {
        cr3.f(fragmentActivity, "activity");
        return new FeedPlaybackControllerImpl(fragmentActivity, false, 2, null);
    }

    public final void Q2(int i) {
        FragmentActivity activity = getActivity();
        if (activity != null && activity.getRequestedOrientation() == i) {
            return;
        }
        ProductionEnv.debugLog("orientation", "onOrientationChanged request: " + i);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.setRequestedOrientation(i);
        }
    }

    public final void R2(FragmentActivity fragmentActivity) {
        cr3.f(fragmentActivity, "activity");
        this.i = fragmentActivity;
    }

    @Override // o.ic3
    public ViewGroup S0() {
        View view = getView();
        cr3.d(view, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) view;
    }

    public final void S2() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.clearFlags(1024);
        }
    }

    @Override // o.ic3
    public void T() {
        nt7 nt7Var;
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof nt7) {
            nt7Var = (nt7) activity;
        } else {
            nt7Var = null;
        }
        if (nt7Var != null) {
            nt7Var.e(true);
        }
        sa3 M2 = M2();
        if (M2 != null) {
            M2.L(this);
        }
        if (L2()) {
            S2();
        }
    }

    @Override // o.ic3
    public boolean V0() {
        ic3 ic3Var;
        sa3 M2 = M2();
        if (M2 != null) {
            ic3Var = M2.D();
        } else {
            ic3Var = null;
        }
        return cr3.a(ic3Var, this);
    }

    @Override // o.wd3
    public void Y1(int i) {
    }

    public void a(int i, int i2) {
    }

    @Override // o.ce3
    public void b() {
        ce3.a.i(this);
    }

    @Override // o.ce3
    public void c(Exception exc) {
        ce3.a.c(this, exc);
    }

    @Override // o.ce3
    public void c1() {
        ce3.a.d(this);
    }

    @Override // o.ce3
    public void d(VideoInfo videoInfo) {
        ce3.a.j(this, videoInfo);
    }

    @Override // o.wd3
    public void e0() {
        sa3 M2 = M2();
        if (M2 != null) {
            M2.B(this);
        }
    }

    @Override // o.ce3
    public void f(ie3 ie3Var, ie3 ie3Var2) {
        ce3.a.f(this, ie3Var, ie3Var2);
    }

    @Override // o.ce3
    public void h(long j, long j2) {
        ce3.a.e(this, j, j2);
    }

    @Override // o.eb3
    public ic3 i2() {
        return this.h;
    }

    @Override // o.ce3
    public void j1() {
        ra3 ra3Var;
        sa3 M2 = M2();
        if (M2 != null && M2.k()) {
            return;
        }
        ic3 ic3Var = this.h;
        td3 td3Var = null;
        if (ic3Var instanceof ra3) {
            ra3Var = (ra3) ic3Var;
        } else {
            ra3Var = null;
        }
        if (ra3Var == null) {
            return;
        }
        Fragment U0 = ra3Var.U0();
        if (U0 instanceof td3) {
            td3Var = (td3) U0;
        }
        if (td3Var != null && !td3Var.M1(ra3Var.K1(), false)) {
            e0();
            Q2(1);
        }
    }

    @Override // o.eb3
    public void k1(ic3 ic3Var, sa3 sa3Var) {
        cr3.f(ic3Var, "container");
        this.h = ic3Var;
        this.f = sa3Var;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        cr3.f(context, "context");
        super.onAttach(context);
        FragmentActivity fragmentActivity = this.i;
        if (fragmentActivity != null && !cr3.a(context, fragmentActivity)) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException("Bind difference host"));
        }
        this.i = null;
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        if (V0()) {
            ic3 ic3Var = this.h;
            if (ic3Var == null) {
                e0();
                Q2(1);
                return true;
            }
            sa3 M2 = M2();
            if (M2 != null) {
                M2.w(ic3Var);
            }
            return true;
        }
        return false;
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_feed_playback_holder, viewGroup, false);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        view.setVisibility(8);
    }

    @Override // o.ic3
    public boolean v1() {
        return true;
    }

    @Override // o.ic3
    public void w0() {
        nt7 nt7Var;
        View view = getView();
        if (view != null) {
            view.setVisibility(0);
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof nt7) {
            nt7Var = (nt7) activity;
        } else {
            nt7Var = null;
        }
        if (nt7Var != null) {
            nt7Var.e(false);
        }
        sa3 M2 = M2();
        if (M2 != null) {
            M2.G(this);
        }
        O2();
    }

    @Override // o.ce3
    public void w1() {
        ce3.a.g(this);
    }

    @Override // o.ae3
    public sa3 y0() {
        FragmentActivity N2 = N2();
        if (N2 == null) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("newPlaybackController Get activity but found null"));
            return null;
        }
        return new FeedPlaybackControllerImpl(N2, true);
    }
}
