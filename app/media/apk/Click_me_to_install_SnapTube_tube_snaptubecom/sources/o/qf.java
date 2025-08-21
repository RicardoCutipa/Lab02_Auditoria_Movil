package o;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import o.i54;
/* loaded from: classes5.dex */
public class qf implements i54.a {
    public WeakReference a;
    public i54 b;
    public a c;
    public int d;
    public boolean e;
    public c27 f;
    public int g = 1;

    /* loaded from: classes5.dex */
    public interface a {
        void k(Cursor cursor);

        void w();
    }

    public int a() {
        return this.d;
    }

    public void b() {
        this.g = 1;
        this.b.f(1, null, this);
    }

    public void c(FragmentActivity fragmentActivity, a aVar) {
        this.a = new WeakReference(fragmentActivity);
        this.b = fragmentActivity.getSupportLoaderManager();
        this.c = aVar;
    }

    public void d() {
        i54 i54Var = this.b;
        if (i54Var != null) {
            i54Var.a(this.g);
        }
        this.c = null;
    }

    @Override // o.i54.a
    /* renamed from: e */
    public void onLoadFinished(g54 g54Var, Cursor cursor) {
        if (((Context) this.a.get()) != null && !this.e) {
            this.e = true;
            this.c.k(cursor);
        }
    }

    public void f(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.d = bundle.getInt("state_current_selection");
    }

    public void g(Bundle bundle) {
        bundle.putInt("state_current_selection", this.d);
    }

    public void h(int i) {
        this.d = i;
    }

    @Override // o.i54.a
    public g54 onCreateLoader(int i, Bundle bundle) {
        Context context = (Context) this.a.get();
        if (context == null) {
            return null;
        }
        this.e = false;
        c27 c27Var = this.f;
        if (c27Var != null) {
            return rf.i(context, c27Var);
        }
        return rf.h(context);
    }

    @Override // o.i54.a
    public void onLoaderReset(g54 g54Var) {
        if (((Context) this.a.get()) == null) {
            return;
        }
        this.c.w();
    }
}
