package o;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import java.util.Map;
/* loaded from: classes2.dex */
public abstract class go0 implements Loader.e {
    public final DataSpec a;
    public final int b;
    public final Format c;
    public final int d;
    public final Object e;
    public final long f;
    public final long g;
    public final bo7 h;

    public go0(com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec, int i, Format format, int i2, Object obj, long j, long j2) {
        this.h = new bo7(aVar);
        this.a = (DataSpec) ju.e(dataSpec);
        this.b = i;
        this.c = format;
        this.d = i2;
        this.e = obj;
        this.f = j;
        this.g = j2;
    }

    public final long a() {
        return this.h.c();
    }

    public final long b() {
        return this.g - this.f;
    }

    public final Map c() {
        return this.h.e();
    }

    public final Uri d() {
        return this.h.d();
    }
}
