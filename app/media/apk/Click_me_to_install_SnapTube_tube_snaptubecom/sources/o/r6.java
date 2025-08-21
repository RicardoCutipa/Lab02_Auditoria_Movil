package o;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import io.intercom.android.sdk.metrics.MetricTracker;
/* loaded from: classes.dex */
public final class r6 extends p6 {
    public static final a a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.p6
    /* renamed from: a */
    public Intent createIntent(Context context, Intent intent) {
        cr3.f(context, "context");
        cr3.f(intent, MetricTracker.Object.INPUT);
        return intent;
    }

    @Override // o.p6
    public ActivityResult parseResult(int i, Intent intent) {
        return new ActivityResult(i, intent);
    }
}
