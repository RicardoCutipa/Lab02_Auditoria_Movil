package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.snaptube.util.ProductionEnv;
import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public class qd {

    /* loaded from: classes4.dex */
    public class a implements Callable {
        public final /* synthetic */ IYouTubeDataAdapter a;
        public final /* synthetic */ String b;

        public a(IYouTubeDataAdapter iYouTubeDataAdapter, String str) {
            this.a = iYouTubeDataAdapter;
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            IYouTubeDataAdapter iYouTubeDataAdapter = this.a;
            return Boolean.valueOf(iYouTubeDataAdapter.executeCommand(iYouTubeDataAdapter.createAddToWatchLaterServiceEndpoint(this.b)));
        }
    }

    public static qr7 d(Context context, ih3 ih3Var, IYouTubeDataAdapter iYouTubeDataAdapter, String str, String str2, Runnable runnable) {
        if (ih3Var == null || iYouTubeDataAdapter == null || context == null || TextUtils.isEmpty(str2)) {
            return null;
        }
        if (!ih3Var.d()) {
            NavigationManager.h1(context, "watch_later");
            return null;
        } else if (YtbLoginStatusHelper.l()) {
            DialogHelper.b(context, null, R.string.not_now, true, null, null, true, "youtube_other");
            return null;
        } else {
            sc9.e(str, str2);
            return i(context, rx.c.K(new a(iYouTubeDataAdapter, str2)), str, str2, true, runnable);
        }
    }

    public static /* synthetic */ Boolean e(IYouTubeDataAdapter iYouTubeDataAdapter, ServiceEndpoint serviceEndpoint) {
        return Boolean.valueOf(iYouTubeDataAdapter.executeCommand(serviceEndpoint));
    }

    public static /* synthetic */ void f(Context context, boolean z, String str, String str2, Runnable runnable, Boolean bool) {
        int i;
        if (bool != null && vv7.U(context)) {
            if (z) {
                if (bool.booleanValue()) {
                    i = R.string.add_to_watch_later_success;
                } else {
                    i = R.string.add_to_watch_later_failed;
                }
            } else if (bool.booleanValue()) {
                i = R.string.remove_from_watch_later_success;
            } else {
                i = R.string.remove_from_watch_later_failed;
            }
            q48.l(context, i);
        }
        sc9.f(str, str2, bool.booleanValue());
        if (bool.booleanValue()) {
            com.snaptube.premium.share.f.Q(str2, z);
        }
        if (bool.booleanValue() && runnable != null) {
            runnable.run();
        }
    }

    public static /* synthetic */ void g(Context context, String str, String str2, boolean z, Throwable th) {
        int i;
        if (w63.b(th) && vv7.U(context)) {
            DialogHelper.b(context, null, R.string.not_now, true, null, null, YtbLoginStatusHelper.l(), "youtube_other");
        }
        sc9.f(str, str2, false);
        ProductionEnv.throwExceptForDebugging(th);
        if (vv7.U(context)) {
            if (z) {
                i = R.string.add_to_watch_later_failed;
            } else {
                i = R.string.remove_from_watch_later_failed;
            }
            q48.l(context, i);
        }
    }

    public static qr7 h(Context context, ih3 ih3Var, final IYouTubeDataAdapter iYouTubeDataAdapter, String str, String str2, final ServiceEndpoint serviceEndpoint, Runnable runnable) {
        if (ih3Var == null || iYouTubeDataAdapter == null || context == null || TextUtils.isEmpty(str2)) {
            return null;
        }
        if (!ih3Var.d()) {
            NavigationManager.h1(context, "watch_later");
            return null;
        }
        sc9.e(str, str2);
        return i(context, rx.c.K(new Callable() { // from class: o.pd
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Boolean e;
                e = qd.e(IYouTubeDataAdapter.this, serviceEndpoint);
                return e;
            }
        }), str, str2, false, runnable);
    }

    public static qr7 i(final Context context, rx.c cVar, final String str, final String str2, final boolean z, final Runnable runnable) {
        return cVar.x0(q18.c).W(yh.c()).s0(new w3() { // from class: o.nd
            @Override // o.w3
            public final void call(Object obj) {
                qd.f(context, z, str, str2, runnable, (Boolean) obj);
            }
        }, new w3() { // from class: o.od
            @Override // o.w3
            public final void call(Object obj) {
                qd.g(context, str, str2, z, (Throwable) obj);
            }
        });
    }
}
