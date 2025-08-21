package o;

import android.content.Context;
import com.snaptube.premium.push.fcm.handler.PushInterceptorManager;
import com.snaptube.premium.push.fcm.model.PayloadDataType;
/* loaded from: classes4.dex */
public final class ha6 {
    public static final a c = new a(null);
    public final Context a;
    public ih3 b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Context context, qn5 qn5Var) {
            cr3.f(context, "context");
            cr3.f(qn5Var, "payloadData");
            b(context, qn5Var, false);
        }

        public final void b(Context context, qn5 qn5Var, boolean z) {
            cr3.f(context, "context");
            cr3.f(qn5Var, "payloadData");
            new ha6(context, null).d(qn5Var, z);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PayloadDataType.values().length];
            try {
                iArr[PayloadDataType.INTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PayloadDataType.NOTIFICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public /* synthetic */ ha6(Context context, nf1 nf1Var) {
        this(context);
    }

    public static final void c(Context context, qn5 qn5Var) {
        c.a(context, qn5Var);
    }

    public final rh1 b(Context context, boolean z, qn5 qn5Var) {
        int i;
        PayloadDataType payloadDataType = qn5Var.c;
        if (payloadDataType == null) {
            i = -1;
        } else {
            i = b.a[payloadDataType.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                return new md8(context, z, qn5Var);
            }
            return new ib5(context, z, qn5Var);
        }
        return new aq3(context, z, qn5Var);
    }

    public final void d(qn5 qn5Var, boolean z) {
        new PushInterceptorManager.a().a(b(this.a, z, qn5Var)).b().c();
    }

    public ha6(Context context) {
        this.a = context;
        ih3 r = ((com.snaptube.premium.app.a) fb1.a(context.getApplicationContext())).r();
        cr3.e(r, "get<AppComponent>(contex…ionContext).userManager()");
        this.b = r;
    }
}
