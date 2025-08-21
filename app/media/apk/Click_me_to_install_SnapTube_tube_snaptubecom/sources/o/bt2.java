package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.snaptube.mixed_list.view.FABBatchDownload;
import com.snaptube.mixed_list.widget.FixedAspectRatioFrameLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.views.playback.NestRecyclerViewFrameLayout;
/* loaded from: classes4.dex */
public final class bt2 implements es8 {
    public final LinearLayout a;
    public final NestRecyclerViewFrameLayout b;
    public final FABBatchDownload c;
    public final FixedAspectRatioFrameLayout d;
    public final CoordinatorLayout e;
    public final FrameLayout f;
    public final LinearLayout g;
    public final tb9 h;
    public final FrameLayout i;
    public final AppBarLayout j;
    public final View k;

    public bt2(LinearLayout linearLayout, NestRecyclerViewFrameLayout nestRecyclerViewFrameLayout, FABBatchDownload fABBatchDownload, FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, LinearLayout linearLayout2, tb9 tb9Var, FrameLayout frameLayout2, AppBarLayout appBarLayout, View view) {
        this.a = linearLayout;
        this.b = nestRecyclerViewFrameLayout;
        this.c = fABBatchDownload;
        this.d = fixedAspectRatioFrameLayout;
        this.e = coordinatorLayout;
        this.f = frameLayout;
        this.g = linearLayout2;
        this.h = tb9Var;
        this.i = frameLayout2;
        this.j = appBarLayout;
        this.k = view;
    }

    public static bt2 a(View view) {
        int i = R.id.animate_wrapper;
        NestRecyclerViewFrameLayout nestRecyclerViewFrameLayout = (NestRecyclerViewFrameLayout) fs8.a(view, R.id.animate_wrapper);
        if (nestRecyclerViewFrameLayout != null) {
            i = R.id.fab_batch_download;
            FABBatchDownload fABBatchDownload = (FABBatchDownload) fs8.a(view, R.id.fab_batch_download);
            if (fABBatchDownload != null) {
                i = R.id.fakeContainer;
                FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout = (FixedAspectRatioFrameLayout) fs8.a(view, R.id.fakeContainer);
                if (fixedAspectRatioFrameLayout != null) {
                    i = R.id.layout;
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) fs8.a(view, R.id.layout);
                    if (coordinatorLayout != null) {
                        i = R.id.listView;
                        FrameLayout frameLayout = (FrameLayout) fs8.a(view, R.id.listView);
                        if (frameLayout != null) {
                            LinearLayout linearLayout = (LinearLayout) view;
                            i = R.id.playerContainer;
                            View a = fs8.a(view, R.id.playerContainer);
                            if (a != null) {
                                tb9 a2 = tb9.a(a);
                                i = R.id.playlist;
                                FrameLayout frameLayout2 = (FrameLayout) fs8.a(view, R.id.playlist);
                                if (frameLayout2 != null) {
                                    i = R.id.top_container;
                                    AppBarLayout appBarLayout = (AppBarLayout) fs8.a(view, R.id.top_container);
                                    if (appBarLayout != null) {
                                        i = R.id.view_fake_status_bar;
                                        View a3 = fs8.a(view, R.id.view_fake_status_bar);
                                        if (a3 != null) {
                                            return new bt2(linearLayout, nestRecyclerViewFrameLayout, fABBatchDownload, fixedAspectRatioFrameLayout, coordinatorLayout, frameLayout, linearLayout, a2, frameLayout2, appBarLayout, a3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static bt2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_video_playback, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public LinearLayout b() {
        return this.a;
    }
}
