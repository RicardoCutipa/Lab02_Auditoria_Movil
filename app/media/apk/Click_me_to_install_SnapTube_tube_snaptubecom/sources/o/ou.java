package o;

import android.content.res.AssetManager;
import android.net.Uri;
import o.cv4;
/* loaded from: classes.dex */
public class ou implements cv4 {
    public static final int c = 22;
    public final AssetManager a;
    public final a b;

    /* loaded from: classes.dex */
    public interface a {
        qc1 b(AssetManager assetManager, String str);
    }

    public ou(AssetManager assetManager, a aVar) {
        this.a = assetManager;
        this.b = aVar;
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(Uri uri, int i, int i2, pj5 pj5Var) {
        return new cv4.a(new tc5(uri), this.b.b(this.a, uri.toString().substring(c)));
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(Uri uri) {
        if (!"file".equals(uri.getScheme()) || uri.getPathSegments().isEmpty() || !"android_asset".equals(uri.getPathSegments().get(0))) {
            return false;
        }
        return true;
    }

    /* loaded from: classes.dex */
    public static class b implements dv4, a {
        public final AssetManager a;

        public b(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // o.ou.a
        public qc1 b(AssetManager assetManager, String str) {
            return new lh2(assetManager, str);
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new ou(this.a, this);
        }

        @Override // o.dv4
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public static class c implements dv4, a {
        public final AssetManager a;

        public c(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // o.ou.a
        public qc1 b(AssetManager assetManager, String str) {
            return new lp7(assetManager, str);
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new ou(this.a, this);
        }

        @Override // o.dv4
        public void a() {
        }
    }
}
