package b2;

import android.os.Bundle;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver;
import y1.a;
/* compiled from: CrashlyticsAnalyticsListener.java */
/* loaded from: classes.dex */
public final class a implements a.InterfaceC0066a {

    /* renamed from: a  reason: collision with root package name */
    public AnalyticsEventReceiver f320a;

    /* renamed from: b  reason: collision with root package name */
    public AnalyticsEventReceiver f321b;

    public final void a(int i6, Bundle bundle) {
        AnalyticsEventReceiver analyticsEventReceiver;
        Logger logger = Logger.getLogger();
        logger.d("Received Analytics message: " + i6 + " " + bundle);
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            if ("clx".equals(bundle2.getString("_o"))) {
                analyticsEventReceiver = this.f320a;
            } else {
                analyticsEventReceiver = this.f321b;
            }
            if (analyticsEventReceiver != null) {
                analyticsEventReceiver.onEvent(string, bundle2);
            }
        }
    }
}
