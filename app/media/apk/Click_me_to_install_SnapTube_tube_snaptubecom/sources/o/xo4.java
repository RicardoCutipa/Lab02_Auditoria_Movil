package o;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import o.cv4;
/* loaded from: classes.dex */
public class xo4 implements cv4 {
    public final Context a;

    public xo4(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(Uri uri, int i, int i2, pj5 pj5Var) {
        if (wo4.d(i, i2) && e(pj5Var)) {
            return new cv4.a(new tc5(uri), f28.g(this.a, uri));
        }
        return null;
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(Uri uri) {
        return wo4.c(uri);
    }

    public final boolean e(pj5 pj5Var) {
        Long l = (Long) pj5Var.a(VideoDecoder.d);
        if (l != null && l.longValue() == -1) {
            return true;
        }
        return false;
    }

    /* loaded from: classes.dex */
    public static class a implements dv4 {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new xo4(this.a);
        }

        @Override // o.dv4
        public void a() {
        }
    }
}
