package o;

import android.app.Activity;
import android.os.Build;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import androidx.fragment.app.Fragment;
import java.util.HashMap;
import java.util.Map;
import o.mt2;
/* loaded from: classes2.dex */
public class nt2 {
    public static final oh e = oh.e();
    public final Activity a;
    public final FrameMetricsAggregator b;
    public final Map c;
    public boolean d;

    public nt2(Activity activity) {
        this(activity, new FrameMetricsAggregator(), new HashMap());
    }

    public static boolean a() {
        return true;
    }

    public final gj5 b() {
        if (!this.d) {
            e.a("No recording has been started.");
            return gj5.a();
        }
        SparseIntArray[] b = this.b.b();
        if (b == null) {
            e.a("FrameMetricsAggregator.mMetrics is uninitialized.");
            return gj5.a();
        } else if (b[0] == null) {
            e.a("FrameMetricsAggregator.mMetrics[TOTAL_INDEX] is uninitialized.");
            return gj5.a();
        } else {
            return gj5.e(mt2.a(b));
        }
    }

    public void c() {
        if (this.d) {
            e.b("FrameMetricsAggregator is already recording %s", this.a.getClass().getSimpleName());
            return;
        }
        this.b.a(this.a);
        this.d = true;
    }

    public void d(Fragment fragment) {
        if (!this.d) {
            e.a("Cannot start sub-recording because FrameMetricsAggregator is not recording");
        } else if (this.c.containsKey(fragment)) {
            e.b("Cannot start sub-recording because one is already ongoing with the key %s", fragment.getClass().getSimpleName());
        } else {
            gj5 b = b();
            if (!b.d()) {
                e.b("startFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
            } else {
                this.c.put(fragment, (mt2.a) b.c());
            }
        }
    }

    public gj5 e() {
        if (!this.d) {
            e.a("Cannot stop because no recording was started");
            return gj5.a();
        }
        if (!this.c.isEmpty()) {
            e.a("Sub-recordings are still ongoing! Sub-recordings should be stopped first before stopping Activity screen trace.");
            this.c.clear();
        }
        gj5 b = b();
        try {
            this.b.c(this.a);
        } catch (IllegalArgumentException | NullPointerException e2) {
            if ((e2 instanceof NullPointerException) && Build.VERSION.SDK_INT > 28) {
                throw e2;
            }
            e.k("View not hardware accelerated. Unable to collect FrameMetrics. %s", e2.toString());
            b = gj5.a();
        }
        this.b.d();
        this.d = false;
        return b;
    }

    public gj5 f(Fragment fragment) {
        if (!this.d) {
            e.a("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
            return gj5.a();
        } else if (!this.c.containsKey(fragment)) {
            e.b("Sub-recording associated with key %s was not started or does not exist", fragment.getClass().getSimpleName());
            return gj5.a();
        } else {
            mt2.a aVar = (mt2.a) this.c.remove(fragment);
            gj5 b = b();
            if (!b.d()) {
                e.b("stopFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
                return gj5.a();
            }
            return gj5.e(((mt2.a) b.c()).a(aVar));
        }
    }

    public nt2(Activity activity, FrameMetricsAggregator frameMetricsAggregator, Map map) {
        this.d = false;
        this.a = activity;
        this.b = frameMetricsAggregator;
        this.c = map;
    }
}
