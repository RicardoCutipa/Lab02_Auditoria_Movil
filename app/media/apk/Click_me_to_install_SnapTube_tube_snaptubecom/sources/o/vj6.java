package o;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.InputStream;
import o.cv4;
/* loaded from: classes.dex */
public class vj6 implements cv4 {
    public final cv4 a;
    public final Resources b;

    public vj6(Resources resources, cv4 cv4Var) {
        this.b = resources;
        this.a = cv4Var;
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(Integer num, int i, int i2, pj5 pj5Var) {
        Uri d2 = d(num);
        if (d2 == null) {
            return null;
        }
        return this.a.b(d2, i, i2, pj5Var);
    }

    public final Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.b.getResourcePackageName(num.intValue()) + '/' + this.b.getResourceTypeName(num.intValue()) + '/' + this.b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
                return null;
            }
            return null;
        }
    }

    @Override // o.cv4
    /* renamed from: e */
    public boolean a(Integer num) {
        return true;
    }

    /* loaded from: classes.dex */
    public static final class a implements dv4 {
        public final Resources a;

        public a(Resources resources) {
            this.a = resources;
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new vj6(this.a, fx4Var.d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // o.dv4
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public static class b implements dv4 {
        public final Resources a;

        public b(Resources resources) {
            this.a = resources;
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new vj6(this.a, fx4Var.d(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // o.dv4
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public static class c implements dv4 {
        public final Resources a;

        public c(Resources resources) {
            this.a = resources;
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new vj6(this.a, fx4Var.d(Uri.class, InputStream.class));
        }

        @Override // o.dv4
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public static class d implements dv4 {
        public final Resources a;

        public d(Resources resources) {
            this.a = resources;
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new vj6(this.a, gd8.c());
        }

        @Override // o.dv4
        public void a() {
        }
    }
}
