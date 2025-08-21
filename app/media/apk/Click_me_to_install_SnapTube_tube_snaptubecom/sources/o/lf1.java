package o;

import android.content.Context;
import o.s21;
/* loaded from: classes.dex */
public final class lf1 implements s21 {
    public final Context a;
    public final s21.a b;

    public lf1(Context context, s21.a aVar) {
        this.a = context.getApplicationContext();
        this.b = aVar;
    }

    private void a() {
        yc7.a(this.a).d(this.b);
    }

    public final void c() {
        yc7.a(this.a).e(this.b);
    }

    @Override // o.h24
    public void onStart() {
        a();
    }

    @Override // o.h24
    public void onStop() {
        c();
    }

    @Override // o.h24
    public void onDestroy() {
    }
}
