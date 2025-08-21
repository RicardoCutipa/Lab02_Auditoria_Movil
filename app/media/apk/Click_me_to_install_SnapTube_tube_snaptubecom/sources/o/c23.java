package o;

import android.support.v4.media.session.PlaybackStateCompat;
import o.b23;
/* loaded from: classes5.dex */
public final class c23 {
    public static final a c = new a(null);
    public final ud0 a;
    public long b;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public c23(ud0 ud0Var) {
        cr3.f(ud0Var, "source");
        this.a = ud0Var;
        this.b = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
    }

    public final b23 a() {
        b23.a aVar = new b23.a();
        while (true) {
            String b = b();
            if (b.length() == 0) {
                return aVar.f();
            }
            aVar.c(b);
        }
    }

    public final String b() {
        String readUtf8LineStrict = this.a.readUtf8LineStrict(this.b);
        this.b -= readUtf8LineStrict.length();
        return readUtf8LineStrict;
    }
}
