package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public final class nd0 {
    public static final nd0 a = new nd0();
    public static final Map b = new HashMap();

    public static final Object g(Context context, String str, Bitmap bitmap) {
        FileOutputStream fileOutputStream;
        Throwable th;
        Object obj;
        cr3.f(context, "$context");
        cr3.f(bitmap, "$icon");
        Map map = b;
        synchronized (map) {
            try {
                File d = a.d(context, str);
                if (d == null) {
                    return null;
                }
                Bitmap bitmap2 = (Bitmap) map.get(d.getName());
                if (bitmap2 == null && d.exists() && d.length() > 0) {
                    bitmap2 = BitmapFactory.decodeFile(d.getAbsolutePath());
                    map.clear();
                    String name = d.getName();
                    cr3.e(name, "cacheFile.name");
                    map.put(name, bitmap2);
                }
                if (bitmap2 != null && bitmap2.getByteCount() >= bitmap.getByteCount()) {
                    return null;
                }
                try {
                    fileOutputStream = new FileOutputStream(d);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        map.clear();
                        String name2 = d.getName();
                        cr3.e(name2, "cacheFile.name");
                        obj = map.put(name2, bitmap);
                    } catch (Throwable th2) {
                        th = th2;
                        d.delete();
                        th.printStackTrace();
                        obj = dd8.a;
                        jd3.b(fileOutputStream);
                        return obj;
                    }
                } catch (Throwable th3) {
                    fileOutputStream = null;
                    th = th3;
                }
                jd3.b(fileOutputStream);
                return obj;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final File d(Context context, String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    File file = new File(context.getExternalCacheDir(), "webicons");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    String e = ng4.e(og8.g(str));
                    if (e == null) {
                        return null;
                    }
                    return new File(file, e);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public final void e(String str, int i, ImageView imageView) {
        cr3.f(imageView, "target");
        Context context = imageView.getContext();
        cr3.e(context, "context");
        File d = d(context, str);
        if (d == null) {
            imageView.setImageResource(i);
        } else if (d.exists() && d.length() > 0) {
            com.bumptech.glide.a.v(context).v(d).a(xi6.C0(i).m(i)).H0(imageView);
        } else {
            String g = og8.g(str);
            com.bumptech.glide.a.v(context).y(Format.DOWNLOAD_HTTPS + g + "/favicon.ico").a(xi6.C0(i).m(i)).H0(imageView);
        }
    }

    public final void f(final Context context, final String str, final Bitmap bitmap) {
        cr3.f(context, "context");
        cr3.f(bitmap, "icon");
        rx.c.K(new Callable() { // from class: o.kd0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object g;
                g = nd0.g(context, str, bitmap);
                return g;
            }
        }).x0(pu6.d()).s0(new w3() { // from class: o.ld0
            @Override // o.w3
            public final void call(Object obj) {
                nd0.h(obj);
            }
        }, new w3() { // from class: o.md0
            @Override // o.w3
            public final void call(Object obj) {
                nd0.i((Throwable) obj);
            }
        });
    }

    public static final void h(Object obj) {
    }

    public static final void i(Throwable th) {
    }
}
