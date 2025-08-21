package o;

import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.ethanhua.skeleton.shimmerlayout.ShimmerLayout;
import com.snaptube.mixed_list.R$color;
import com.snaptube.ui.library.R$drawable;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes3.dex */
public abstract class yd7 {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final int a() {
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            if (v45.b(appContext)) {
                return R$color.skeleton_shimmer_anim_night;
            }
            return com.snaptube.ui.library.R$color.white_opacity20;
        }

        public final int b(String str) {
            cr3.f(str, "url");
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            boolean b = v45.b(appContext);
            if (hb9.B(str)) {
                if (b) {
                    return R$drawable.pic_cover_rectangular_youtube_dark;
                }
                return R$drawable.pic_cover_rectangular_youtube;
            } else if (dd2.i(str)) {
                if (b) {
                    return R$drawable.pic_cover_rectangular_facebook_dark;
                }
                return R$drawable.pic_cover_rectangular_facebook;
            } else if (wn3.f(str)) {
                if (b) {
                    return R$drawable.pic_cover_rectangular_instagram_dark;
                }
                return R$drawable.pic_cover_rectangular_instagram;
            } else if (x28.a(str)) {
                if (b) {
                    return R$drawable.pic_cover_rectangular_tiktok_dark;
                }
                return R$drawable.pic_cover_rectangular_tiktok;
            } else if (b) {
                return R$drawable.pic_cover_rectangular_link_dark;
            } else {
                return R$drawable.pic_cover_rectangular_link;
            }
        }

        public final void c(xd7 xd7Var) {
            if (xd7Var != null) {
                xd7Var.b();
            }
        }

        public final ju8 d(View view, int i) {
            if (view == null) {
                return null;
            }
            return wd7.a(view).j(i).i(2000).k(true).h(a()).g(30).l();
        }

        public final void e(ShimmerLayout shimmerLayout) {
            if (shimmerLayout == null) {
                return;
            }
            shimmerLayout.setShimmerAnimationDuration(2000);
            shimmerLayout.setShimmerAngle(30);
            shimmerLayout.setShimmerColor(ContextCompat.getColor(shimmerLayout.getContext(), yd7.a.a()));
            shimmerLayout.o();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void a(xd7 xd7Var) {
        a.c(xd7Var);
    }

    public static final ju8 b(View view, int i) {
        return a.d(view, i);
    }
}
