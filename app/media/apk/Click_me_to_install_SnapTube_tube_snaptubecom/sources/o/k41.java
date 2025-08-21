package o;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* loaded from: classes2.dex */
public final class k41 implements ch3 {
    public static final a c = new a(null);
    public final Context a;
    public final long b;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public final class b implements Callable {
        public final /* synthetic */ k41 a;

        public b(k41 k41Var) {
            cr3.f(k41Var, "this$0");
            this.a = k41Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public String call() {
            Cursor query = this.a.a.getContentResolver().query(Uri.parse("content://com.dywx.growth.provider.UDIDProvider/udid"), null, null, null, null);
            if (query != null) {
                while (query.moveToNext()) {
                    if (cr3.a("udid", query.getString(1))) {
                        return query.getString(2);
                    }
                }
                return null;
            }
            return null;
        }
    }

    public k41(Context context, long j) {
        cr3.f(context, "context");
        this.a = context;
        this.b = j;
    }

    @Override // o.ch3
    public void a(String str) {
        cr3.f(str, "udid");
    }

    @Override // o.ch3
    public String b() {
        String str;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future submit = newSingleThreadExecutor.submit(new b(this));
        try {
            str = (String) submit.get(this.b, TimeUnit.MILLISECONDS);
        } catch (TimeoutException unused) {
            submit.cancel(true);
            str = null;
        }
        newSingleThreadExecutor.shutdownNow();
        return str;
    }

    public /* synthetic */ k41(Context context, long j, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS : j);
    }
}
