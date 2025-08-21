package coil;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import coil.intercept.EngineInterceptor;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import o.ak6;
import o.bj1;
import o.bq4;
import o.c61;
import o.ci2;
import o.cr3;
import o.d61;
import o.dk3;
import o.do1;
import o.f;
import o.fa0;
import o.ga0;
import o.gq7;
import o.hb4;
import o.ig0;
import o.it3;
import o.k70;
import o.l73;
import o.m73;
import o.ma0;
import o.mj3;
import o.nf1;
import o.nh2;
import o.nn1;
import o.nu;
import o.nu8;
import o.o73;
import o.ou8;
import o.ow1;
import o.pu8;
import o.pw1;
import o.q41;
import o.qu7;
import o.sc6;
import o.uj6;
import o.vh1;
import o.xd0;
import o.y42;
import o.yi6;
import o.ys7;
import o.yy0;
import o.z51;
import o.zd0;
import o.zj6;
/* loaded from: classes.dex */
public final class RealImageLoader implements ImageLoader {
    public static final a r = new a(null);
    public final Context a;
    public final vh1 b;
    public final ma0 c;
    public final sc6 d;
    public final ig0.a e;
    public final y42.d f;
    public final yy0 g;
    public final mj3 h;
    public final c61 i;
    public final bj1 j;
    public final bq4 k;
    public final yi6 l;
    public final ow1 m;
    public final qu7 n;

    /* renamed from: o  reason: collision with root package name */
    public final yy0 f69o;
    public final List p;
    public final AtomicBoolean q;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends kotlin.coroutines.a implements z51 {
        public final /* synthetic */ RealImageLoader b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(z51.a aVar, RealImageLoader realImageLoader) {
            super(aVar);
            this.b = realImageLoader;
        }

        @Override // o.z51
        public void handleException(CoroutineContext coroutineContext, Throwable th) {
            this.b.i();
        }
    }

    public RealImageLoader(Context context, vh1 vh1Var, ma0 ma0Var, sc6 sc6Var, ig0.a aVar, y42.d dVar, yy0 yy0Var, mj3 mj3Var, hb4 hb4Var) {
        cr3.f(context, "context");
        cr3.f(vh1Var, "defaults");
        cr3.f(ma0Var, "bitmapPool");
        cr3.f(sc6Var, "memoryCache");
        cr3.f(aVar, "callFactory");
        cr3.f(dVar, "eventListenerFactory");
        cr3.f(yy0Var, "componentRegistry");
        cr3.f(mj3Var, "options");
        this.a = context;
        this.b = vh1Var;
        this.c = ma0Var;
        this.d = sc6Var;
        this.e = aVar;
        this.f = dVar;
        this.g = yy0Var;
        this.h = mj3Var;
        this.i = d61.a(ys7.b(null, 1, null).plus(nn1.c().q0()).plus(new b(z51.t0, this)));
        this.j = new bj1(this, j().b(), null);
        bq4 bq4Var = new bq4(j().b(), j().c(), j().d());
        this.k = bq4Var;
        yi6 yi6Var = new yi6(null);
        this.l = yi6Var;
        ow1 ow1Var = new ow1(f());
        this.m = ow1Var;
        qu7 qu7Var = new qu7(this, context, mj3Var.c());
        this.n = qu7Var;
        yy0 d = yy0Var.e().c(new gq7(), String.class).c(new ci2(), Uri.class).c(new ak6(context), Uri.class).c(new uj6(context), Integer.class).b(new l73(aVar), Uri.class).b(new o73(aVar), m73.class).b(new nh2(mj3Var.a()), File.class).b(new nu(context), Uri.class).b(new q41(context), Uri.class).b(new zj6(context, ow1Var), Uri.class).b(new pw1(ow1Var), Drawable.class).b(new ga0(), Bitmap.class).a(new fa0(context)).d();
        this.f69o = d;
        this.p = CollectionsKt___CollectionsKt.s0(d.c(), new EngineInterceptor(d, f(), j().b(), j().c(), bq4Var, yi6Var, qu7Var, ow1Var, null));
        this.q = new AtomicBoolean(false);
    }

    @Override // coil.ImageLoader
    public Object a(dk3 dk3Var, Continuation continuation) {
        if (dk3Var.I() instanceof nu8) {
            pu8 g = f.g(((nu8) dk3Var.I()).getView());
            CoroutineContext.a aVar = continuation.getContext().get(it3.u0);
            cr3.c(aVar);
            g.d((it3) aVar);
        }
        return xd0.g(nn1.c().q0(), new RealImageLoader$execute$2(this, dk3Var, null), continuation);
    }

