package o;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import coil.size.Size;
import com.mbridge.msdk.MBridgeConstans;
import java.io.InputStream;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes.dex */
public final class zj6 implements vg2 {
    public static final a c = new a(null);
    public final Context a;
    public final ow1 b;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public zj6(Context context, ow1 ow1Var) {
        cr3.f(context, "context");
        cr3.f(ow1Var, "drawableDecoder");
        this.a = context;
        this.b = ow1Var;
    }

    @Override // o.vg2
    /* renamed from: d */
    public Object b(ma0 ma0Var, Uri uri, Size size, rj5 rj5Var, Continuation continuation) {
        Drawable d;
        String authority = uri.getAuthority();
        Integer num = null;
        if (authority == null || !nc0.a(!wq7.A(authority)).booleanValue()) {
            authority = null;
        }
        if (authority != null) {
            List<String> pathSegments = uri.getPathSegments();
            cr3.e(pathSegments, "data.pathSegments");
            String str = (String) CollectionsKt___CollectionsKt.l0(pathSegments);
            if (str != null) {
                num = vq7.m(str);
            }
            if (num != null) {
                int intValue = num.intValue();
                Context e = rj5Var.e();
                Resources resourcesForApplication = e.getPackageManager().getResourcesForApplication(authority);
                cr3.e(resourcesForApplication, "context.packageManager.getResourcesForApplication(packageName)");
                TypedValue typedValue = new TypedValue();
                resourcesForApplication.getValue(intValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                cr3.e(charSequence, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                String obj = charSequence.subSequence(StringsKt__StringsKt.g0(charSequence, '/', 0, false, 6, null), charSequence.length()).toString();
                MimeTypeMap singleton = MimeTypeMap.getSingleton();
                cr3.e(singleton, "getSingleton()");
                String e2 = f.e(singleton, obj);
                if (cr3.a(e2, "text/xml")) {
                    if (cr3.a(authority, e.getPackageName())) {
                        d = d.a(e, intValue);
                    } else {
                        d = d.d(e, resourcesForApplication, intValue);
                    }
                    Drawable drawable = d;
                    boolean k = f.k(drawable);
                    if (k) {
                        Bitmap a2 = this.b.a(drawable, rj5Var.d(), size, rj5Var.k(), rj5Var.a());
                        Resources resources = e.getResources();
                        cr3.e(resources, "context.resources");
                        drawable = new BitmapDrawable(resources, a2);
                    }
                    return new vw1(drawable, k, DataSource.DISK);
                }
                InputStream openRawResource = resourcesForApplication.openRawResource(intValue);
                cr3.e(openRawResource, "resources.openRawResource(resId)");
                return new ci7(se5.d(se5.l(openRawResource)), e2, DataSource.DISK);
            }
            g(uri);
            throw new KotlinNothingValueException();
        }
        g(uri);
        throw new KotlinNothingValueException();
    }

    @Override // o.vg2
    /* renamed from: e */
    public boolean a(Uri uri) {
        cr3.f(uri, "data");
        return cr3.a(uri.getScheme(), "android.resource");
    }

    @Override // o.vg2
    /* renamed from: f */
    public String c(Uri uri) {
        cr3.f(uri, "data");
        StringBuilder sb = new StringBuilder();
        sb.append(uri);
        sb.append('-');
        Configuration configuration = this.a.getResources().getConfiguration();
        cr3.e(configuration, "context.resources.configuration");
        sb.append(f.f(configuration));
        return sb.toString();
    }

    public final Void g(Uri uri) {
        throw new IllegalStateException(cr3.o("Invalid android.resource URI: ", uri));
    }
}
