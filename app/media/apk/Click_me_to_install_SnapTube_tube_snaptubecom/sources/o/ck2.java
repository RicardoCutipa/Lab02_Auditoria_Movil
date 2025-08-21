package o;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.dynamiclinks.internal.DynamicLinkData;
import com.google.firebase.dynamiclinks.internal.ShortDynamicLinkImpl;
import o.da3;
/* loaded from: classes2.dex */
public class ck2 extends bk2 {
    public final GoogleApi a;
    public final b76 b;
    public final rj2 c;

    /* loaded from: classes2.dex */
    public static class a extends da3.a {
        @Override // o.da3
        public void E(Status status, ShortDynamicLinkImpl shortDynamicLinkImpl) {
            throw new UnsupportedOperationException();
        }

        @Override // o.da3
        public void t(Status status, DynamicLinkData dynamicLinkData) {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends a {
        public final TaskCompletionSource a;
        public final b76 b;

        public b(b76 b76Var, TaskCompletionSource taskCompletionSource) {
            this.b = b76Var;
            this.a = taskCompletionSource;
        }

        @Override // o.ck2.a, o.da3
        public void t(Status status, DynamicLinkData dynamicLinkData) {
            vn5 vn5Var;
            Bundle bundle;
            lg lgVar;
            if (dynamicLinkData == null) {
                vn5Var = null;
            } else {
                vn5Var = new vn5(dynamicLinkData);
            }
            TaskUtil.setResultOrApiException(status, vn5Var, this.a);
            if (dynamicLinkData == null || (bundle = dynamicLinkData.d().getBundle("scionData")) == null || bundle.keySet() == null || (lgVar = (lg) this.b.get()) == null) {
                return;
            }
            for (String str : bundle.keySet()) {
                lgVar.a("fdl", str, bundle.getBundle(str));
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends TaskApiCall {
        public final String a;
        public final b76 b;

        public c(b76 b76Var, String str) {
            super(null, false, 13201);
            this.a = str;
            this.b = b76Var;
        }

        @Override // com.google.android.gms.common.api.internal.TaskApiCall
        /* renamed from: a */
        public void doExecute(ez1 ez1Var, TaskCompletionSource taskCompletionSource) {
            ez1Var.b(new b(this.b, taskCompletionSource), this.a);
        }
    }

    public ck2(rj2 rj2Var, b76 b76Var) {
        this(new dz1(rj2Var.j()), rj2Var, b76Var);
    }

    @Override // o.bk2
    public Task a(Intent intent) {
        String str;
        vn5 d;
        if (intent != null) {
            str = intent.getDataString();
        } else {
            str = null;
        }
        Task doWrite = this.a.doWrite(new c(this.b, str));
        if (intent != null && (d = d(intent)) != null) {
            return Tasks.forResult(d);
        }
        return doWrite;
    }

    public vn5 d(Intent intent) {
        DynamicLinkData dynamicLinkData = (DynamicLinkData) SafeParcelableSerializer.deserializeFromIntentExtra(intent, "com.google.firebase.dynamiclinks.DYNAMIC_LINK_DATA", DynamicLinkData.CREATOR);
        if (dynamicLinkData != null) {
            return new vn5(dynamicLinkData);
        }
        return null;
    }

    public ck2(GoogleApi googleApi, rj2 rj2Var, b76 b76Var) {
        this.a = googleApi;
        this.c = (rj2) Preconditions.checkNotNull(rj2Var);
        this.b = b76Var;
        if (b76Var.get() == null) {
            Log.w("FDL", "FDL logging failed. Add a dependency for Firebase Analytics to your app to enable logging of Dynamic Link events.");
        }
    }
}
