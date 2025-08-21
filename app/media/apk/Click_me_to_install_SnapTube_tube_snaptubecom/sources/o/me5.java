package o;

import android.os.Build;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import o.di6;
import o.ig0;
import o.qc1;
/* loaded from: classes.dex */
public class me5 implements qc1, kg0 {
    public final ig0.a a;
    public final ey2 b;
    public InputStream c;
    public hk6 d;
    public volatile ig0 e;
    public qc1.a f;

    public me5(ig0.a aVar, ey2 ey2Var) {
        this.a = aVar;
        this.b = ey2Var;
    }

    @Override // o.qc1
    public Class a() {
        return InputStream.class;
    }

    @Override // o.qc1
    public void b() {
        try {
            InputStream inputStream = this.c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        hk6 hk6Var = this.d;
        if (hk6Var != null) {
            hk6Var.close();
        }
        this.f = null;
    }

    @Override // o.qc1
    public void cancel() {
        ig0 ig0Var = this.e;
        if (ig0Var != null) {
            ig0Var.cancel();
        }
    }

    @Override // o.qc1
    public void d(Priority priority, qc1.a aVar) {
        di6.a s = new di6.a().s(this.b.f());
        for (Map.Entry entry : this.b.c().entrySet()) {
            s.a((String) entry.getKey(), (String) entry.getValue());
        }
        di6 b = s.b();
        this.f = aVar;
        this.e = this.a.a(b);
        if (Build.VERSION.SDK_INT != 26) {
            FirebasePerfOkHttpClient.enqueue(this.e, this);
            return;
        }
        try {
            onResponse(this.e, FirebasePerfOkHttpClient.execute(this.e));
        } catch (IOException e) {
            onFailure(this.e, e);
        } catch (ClassCastException e2) {
            onFailure(this.e, new IOException("Workaround for framework bug on O", e2));
        }
    }

    @Override // o.qc1
    public DataSource e() {
        return DataSource.REMOTE;
    }

    @Override // o.kg0
    public void onFailure(ig0 ig0Var, IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.f.c(iOException);
    }

    @Override // o.kg0
    public void onResponse(ig0 ig0Var, gk6 gk6Var) {
        this.d = gk6Var.a();
        if (gk6Var.isSuccessful()) {
            InputStream b = a41.b(this.d.byteStream(), this.d.contentLength());
            this.c = b;
            this.f.f(b);
            return;
        }
        this.f.c(new HttpException(gk6Var.v(), gk6Var.f()));
    }
}
