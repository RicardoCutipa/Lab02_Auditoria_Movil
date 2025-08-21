package o;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.google.android.material.imageview.ShapeableImageView;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.mixed_list.view.FABBatchDownload;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.wandoujia.base.config.GlobalConfig;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import o.pn0;
/* loaded from: classes4.dex */
public final class qt4 {
    public static final qt4 a = new qt4();
    public static Runnable b;
    public static final xi6 c;

    /* loaded from: classes4.dex */
    public static final class a implements si6 {
        public final /* synthetic */ WeakReference a;

        public a(WeakReference weakReference) {
            this.a = weakReference;
        }

        @Override // o.si6
        /* renamed from: a */
        public boolean d(Drawable drawable, Object obj, ax7 ax7Var, DataSource dataSource, boolean z) {
            View view = (View) this.a.get();
            if (view != null) {
                view.removeCallbacks(qt4.a.f());
            }
            if (drawable == null) {
                View view2 = (View) this.a.get();
                if (view2 != null) {
                    view2.setBackgroundResource(R.drawable.ic_music_default);
                    return false;
                }
                return false;
            }
            View view3 = (View) this.a.get();
            if (view3 != null) {
                view3.setBackground(drawable);
                return false;
            }
            return false;
        }

        @Override // o.si6
        public boolean c(GlideException glideException, Object obj, ax7 ax7Var, boolean z) {
            View view = (View) this.a.get();
            if (view != null) {
                view.removeCallbacks(qt4.a.f());
            }
            View view2 = (View) this.a.get();
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.ic_music_default);
                return false;
            }
            return false;
        }
    }

    static {
        q60 m = ((xi6) new xi6().o(R.drawable.ic_music_default)).m(R.drawable.ic_music_default);
        cr3.e(m, "RequestOptions()\n    .fa…rawable.ic_music_default)");
        c = (xi6) m;
    }

    public static final void b(String str, Context context, String str2, String str3) {
        FragmentActivity fragmentActivity;
        cr3.f(str, "url");
        cr3.f(str2, "triggerPos");
        cr3.f(str3, "positionSource");
        if (!z35.B(context)) {
            q48.l(context, R.string.no_network_tips2);
            return;
        }
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            Activity a2 = yv7.a(context);
            if (a2 instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) a2;
            } else {
                return;
            }
        }
        pn0.a c2 = new pn0.a().c(new pn0.c().s(str2).m(str3));
        List singletonList = Collections.singletonList(str);
        cr3.e(singletonList, "singletonList(url)");
        c2.f(singletonList, true, fragmentActivity);
    }

    public static final float d(Context context) {
        cr3.f(context, "context");
        return context.getResources().getDimension(R.dimen.navigation_bar_height);
    }

    public static final xi6 e() {
        return c;
    }

    public static final void h(ShapeableImageView shapeableImageView) {
        if (shapeableImageView != null) {
            shapeableImageView.removeCallbacks(b);
        }
    }

    public static final void i(Context context) {
        FABBatchDownload fABBatchDownload;
        int i;
        Activity a2 = yv7.a(context);
        if (a2 != null && (fABBatchDownload = (FABBatchDownload) a2.findViewById(R.id.fab_batch_download)) != null) {
            cr3.e(fABBatchDownload, "findViewById<FABBatchDow…(R.id.fab_batch_download)");
            if (fABBatchDownload.c()) {
                i = 0;
            } else {
                i = 8;
            }
            fABBatchDownload.setVisibility(i);
        }
    }

    public static final void j(Activity activity) {
        cr3.f(activity, "activity");
        if (!Config.T3()) {
            com.snaptube.premium.minibar.c.a.c(activity, d(activity));
        }
    }

    public static final void k(ShapeableImageView shapeableImageView, String str, boolean z) {
        cr3.f(shapeableImageView, "cover");
        if (z) {
            return;
        }
        if (!(shapeableImageView.getContext() instanceof Application) && !yv7.c(shapeableImageView.getContext())) {
            return;
        }
        shapeableImageView.removeCallbacks(b);
        final WeakReference weakReference = new WeakReference(shapeableImageView);
        Runnable runnable = new Runnable() { // from class: o.pt4
            @Override // java.lang.Runnable
            public final void run() {
                qt4.l(weakReference);
            }
        };
        b = runnable;
        shapeableImageView.postDelayed(runnable, 2500L);
        kj3.k(shapeableImageView, str, null, null, new a(weakReference));
    }

    public static final void l(WeakReference weakReference) {
        cr3.f(weakReference, "$weakReference");
        View view = (View) weakReference.get();
        if (view != null) {
            view.setBackgroundResource(R.drawable.ic_music_default);
        }
    }

    public final float c() {
        return GlobalConfig.getAppContext().getResources().getDimension(R.dimen.minibar_move_marin);
    }

    public final Runnable f() {
        return b;
    }

    public final void g(sh5 sh5Var) {
        cr3.f(sh5Var, "media");
        Activity d = g6.d();
        if (!yv7.c(d)) {
            return;
        }
        Intent t = NavigationManager.t(d, sh5Var.l(), "music_background_playlist");
        cr3.c(d);
        t.setClass(d, NavigationManager.C());
        t.putExtra(IntentUtil.COVER_URL, sh5Var.f());
        t.putExtra(IntentUtil.VIDEO_TITLE, sh5Var.n());
        t.putExtra("author", sh5Var.g());
        Bundle bundle = new Bundle();
        bundle.putParcelable("intent", t);
        STNavigator.a.a(d, "/search_video_play", bundle, LaunchFlag.SINGLE_TOP);
    }
}
