package o;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileNotFoundException;
import o.cv4;
import o.qc1;
/* loaded from: classes.dex */
public final class uo4 implements cv4 {
    public final Context a;

    public uo4(Context context) {
        this.a = context;
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(Uri uri, int i, int i2, pj5 pj5Var) {
        return new cv4.a(new tc5(uri), new b(this.a, uri));
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(Uri uri) {
        return wo4.b(uri);
    }

    /* loaded from: classes.dex */
    public static final class a implements dv4 {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new uo4(this.a);
        }

        @Override // o.dv4
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public static class b implements qc1 {
        public static final String[] c = {"_data"};
        public final Context a;
        public final Uri b;

        public b(Context context, Uri uri) {
            this.a = context;
            this.b = uri;
        }

        @Override // o.qc1
        public Class a() {
            return File.class;
        }

        @Override // o.qc1
        public void d(Priority priority, qc1.a aVar) {
            Cursor query = this.a.getContentResolver().query(this.b, c, null, null, null);
            String str = null;
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        str = query.getString(query.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    query.close();
                }
            }
            if (TextUtils.isEmpty(str)) {
                aVar.c(new FileNotFoundException("Failed to find file path for: " + this.b));
                return;
            }
            aVar.f(new File(str));
        }

        @Override // o.qc1
        public DataSource e() {
            return DataSource.LOCAL;
        }

        @Override // o.qc1
        public void b() {
        }

        @Override // o.qc1
        public void cancel() {
        }
    }
}
