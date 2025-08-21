package coil.fetch;

import android.webkit.MimeTypeMap;
import coil.size.Size;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.f;
import o.fp4;
import o.gf0;
import o.hk6;
import o.ig0;
import o.m73;
import o.ma0;
import o.nf1;
import o.rj5;
import o.vg2;
import o.wq7;
/* loaded from: classes.dex */
public abstract class HttpFetcher implements vg2 {
    public static final a b = new a(null);
    public static final gf0 c = new gf0.a().d().e().a();
    public static final gf0 d = new gf0.a().d().f().a();
    public final ig0.a a;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public HttpFetcher(ig0.a aVar) {
        cr3.f(aVar, "callFactory");
        this.a = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object d(coil.fetch.HttpFetcher r3, o.ma0 r4, java.lang.Object r5, coil.size.Size r6, o.rj5 r7, kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.fetch.HttpFetcher.d(coil.fetch.HttpFetcher, o.ma0, java.lang.Object, coil.size.Size, o.rj5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // o.vg2
    public boolean a(Object obj) {
        return vg2.a.a(this, obj);
    }

    @Override // o.vg2
    public Object b(ma0 ma0Var, Object obj, Size size, rj5 rj5Var, Continuation continuation) {
        return d(this, ma0Var, obj, size, rj5Var, continuation);
    }

    public final String e(m73 m73Var, hk6 hk6Var) {
        String fp4Var;
        cr3.f(m73Var, "data");
        cr3.f(hk6Var, "body");
        fp4 contentType = hk6Var.contentType();
        if (contentType == null) {
            fp4Var = null;
        } else {
            fp4Var = contentType.toString();
        }
        if (fp4Var == null || wq7.M(fp4Var, "text/plain", false, 2, null)) {
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            cr3.e(singleton, "getSingleton()");
            String e = f.e(singleton, m73Var.toString());
            if (e != null) {
                return e;
            }
        }
        if (fp4Var == null) {
            return null;
        }
        return StringsKt__StringsKt.T0(fp4Var, ';', null, 2, null);
    }

    public abstract m73 f(Object obj);
}
