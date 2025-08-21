package o;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import coil.size.Size;
import java.io.InputStream;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
/* loaded from: classes.dex */
public final class nu implements vg2 {
    public static final a b = new a(null);
    public final Context a;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public nu(Context context) {
        cr3.f(context, "context");
        this.a = context;
    }

    @Override // o.vg2
    /* renamed from: d */
    public Object b(ma0 ma0Var, Uri uri, Size size, rj5 rj5Var, Continuation continuation) {
        List<String> pathSegments = uri.getPathSegments();
        cr3.e(pathSegments, "data.pathSegments");
        String i0 = CollectionsKt___CollectionsKt.i0(CollectionsKt___CollectionsKt.Q(pathSegments, 1), "/", null, null, 0, null, null, 62, null);
        InputStream open = this.a.getAssets().open(i0);
        cr3.e(open, "context.assets.open(path)");
        ud0 d = se5.d(se5.l(open));
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        cr3.e(singleton, "getSingleton()");
        return new ci7(d, f.e(singleton, i0), DataSource.DISK);
    }

    @Override // o.vg2
    /* renamed from: e */
    public boolean a(Uri uri) {
        cr3.f(uri, "data");
        if (cr3.a(uri.getScheme(), "file") && cr3.a(f.c(uri), "android_asset")) {
            return true;
        }
        return false;
    }

    @Override // o.vg2
    /* renamed from: f */
    public String c(Uri uri) {
        cr3.f(uri, "data");
        String uri2 = uri.toString();
        cr3.e(uri2, "data.toString()");
        return uri2;
    }
}
