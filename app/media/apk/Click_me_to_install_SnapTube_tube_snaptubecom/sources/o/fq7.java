package o;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import o.cv4;
/* loaded from: classes.dex */
public class fq7 implements cv4 {
    public final cv4 a;

    public fq7(cv4 cv4Var) {
        this.a = cv4Var;
    }

    public static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return f(str);
        }
        Uri parse = Uri.parse(str);
        if (parse.getScheme() == null) {
            return f(str);
        }
        return parse;
    }

    public static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(String str, int i, int i2, pj5 pj5Var) {
        Uri e = e(str);
        if (e != null && this.a.a(e)) {
            return this.a.b(e, i, i2, pj5Var);
        }
        return null;
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(String str) {
        return true;
    }

    /* loaded from: classes.dex */
    public static final class a implements dv4 {
        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new fq7(fx4Var.d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // o.dv4
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public static class b implements dv4 {
        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new fq7(fx4Var.d(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // o.dv4
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public static class c implements dv4 {
        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new fq7(fx4Var.d(Uri.class, InputStream.class));
        }

        @Override // o.dv4
        public void a() {
        }
    }
}
