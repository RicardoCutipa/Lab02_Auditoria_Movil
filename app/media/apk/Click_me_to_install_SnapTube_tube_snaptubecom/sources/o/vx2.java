package o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.Priority;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public class vx2 implements dj3 {
    @Override // o.dj3
    public void a(Context context, int i, int i2, ImageView imageView, Uri uri) {
        com.bumptech.glide.a.v(context).g().M0(uri).a(((xi6) ((xi6) new xi6().d0(i, i2)).g0(Priority.HIGH)).q()).H0(imageView);
    }

    @Override // o.dj3
    public void b(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        com.bumptech.glide.a.v(context).c().M0(uri).a(((xi6) ((xi6) ((xi6) new xi6().d0(i, i)).f0(drawable)).m(R.drawable.ic_file_broken)).c()).H0(imageView);
    }

    @Override // o.dj3
    public void c(Context context, int i, int i2, ImageView imageView, Uri uri) {
        com.bumptech.glide.a.v(context).u(uri).a(((xi6) ((xi6) new xi6().d0(i, i2)).g0(Priority.HIGH)).q()).H0(imageView);
    }

    @Override // o.dj3
    public void d(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        com.bumptech.glide.a.v(context).c().M0(uri).a(((xi6) ((xi6) new xi6().d0(i, i)).f0(drawable)).c()).H0(imageView);
    }
}
