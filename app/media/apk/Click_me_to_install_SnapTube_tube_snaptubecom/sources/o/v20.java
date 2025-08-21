package o;

import com.google.android.exoplayer2.upstream.DataSpec;
import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes2.dex */
public abstract class v20 implements com.google.android.exoplayer2.upstream.a {
    public final boolean a;
    public final ArrayList b = new ArrayList(1);
    public int c;
    public DataSpec d;

    public v20(boolean z) {
        this.a = z;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public final void b(r78 r78Var) {
        if (!this.b.contains(r78Var)) {
            this.b.add(r78Var);
            this.c++;
        }
    }

    public final void c(int i) {
        DataSpec dataSpec = (DataSpec) ni8.j(this.d);
        for (int i2 = 0; i2 < this.c; i2++) {
            ((r78) this.b.get(i2)).e(this, dataSpec, this.a, i);
        }
    }

    public final void d() {
        DataSpec dataSpec = (DataSpec) ni8.j(this.d);
        for (int i = 0; i < this.c; i++) {
            ((r78) this.b.get(i)).b(this, dataSpec, this.a);
        }
        this.d = null;
    }

    public final void e(DataSpec dataSpec) {
        for (int i = 0; i < this.c; i++) {
            ((r78) this.b.get(i)).g(this, dataSpec, this.a);
        }
    }

    public final void f(DataSpec dataSpec) {
        this.d = dataSpec;
        for (int i = 0; i < this.c; i++) {
            ((r78) this.b.get(i)).f(this, dataSpec, this.a);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public /* synthetic */ Map getResponseHeaders() {
        return tc1.a(this);
    }
}
