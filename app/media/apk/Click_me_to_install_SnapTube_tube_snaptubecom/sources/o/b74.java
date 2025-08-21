package o;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;
import o.qc1;
/* loaded from: classes.dex */
public abstract class b74 implements qc1 {
    public final Uri a;
    public final ContentResolver b;
    public Object c;

    public b74(ContentResolver contentResolver, Uri uri) {
        this.b = contentResolver;
        this.a = uri;
    }

    @Override // o.qc1
    public void b() {
        Object obj = this.c;
        if (obj != null) {
            try {
                c(obj);
            } catch (IOException unused) {
            }
        }
    }

    public abstract void c(Object obj);

    @Override // o.qc1
    public final void d(Priority priority, qc1.a aVar) {
        try {
            Object f = f(this.a, this.b);
            this.c = f;
            aVar.f(f);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            aVar.c(e);
        }
    }

    @Override // o.qc1
    public DataSource e() {
        return DataSource.LOCAL;
    }

    public abstract Object f(Uri uri, ContentResolver contentResolver);

    @Override // o.qc1
    public void cancel() {
    }
}
