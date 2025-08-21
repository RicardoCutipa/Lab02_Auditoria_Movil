package o;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
import com.snaptube.premium.base.ui.StSwipeRefreshLayout;
/* loaded from: classes4.dex */
public final class ct2 implements es8 {
    public final FrameLayout a;
    public final CoordinatorLayout b;
    public final ViewStub c;
    public final im1 d;
    public final RecyclerView e;
    public final ViewStub f;
    public final ViewStub g;
    public final FrameLayout h;
    public final FrameLayout i;
    public final StSwipeRefreshLayout j;

    public ct2(FrameLayout frameLayout, CoordinatorLayout coordinatorLayout, ViewStub viewStub, im1 im1Var, RecyclerView recyclerView, ViewStub viewStub2, ViewStub viewStub3, FrameLayout frameLayout2, FrameLayout frameLayout3, StSwipeRefreshLayout stSwipeRefreshLayout) {
        this.a = frameLayout;
        this.b = coordinatorLayout;
        this.c = viewStub;
        this.d = im1Var;
        this.e = recyclerView;
        this.f = viewStub2;
        this.g = viewStub3;
        this.h = frameLayout2;
        this.i = frameLayout3;
        this.j = stSwipeRefreshLayout;
    }

    public static ct2 a(View view) {
        int i = R.id.content;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) fs8.a(view, R.id.content);
        if (coordinatorLayout != null) {
            i = R.id.extract_error_hint_sign_in;
            ViewStub viewStub = (ViewStub) fs8.a(view, R.id.extract_error_hint_sign_in);
            if (viewStub != null) {
                i = R.id.layout_bottom_input;
                View a = fs8.a(view, R.id.layout_bottom_input);
                if (a != null) {
                    im1 a2 = im1.a(a);
                    i = 16908298;
                    RecyclerView recyclerView = (RecyclerView) fs8.a(view, 16908298);
                    if (recyclerView != null) {
                        i = R.id.list_no_network_tips_view;
                        ViewStub viewStub2 = (ViewStub) fs8.a(view, R.id.list_no_network_tips_view);
                        if (viewStub2 != null) {
                            i = R.id.no_data_tips_view;
                            ViewStub viewStub3 = (ViewStub) fs8.a(view, R.id.no_data_tips_view);
                            if (viewStub3 != null) {
                                FrameLayout frameLayout = (FrameLayout) view;
                                i = R.id.skeleton_view_place_holder;
                                FrameLayout frameLayout2 = (FrameLayout) fs8.a(view, R.id.skeleton_view_place_holder);
                                if (frameLayout2 != null) {
                                    i = R.id.swipe_refresh_layout;
                                    StSwipeRefreshLayout stSwipeRefreshLayout = (StSwipeRefreshLayout) fs8.a(view, R.id.swipe_refresh_layout);
                                    if (stSwipeRefreshLayout != null) {
                                        return new ct2(frameLayout, coordinatorLayout, viewStub, a2, recyclerView, viewStub2, viewStub3, frameLayout, frameLayout2, stSwipeRefreshLayout);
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
}
