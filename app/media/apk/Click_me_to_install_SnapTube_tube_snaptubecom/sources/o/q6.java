package o;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.p6;
/* loaded from: classes.dex */
public final class q6 extends p6 {
    public static final a a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final Intent a(String[] strArr) {
            cr3.f(strArr, MetricTracker.Object.INPUT);
            Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
            cr3.e(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return putExtra;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.p6
    /* renamed from: a */
    public Intent createIntent(Context context, String[] strArr) {
        cr3.f(context, "context");
        cr3.f(strArr, MetricTracker.Object.INPUT);
        return a.a(strArr);
    }

    @Override // o.p6
    /* renamed from: b */
    public p6.a getSynchronousResult(Context context, String[] strArr) {
        cr3.f(context, "context");
        cr3.f(strArr, MetricTracker.Object.INPUT);
        if (strArr.length == 0) {
            return new p6.a(kotlin.collections.d.g());
        }
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(tb6.c(di4.d(strArr.length), 16));
        for (String str2 : strArr) {
            Pair a2 = ca8.a(str2, Boolean.TRUE);
            linkedHashMap.put(a2.getFirst(), a2.getSecond());
        }
        return new p6.a(linkedHashMap);
    }

    @Override // o.p6
    /* renamed from: c */
    public Map parseResult(int i, Intent intent) {
        boolean z;
        if (i != -1) {
            return kotlin.collections.d.g();
        }
        if (intent == null) {
            return kotlin.collections.d.g();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra != null && stringArrayExtra != null) {
            ArrayList arrayList = new ArrayList(intArrayExtra.length);
            for (int i2 : intArrayExtra) {
                if (i2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(Boolean.valueOf(z));
            }
            return kotlin.collections.d.o(CollectionsKt___CollectionsKt.Q0(ArraysKt___ArraysKt.v(stringArrayExtra), arrayList));
        }
        return kotlin.collections.d.g();
    }
}
