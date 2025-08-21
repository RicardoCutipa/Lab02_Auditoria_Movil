package o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.snaptube.adLog.AdLogDiskCache;
import com.snaptube.adLog.model.AdLogAction;
import com.snaptube.adLog.model.AdLogEvent;
import com.snaptube.ads.nativead.ClickReportHelper;
import com.wandoujia.base.utils.ThreadPool;
import javax.inject.Inject;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public class ta implements View.OnClickListener {
    public View.OnClickListener a = null;
    public View.OnClickListener b = null;
    @Inject
    o7 c;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ PubnativeAdModel a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public a(PubnativeAdModel pubnativeAdModel, int i, int i2) {
            this.a = pubnativeAdModel;
            this.b = i;
            this.c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdLogDiskCache.b().d(this.a.getPackageName(), AdLogEvent.b.b(AdLogAction.CLICK_INTERNAL).c(this.a).l(this.b).f(this.c).a(), System.currentTimeMillis());
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void P0(ta taVar);
    }

    public ta(Context context) {
        ((b) fb1.a(context.getApplicationContext())).P0(this);
    }

    public bd3 a(View view) {
        while (view != null) {
            if (view instanceof bd3) {
                return (bd3) view;
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        return null;
    }

    public final void b(PubnativeAdModel pubnativeAdModel, int i, int i2) {
        ThreadPool.a(new a(pubnativeAdModel, i, i2));
    }

    public final void c(bd3 bd3Var) {
        u9 a2 = this.c.a(bd3Var.getPlacementAlias());
        if (a2 != null && a2.c != null) {
            if ((bd3Var instanceof View) && bd3Var.e()) {
                ClickReportHelper.a.b(a2.c, (View) bd3Var);
            }
            a2.p();
            b(a2.c, a2.g(), a2.f());
        }
    }

    public void d(View view) {
        bd3 a2 = a(view);
        if (a2 != null) {
            c(a2);
        }
    }

    public void e(View view) {
        bd3 a2 = a(view);
        u9 a3 = this.c.a(a2.getPlacementAlias());
        if (a3 != null && a3.c != null) {
            if ((a2 instanceof View) && a2.e()) {
                ClickReportHelper.a.b(a3.c, view);
            }
            b(a3.c, a3.g(), a3.f());
        }
    }

    public void f(View.OnClickListener onClickListener) {
        this.a = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.b;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        d(view);
        View.OnClickListener onClickListener2 = this.a;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
    }
}
