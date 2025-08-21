package o;

import android.content.Context;
import com.snaptube.premium.R;
/* loaded from: classes3.dex */
public final class zw4 {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final String a(Context context, int i, int i2, int i3) {
            cr3.f(context, "context");
            StringBuilder sb = new StringBuilder();
            if (i > 0) {
                sb.append(bk6.b(context, R.plurals.choose_picture, i));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(bk6.b(context, R.plurals.choose_audio, i2));
            }
            if (i3 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(bk6.b(context, R.plurals.choose_video, i3));
            }
            String sb2 = sb.toString();
            cr3.e(sb2, "builder.toString()");
            return sb2;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final String a(Context context, int i, int i2, int i3) {
        return a.a(context, i, i2, i3);
    }
}
