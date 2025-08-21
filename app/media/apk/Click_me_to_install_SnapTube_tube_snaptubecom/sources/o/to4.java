package o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
/* loaded from: classes5.dex */
public class to4 {
    public final WeakReference a;
    public final WeakReference b = null;
    public Uri c;
    public String d;

    public to4(Activity activity) {
        this.a = new WeakReference(activity);
    }

    public static boolean e(Context context) {
        return context.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.camera");
    }

    public final File a() {
        new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        throw null;
    }

    public void b(Context context, int i) {
        File file;
        if (new Intent("android.media.action.IMAGE_CAPTURE").resolveActivity(context.getPackageManager()) != null) {
            try {
                file = a();
            } catch (IOException e) {
                e.printStackTrace();
                file = null;
            }
            if (file != null) {
                this.d = file.getAbsolutePath();
                Context context2 = (Context) this.a.get();
                throw null;
            }
        }
    }

    public String c() {
        return this.d;
    }

    public Uri d() {
        return this.c;
    }
}
