package l;

import android.view.Window;
import android.view.WindowInsetsController;
/* compiled from: WindowInsetsControllerCompat.java */
/* loaded from: classes.dex */
public final class l extends u1.a {

    /* renamed from: u  reason: collision with root package name */
    public final WindowInsetsController f2236u;

    public l(Window window) {
        WindowInsetsController insetsController = window.getInsetsController();
        new d.f();
        this.f2236u = insetsController;
    }

    @Override // u1.a
    public final void s(int i6) {
        this.f2236u.hide(i6);
    }
}
