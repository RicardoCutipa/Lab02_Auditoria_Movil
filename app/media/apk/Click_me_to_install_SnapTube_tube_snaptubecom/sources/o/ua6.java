package o;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import o.cv4;
import o.qc1;
/* loaded from: classes.dex */
public final class ua6 implements cv4 {
    public final Context a;
    public final cv4 b;
    public final cv4 c;
    public final Class d;

    /* loaded from: classes.dex */
    public static final class b extends a {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends a {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* loaded from: classes.dex */
    public static final class d implements qc1 {
        public static final String[] k = {"_data"};
        public final Context a;
        public final cv4 b;
        public final cv4 c;
        public final Uri d;
        public final int e;
        public final int f;
        public final pj5 g;
        public final Class h;
        public volatile boolean i;
        public volatile qc1 j;

        public d(Context context, cv4 cv4Var, cv4 cv4Var2, Uri uri, int i, int i2, pj5 pj5Var, Class cls) {
            this.a = context.getApplicationContext();
            this.b = cv4Var;
            this.c = cv4Var2;
            this.d = uri;
            this.e = i;
            this.f = i2;
            this.g = pj5Var;
            this.h = cls;
        }

        @Override // o.qc1
        public Class a() {
            return this.h;
        }

        @Override // o.qc1
        public void b() {
            qc1 qc1Var = this.j;
            if (qc1Var != null) {
                qc1Var.b();
            }
        }

        public final cv4.a c() {
            boolean isExternalStorageLegacy;
            Uri uri;
            isExternalStorageLegacy = Environment.isExternalStorageLegacy();
            if (isExternalStorageLegacy) {
                return this.b.b(h(this.d), this.e, this.f, this.g);
            }
            if (g()) {
                uri = MediaStore.setRequireOriginal(this.d);
            } else {
                uri = this.d;
            }
            return this.c.b(uri, this.e, this.f, this.g);
        }

        @Override // o.qc1
        public void cancel() {
            this.i = true;
            qc1 qc1Var = this.j;
            if (qc1Var != null) {
                qc1Var.cancel();
            }
        }

        @Override // o.qc1
        public void d(Priority priority, qc1.a aVar) {
            try {
                qc1 f = f();
                if (f == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.d));
                    return;
                }
                this.j = f;
                if (this.i) {
                    cancel();
                } else {
                    f.d(priority, aVar);
                }
            } catch (FileNotFoundException e) {
                aVar.c(e);
            }
        }

        @Override // o.qc1
        public DataSource e() {
            return DataSource.LOCAL;
        }

        public final qc1 f() {
            cv4.a c = c();
            if (c != null) {
                return c.c;
            }
            return null;
        }

        public final boolean g() {
            int checkSelfPermission;
            checkSelfPermission = this.a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION");
            if (checkSelfPermission == 0) {
                return true;
            }
            return false;
        }

        public final File h(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor query = this.a.getContentResolver().query(uri, k, null, null, null);
                if (query != null && query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndexOrThrow("_data"));
                    if (!TextUtils.isEmpty(string)) {
                        File file = new File(string);
                        query.close();
                        return file;
                    }
                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }
    }

    public ua6(Context context, cv4 cv4Var, cv4 cv4Var2, Class cls) {
        this.a = context.getApplicationContext();
        this.b = cv4Var;
        this.c = cv4Var2;
        this.d = cls;
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(Uri uri, int i, int i2, pj5 pj5Var) {
        return new cv4.a(new tc5(uri), new d(this.a, this.b, this.c, uri, i, i2, pj5Var, this.d));
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(Uri uri) {
        if (Build.VERSION.SDK_INT >= 29 && wo4.b(uri)) {
            return true;
        }
        return false;
    }

    /* loaded from: classes.dex */
    public static abstract class a implements dv4 {
        public final Context a;
        public final Class b;

        public a(Context context, Class cls) {
            this.a = context;
            this.b = cls;
        }

        @Override // o.dv4
        public final cv4 c(fx4 fx4Var) {
            return new ua6(this.a, fx4Var.d(File.class, this.b), fx4Var.d(Uri.class, this.b), this.b);
        }

        @Override // o.dv4
        public final void a() {
        }
    }
}
