package o;

import android.content.Context;
import android.net.Uri;
/* loaded from: classes.dex */
public class j98 extends wo1 {
    public Context b;
    public Uri c;

    public j98(wo1 wo1Var, Context context, Uri uri) {
        super(wo1Var);
        this.b = context;
        this.c = uri;
    }

    @Override // o.wo1
    public boolean a() {
        return yo1.b(this.b, this.c);
    }

    @Override // o.wo1
    public Uri c() {
        return this.c;
    }
}
