package o;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class m02 extends MediaDataSource {
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public final wi9 a;
    public long b = -2147483648L;
    public final Context c;
    public final com.bykv.vk.openvk.EW.EW.EW.lc.lc d;

    public m02(Context context, com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        this.c = context;
        this.d = lcVar;
        this.a = new yz4(context, lcVar);
    }

    public static m02 b(Context context, com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        m02 m02Var = new m02(context, lcVar);
        e.put(lcVar.Wd(), m02Var);
        return m02Var;
    }

    public com.bykv.vk.openvk.EW.EW.EW.lc.lc a() {
        return this.d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.d.dms();
        wi9 wi9Var = this.a;
        if (wi9Var != null) {
            wi9Var.NP();
        }
        e.remove(this.d.Wd());
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        if (this.b == -2147483648L) {
            if (this.c != null && !TextUtils.isEmpty(this.d.dms())) {
                this.b = this.a.lc();
            } else {
                return -1L;
            }
        }
        return this.b;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) {
        int a = this.a.a(j, bArr, i, i2);
        int length = bArr.length;
        Objects.toString(Thread.currentThread());
        return a;
    }
}
