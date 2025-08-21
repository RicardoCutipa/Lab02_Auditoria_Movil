package o;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import o.qc1;
/* loaded from: classes.dex */
public class f28 implements qc1 {
    public final Uri a;
    public final j28 b;
    public InputStream c;

    /* loaded from: classes.dex */
    public static class a implements i28 {
        public static final String[] b = {"_data"};
        public final ContentResolver a;

        public a(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // o.i28
        public Cursor a(Uri uri) {
            return this.a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* loaded from: classes.dex */
    public static class b implements i28 {
        public static final String[] b = {"_data"};
        public final ContentResolver a;

        public b(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // o.i28
        public Cursor a(Uri uri) {
            return this.a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public f28(Uri uri, j28 j28Var) {
        this.a = uri;
        this.b = j28Var;
    }

    public static f28 c(Context context, Uri uri, i28 i28Var) {
        return new f28(uri, new j28(com.bumptech.glide.a.c(context).j().g(), i28Var, com.bumptech.glide.a.c(context).e(), context.getContentResolver()));
    }

    public static f28 f(Context context, Uri uri) {
        return c(context, uri, new a(context.getContentResolver()));
    }

    public static f28 g(Context context, Uri uri) {
        return c(context, uri, new b(context.getContentResolver()));
    }

    @Override // o.qc1
    public Class a() {
        return InputStream.class;
    }

    @Override // o.qc1
    public void b() {
        InputStream inputStream = this.c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // o.qc1
    public void d(Priority priority, qc1.a aVar) {
        try {
            InputStream h = h();
            this.c = h;
            aVar.f(h);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            aVar.c(e);
        }
    }

    @Override // o.qc1
    public DataSource e() {
        return DataSource.LOCAL;
    }

    public final InputStream h() {
        int i;
        InputStream d = this.b.d(this.a);
        if (d != null) {
            i = this.b.a(this.a);
        } else {
            i = -1;
        }
        if (i != -1) {
            return new v62(d, i);
        }
        return d;
    }

    @Override // o.qc1
    public void cancel() {
    }
}
