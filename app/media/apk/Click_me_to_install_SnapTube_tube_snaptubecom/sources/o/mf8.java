package o;

import android.content.ContentResolver;
import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import o.cv4;
/* loaded from: classes.dex */
public class mf8 implements cv4 {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));
    public final c a;

    /* loaded from: classes.dex */
    public interface c {
        qc1 b(Uri uri);
    }

    public mf8(c cVar) {
        this.a = cVar;
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(Uri uri, int i, int i2, pj5 pj5Var) {
        return new cv4.a(new tc5(uri), this.a.b(uri));
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(Uri uri) {
        return b.contains(uri.getScheme());
    }

    /* loaded from: classes.dex */
    public static final class a implements dv4, c {
        public final ContentResolver a;

        public a(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // o.mf8.c
        public qc1 b(Uri uri) {
            return new lu(this.a, uri);
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new mf8(this);
        }

        @Override // o.dv4
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public static class b implements dv4, c {
        public final ContentResolver a;

        public b(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // o.mf8.c
        public qc1 b(Uri uri) {
            return new mh2(this.a, uri);
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new mf8(this);
        }

        @Override // o.dv4
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public static class d implements dv4, c {
        public final ContentResolver a;

        public d(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // o.mf8.c
        public qc1 b(Uri uri) {
            return new pp7(this.a, uri);
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new mf8(this);
        }

        @Override // o.dv4
        public void a() {
        }
    }
}
