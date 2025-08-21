package o;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;
import o.qc1;
/* loaded from: classes.dex */
public abstract class mu implements qc1 {
    public final String a;
    public final AssetManager b;
    public Object c;

    public mu(AssetManager assetManager, String str) {
        this.b = assetManager;
        this.a = str;
    }

    @Override // o.qc1
    public void b() {
        Object obj = this.c;
        if (obj == null) {
            return;
        }
        try {
            c(obj);
        } catch (IOException unused) {
        }
    }

    public abstract void c(Object obj);

    @Override // o.qc1
    public void d(Priority priority, qc1.a aVar) {
        try {
            Object f = f(this.b, this.a);
            this.c = f;
            aVar.f(f);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            aVar.c(e);
        }
    }

    @Override // o.qc1
    public DataSource e() {
        return DataSource.LOCAL;
    }

    public abstract Object f(AssetManager assetManager, String str);

    @Override // o.qc1
    public void cancel() {
    }
}
