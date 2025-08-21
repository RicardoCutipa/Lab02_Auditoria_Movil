package o;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.zhihu.matisse.internal.entity.Album;
import java.lang.ref.WeakReference;
import o.i54;
/* loaded from: classes5.dex */
public class tf implements i54.a {
    public WeakReference a;
    public i54 b;
    public a c;
    public c27 d;
    public int e = 2;

    /* loaded from: classes5.dex */
    public interface a {
        void X1();

        void Y0(Cursor cursor);
    }

    public void a(int i, Album album, boolean z) {
        this.e = i;
        Bundle bundle = new Bundle();
        bundle.putParcelable("args_album", album);
        bundle.putBoolean("args_enable_capture", z);
        this.b.f(this.e, bundle, this);
    }

    public void b(Album album) {
        c(album, false);
    }

    public void c(Album album, boolean z) {
        this.e = 2;
        Bundle bundle = new Bundle();
        bundle.putParcelable("args_album", album);
        bundle.putBoolean("args_enable_capture", z);
        this.b.f(this.e, bundle, this);
    }

    public void d(FragmentActivity fragmentActivity, a aVar) {
        this.a = new WeakReference(fragmentActivity);
        this.b = fragmentActivity.getSupportLoaderManager();
        this.c = aVar;
    }

    public void e() {
        i54 i54Var = this.b;
        if (i54Var != null) {
            i54Var.a(this.e);
        }
        this.c = null;
    }

    @Override // o.i54.a
    /* renamed from: f */
    public void onLoadFinished(g54 g54Var, Cursor cursor) {
        if (((Context) this.a.get()) == null) {
            return;
        }
        this.c.Y0(cursor);
    }

    @Override // o.i54.a
    public g54 onCreateLoader(int i, Bundle bundle) {
        Album album;
        Context context = (Context) this.a.get();
        if (context == null || (album = (Album) bundle.getParcelable("args_album")) == null) {
            return null;
        }
        boolean z = true;
        if (this.d != null) {
            return uf.j(context, album, (album.f() && bundle.getBoolean("args_enable_capture", false)) ? false : false, this.d);
        }
        return uf.i(context, album, (album.f() && bundle.getBoolean("args_enable_capture", false)) ? false : false);
    }

    @Override // o.i54.a
    public void onLoaderReset(g54 g54Var) {
        if (((Context) this.a.get()) == null) {
            return;
        }
        this.c.X1();
    }
}
