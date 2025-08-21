package o;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dayuwuxian.safebox.R$id;
import com.google.android.material.tabs.TabLayout;
import com.phoenix.view.CommonViewPager;
/* loaded from: classes2.dex */
public final class as2 implements es8 {
    public final ConstraintLayout a;
    public final il3 b;
    public final FrameLayout c;
    public final Toolbar d;
    public final TabLayout e;
    public final c14 f;
    public final View g;
    public final CommonViewPager h;

    public as2(ConstraintLayout constraintLayout, il3 il3Var, FrameLayout frameLayout, Toolbar toolbar, TabLayout tabLayout, c14 c14Var, View view, CommonViewPager commonViewPager) {
        this.a = constraintLayout;
        this.b = il3Var;
        this.c = frameLayout;
        this.d = toolbar;
        this.e = tabLayout;
        this.f = c14Var;
        this.g = view;
        this.h = commonViewPager;
    }

    public static as2 a(View view) {
        View a;
        int i = R$id.include_float;
        View a2 = fs8.a(view, i);
        if (a2 != null) {
            il3 a3 = il3.a(a2);
            i = R$id.music_control_bar_container;
            FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
            if (frameLayout != null) {
                i = R$id.safe_box_tool_bar;
                Toolbar toolbar = (Toolbar) fs8.a(view, i);
                if (toolbar != null) {
                    i = R$id.tab_media;
                    TabLayout tabLayout = (TabLayout) fs8.a(view, i);
                    if (tabLayout != null && (a = fs8.a(view, (i = R$id.view_lock_tip_container))) != null) {
                        c14 a4 = c14.a(a);
                        i = R$id.view_more_anchor;
                        View a5 = fs8.a(view, i);
                        if (a5 != null) {
                            i = R$id.vp_medias;
                            CommonViewPager commonViewPager = (CommonViewPager) fs8.a(view, i);
                            if (commonViewPager != null) {
                                return new as2((ConstraintLayout) view, a3, frameLayout, toolbar, tabLayout, a4, a5, commonViewPager);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
