package o;

import com.google.android.exoplayer2.upstream.HttpDataSource;
import o.ig0;
/* loaded from: classes2.dex */
public final class ge5 extends HttpDataSource.a {
    public final ig0.a b;
    public final String c;
    public final r78 d;
    public final gf0 e;

    public ge5(ig0.a aVar, String str, r78 r78Var) {
        this(aVar, str, r78Var, null);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource.a
    /* renamed from: b */
    public fe5 a(HttpDataSource.c cVar) {
        fe5 fe5Var = new fe5(this.b, this.c, this.e, cVar);
        r78 r78Var = this.d;
        if (r78Var != null) {
            fe5Var.b(r78Var);
        }
        return fe5Var;
    }

    public ge5(ig0.a aVar, String str, r78 r78Var, gf0 gf0Var) {
        this.b = aVar;
        this.c = str;
        this.d = r78Var;
        this.e = gf0Var;
    }
}
