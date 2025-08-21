package o;

import android.content.Context;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes3.dex */
public class bn5 {
    public static volatile bn5 c;
    public CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public File[] b;

    public static bn5 c() {
        if (c != null) {
            return c;
        }
        synchronized (bn5.class) {
            try {
                if (c != null) {
                    return c;
                }
                c = new bn5();
                return c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Context context, String str) {
        File file = new File(str);
        if (!ai.h() || !d(context, str) || !vv7.a0(file) || this.a.contains(str)) {
            return;
        }
        e("add to waiting list:" + str);
        this.a.add(str);
    }

    public void b() {
        this.b = null;
    }

    public final boolean d(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            if (this.b == null) {
                this.b = context.getApplicationContext().getExternalFilesDirs(null);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (this.b == null) {
            return false;
        }
        int i = 0;
        while (true) {
            File[] fileArr = this.b;
            if (i >= fileArr.length) {
                break;
            }
            File file = fileArr[i];
            if (file != null && str.startsWith(file.getAbsolutePath())) {
                return true;
            }
            i++;
        }
        return false;
    }

    public final void e(String str) {
    }
}