    @Override // coil.ImageLoader
    public do1 b(dk3 dk3Var) {
        it3 d;
        cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        d = zd0.d(this.i, null, null, new RealImageLoader$enqueue$job$1(this, dk3Var, null), 3, null);
        if (dk3Var.I() instanceof nu8) {
            return new ou8(f.g(((nu8) dk3Var.I()).getView()).d(d), (nu8) dk3Var.I());
        }
        return new k70(d);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(2:3|(4:5|6|7|8))|7|8|(2:(0)|(1:69))) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:1|(2:3|(4:5|6|7|8))|163|6|7|8|(2:(0)|(1:69))) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
        r5 = r8;
        r7 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c6, code lost:
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0071: MOVE  (r7 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:21:0x0070 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0070: MOVE  (r5 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:21:0x0070 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02d2 A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #0 {all -> 0x00a1, blocks: (B:23:0x009c, B:100:0x02c8, B:103:0x02d2), top: B:164:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0333 A[Catch: all -> 0x006f, TRY_ENTER, TryCatch #10 {all -> 0x006f, blocks: (B:18:0x006a, B:134:0x035e, B:137:0x036c, B:93:0x0287, B:95:0x028e, B:129:0x0333, B:131:0x0337), top: B:170:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x036c A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #10 {all -> 0x006f, blocks: (B:18:0x006a, B:134:0x035e, B:137:0x036c, B:93:0x0287, B:95:0x028e, B:129:0x0333, B:131:0x0337), top: B:170:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0391 A[Catch: all -> 0x0047, TryCatch #5 {all -> 0x0047, blocks: (B:13:0x0042, B:152:0x03c2, B:155:0x03d0, B:146:0x038d, B:148:0x0391, B:158:0x03dd, B:159:0x03e0), top: B:170:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03d0 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #5 {all -> 0x0047, blocks: (B:13:0x0042, B:152:0x03c2, B:155:0x03d0, B:146:0x038d, B:148:0x0391, B:158:0x03dd, B:159:0x03e0), top: B:170:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03dd A[Catch: all -> 0x0047, TRY_ENTER, TryCatch #5 {all -> 0x0047, blocks: (B:13:0x0042, B:152:0x03c2, B:155:0x03d0, B:146:0x038d, B:148:0x0391, B:158:0x03dd, B:159:0x03e0), top: B:170:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01bf A[Catch: all -> 0x0206, TRY_LEAVE, TryCatch #2 {all -> 0x0206, blocks: (B:59:0x01b1, B:75:0x01f8, B:77:0x0202, B:80:0x0208, B:62:0x01bf, B:63:0x01c3, B:68:0x01de, B:71:0x01e6, B:74:0x01f3, B:66:0x01ca), top: B:166:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ca A[Catch: all -> 0x01e3, TryCatch #2 {all -> 0x0206, blocks: (B:59:0x01b1, B:75:0x01f8, B:77:0x0202, B:80:0x0208, B:62:0x01bf, B:63:0x01c3, B:68:0x01de, B:71:0x01e6, B:74:0x01f3, B:66:0x01ca), top: B:166:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01de A[Catch: all -> 0x01e3, TryCatch #2 {all -> 0x0206, blocks: (B:59:0x01b1, B:75:0x01f8, B:77:0x0202, B:80:0x0208, B:62:0x01bf, B:63:0x01c3, B:68:0x01de, B:71:0x01e6, B:74:0x01f3, B:66:0x01ca), top: B:166:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f3 A[Catch: all -> 0x01e3, TRY_LEAVE, TryCatch #2 {all -> 0x0206, blocks: (B:59:0x01b1, B:75:0x01f8, B:77:0x0202, B:80:0x0208, B:62:0x01bf, B:63:0x01c3, B:68:0x01de, B:71:0x01e6, B:74:0x01f3, B:66:0x01ca), top: B:166:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0202 A[Catch: all -> 0x0206, TryCatch #2 {all -> 0x0206, blocks: (B:59:0x01b1, B:75:0x01f8, B:77:0x0202, B:80:0x0208, B:62:0x01bf, B:63:0x01c3, B:68:0x01de, B:71:0x01e6, B:74:0x01f3, B:66:0x01ca), top: B:166:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0226 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x024f A[Catch: all -> 0x00c6, TryCatch #4 {all -> 0x00c6, blocks: (B:28:0x00c1, B:84:0x022c, B:86:0x024f, B:90:0x0268, B:39:0x0128), top: B:170:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0268 A[Catch: all -> 0x00c6, TRY_LEAVE, TryCatch #4 {all -> 0x00c6, blocks: (B:28:0x00c1, B:84:0x022c, B:86:0x024f, B:90:0x0268, B:39:0x0128), top: B:170:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x028e A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #10 {all -> 0x006f, blocks: (B:18:0x006a, B:134:0x035e, B:137:0x036c, B:93:0x0287, B:95:0x028e, B:129:0x0333, B:131:0x0337), top: B:170:0x0027 }] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int, coil.memory.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(o.dk3 r23, int r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 1030
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.RealImageLoader.e(o.dk3, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public ma0 f() {
        return this.c;
    }

    public vh1 g() {
        return this.b;
    }

    public final y42.d h() {
        return this.f;
    }

    public final hb4 i() {
        return null;
    }

    public sc6 j() {
        return this.d;
    }

    public final mj3 k() {
        return this.h;
    }

    public final void l(dk3 dk3Var, y42 y42Var) {
        y42Var.onCancel(dk3Var);
        dk3.b x = dk3Var.x();
        if (x != null) {
            x.onCancel(dk3Var);
        }
    }

    public final void m(int i) {
        j().c().a(i);
        j().d().a(i);
        f().a(i);
    }
}
