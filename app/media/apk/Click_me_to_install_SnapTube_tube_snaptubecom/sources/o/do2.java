package o;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.campaign.floating.CampaignFloatingView;
import com.snaptube.premium.campaign.floating.ScreenShotFloatingView;
import com.snaptube.premium.campaign.floating.base.BaseFloatingView;
import com.snaptube.premium.campaign.floating.base.FloatingViewType;
/* loaded from: classes4.dex */
public class do2 {
    public static volatile do2 d;
    public BaseFloatingView a;
    public FrameLayout b;
    public go2 c;

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FloatingViewType.values().length];
            a = iArr;
            try {
                iArr[FloatingViewType.SHARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FloatingViewType.CAMPAIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static do2 j() {
        if (d == null) {
            synchronized (do2.class) {
                try {
                    if (d == null) {
                        d = new do2();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public do2 b(FloatingViewType floatingViewType) {
        h(PhoenixApplication.y(), floatingViewType);
        return this;
    }

    public final void c(BaseFloatingView baseFloatingView) {
        FrameLayout frameLayout = this.b;
        if (frameLayout != null && baseFloatingView != null) {
            frameLayout.addView(baseFloatingView);
            go2 go2Var = this.c;
            if (go2Var != null) {
                go2Var.b(baseFloatingView);
            }
            baseFloatingView.postDelayed(new Runnable() { // from class: o.bo2
                @Override // java.lang.Runnable
                public final void run() {
                    do2.this.m();
                }
            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    public do2 d(Activity activity) {
        e(i(activity));
        return this;
    }

    public final void e(FrameLayout frameLayout) {
        BaseFloatingView baseFloatingView;
        if (frameLayout != null && (baseFloatingView = this.a) != null) {
            if (baseFloatingView.getParent() == frameLayout) {
                return;
            }
            if (this.b != null) {
                ViewParent parent = this.a.getParent();
                FrameLayout frameLayout2 = this.b;
                if (parent == frameLayout2) {
                    frameLayout2.removeView(this.a);
                }
            }
            this.b = frameLayout;
            return;
        }
        this.b = frameLayout;
    }

    public do2 f(Activity activity) {
        g(i(activity));
        return this;
    }

    public final void g(FrameLayout frameLayout) {
        n(frameLayout);
        if (this.b == frameLayout) {
            this.b = null;
        }
    }

    public final void h(Context context, FloatingViewType floatingViewType) {
        synchronized (this) {
            try {
                if (this.a != null) {
                    return;
                }
                int i = a.a[floatingViewType.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.a = new CampaignFloatingView(context.getApplicationContext());
                    } else {
                        throw new IllegalStateException("nonsupport type: " + floatingViewType);
                    }
                } else {
                    this.a = new ScreenShotFloatingView(context.getApplicationContext());
                }
                BaseFloatingView baseFloatingView = this.a;
                baseFloatingView.setLayoutParams(baseFloatingView.getParams());
                this.a.setMagnetViewListener(this.c);
                c(this.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final FrameLayout i(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            return (FrameLayout) activity.getWindow().getDecorView().findViewById(16908290);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final /* synthetic */ void k() {
        if (this.a == null) {
            return;
        }
        n(this.b);
        this.a.c();
        this.a = null;
    }

    public do2 l(go2 go2Var) {
        this.c = go2Var;
        return this;
    }

    public do2 m() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: o.co2
            @Override // java.lang.Runnable
            public final void run() {
                do2.this.k();
            }
        });
        return this;
    }

    public final void n(FrameLayout frameLayout) {
        BaseFloatingView baseFloatingView = this.a;
        if (baseFloatingView != null && frameLayout != null && ViewCompat.isAttachedToWindow(baseFloatingView)) {
            frameLayout.removeView(this.a);
            go2 go2Var = this.c;
            if (go2Var != null) {
                go2Var.a(this.a);
            }
        }
    }

    public do2 o(String str) {
        BaseFloatingView baseFloatingView = this.a;
        if (baseFloatingView != null) {
            baseFloatingView.setImage(str);
        }
        return this;
    }

    public do2 p(String str) {
        BaseFloatingView baseFloatingView = this.a;
        if (baseFloatingView != null) {
            baseFloatingView.setText(str);
        }
        return this;
    }
}
