package o;

import android.graphics.Bitmap;
import android.graphics.Movie;
import coil.size.Size;
import java.io.InterruptedIOException;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.JvmOverloads;
/* loaded from: classes.dex */
public final class hx2 implements me1 {
    public static final a b = new a(null);
    public final boolean a;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @JvmOverloads
    public hx2() {
        this(false, 1, null);
    }

    @Override // o.me1
    public boolean a(ud0 ud0Var, String str) {
        cr3.f(ud0Var, "source");
        return je1.g(ud0Var);
    }

    @Override // o.me1
    public Object b(ma0 ma0Var, ud0 ud0Var, Size size, rj5 rj5Var, Continuation continuation) {
        ud0 d;
        Bitmap.Config d2;
        int intValue;
        boolean z = true;
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        try {
            zq3 zq3Var = new zq3(kh0Var, ud0Var);
            if (this.a) {
                d = se5.d(new lt2(zq3Var));
            } else {
                d = se5.d(zq3Var);
            }
            Movie decodeStream = Movie.decodeStream(d.inputStream());
            bu0.a(d, null);
            if (decodeStream == null || decodeStream.width() <= 0 || decodeStream.height() <= 0) {
                z = false;
            }
            if (z) {
                if (decodeStream.isOpaque() && rj5Var.b()) {
                    d2 = Bitmap.Config.RGB_565;
                } else if (i.g(rj5Var.d())) {
                    d2 = Bitmap.Config.ARGB_8888;
                } else {
                    d2 = rj5Var.d();
                }
                tv4 tv4Var = new tv4(decodeStream, ma0Var, d2, rj5Var.k());
                Integer d3 = tx2.d(rj5Var.i());
                if (d3 == null) {
                    intValue = -1;
                } else {
                    intValue = d3.intValue();
                }
                tv4Var.e(intValue);
                tu2 c = tx2.c(rj5Var.i());
                tu2 b2 = tx2.b(rj5Var.i());
                if (c != null || b2 != null) {
                    tv4Var.c(i.c(c, b2));
                }
                tv4Var.d(tx2.a(rj5Var.i()));
                kh0Var.resumeWith(Result.m508constructorimpl(new ie1(tv4Var, false)));
                zq3Var.a();
                Object u = kh0Var.u();
                if (u == dr3.f()) {
                    be1.c(continuation);
                }
                return u;
            }
            throw new IllegalStateException("Failed to decode GIF.".toString());
        } catch (Exception e) {
            if (!(e instanceof InterruptedException) && !(e instanceof InterruptedIOException)) {
                throw e;
            }
            Throwable initCause = new CancellationException("Blocking call was interrupted due to parent cancellation.").initCause(e);
            cr3.e(initCause, "CancellationException(\"Blocking call was interrupted due to parent cancellation.\").initCause(exception)");
            throw initCause;
        }
    }

    public hx2(boolean z) {
        this.a = z;
    }

    public /* synthetic */ hx2(boolean z, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? false : z);
    }
}
