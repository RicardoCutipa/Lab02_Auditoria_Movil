package o;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.snaptube.plugin.extension.login.SiteLoginGuideView;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.text.StringsKt__StringsKt;
import o.nh7;
/* loaded from: classes3.dex */
public final class id7 {
    public static final id7 a = new id7();
    public static AnimatorSet b;

    public static final String c(String str) {
        if (dy4.h(str)) {
            return nh7.d.h.b();
        }
        if (dy4.c(str)) {
            return nh7.b.h.b();
        }
        if (dy4.e(str)) {
            return nh7.c.h.b();
        }
        return null;
    }

    public final void a() {
        AnimatorSet animatorSet = b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final nh7 b(String str) {
        if (dy4.h(str)) {
            return nh7.d.h;
        }
        if (dy4.c(str)) {
            return nh7.b.h;
        }
        if (dy4.e(str)) {
            return nh7.c.h;
        }
        return null;
    }

    public final void d(View view, SiteLoginGuideView siteLoginGuideView, wa7 wa7Var) {
        int d;
        int b2;
        int b3;
        Context context;
        cr3.f(wa7Var, "simpleAnimatorListener");
        Context appContext = GlobalConfig.getAppContext();
        if (view != null && (context = view.getContext()) != null) {
            d = wv6.d(context);
        } else {
            d = wv6.d(appContext);
        }
        if (view != null) {
            b2 = view.getMeasuredHeight();
        } else {
            b2 = jk1.b(appContext, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE);
        }
        int i = d - b2;
        if (siteLoginGuideView != null) {
            b3 = siteLoginGuideView.getMeasuredHeight();
        } else {
            b3 = jk1.b(appContext, 700);
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(siteLoginGuideView, "translationY", 0.0f, i - (d - b3));
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(siteLoginGuideView, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        b = animatorSet;
        animatorSet.setDuration(300L);
        AnimatorSet animatorSet2 = b;
        if (animatorSet2 != null) {
            animatorSet2.playTogether(ofFloat, ofFloat2);
        }
        AnimatorSet animatorSet3 = b;
        if (animatorSet3 != null) {
            animatorSet3.addListener(wa7Var);
        }
        AnimatorSet animatorSet4 = b;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }

    public final boolean e(String str) {
        nh7 b2 = b(str);
        if (b2 != null) {
            return b2.g();
        }
        return false;
    }

    public final boolean f(nh7 nh7Var, String str) {
        cr3.f(str, "url");
        if (cr3.a(nh7Var, nh7.b.h)) {
            return dy4.c(str);
        }
        if (cr3.a(nh7Var, nh7.d.h)) {
            if (!wq7.M(str, "https://www.tiktok.com/foryou", false, 2, null) && (!wq7.M(str, "https://www.tiktok.com/@", false, 2, null) || StringsKt__StringsKt.R(str, "video", false, 2, null))) {
                return false;
            }
            return true;
        } else if (!cr3.a(nh7Var, nh7.c.h)) {
            return false;
        } else {
            return wq7.M(str, "https://www.instagram.com", false, 2, null);
        }
    }
}
