package o;

import android.content.Context;
import com.snaptube.util.ProductionEnv;
import com.squareup.wire.Message;
import java.io.File;
/* loaded from: classes3.dex */
public final class q66 {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final File a(Context context, String str) {
            cr3.f(context, "context");
            cr3.f(str, "fileName");
            return new File(context.getFilesDir(), str);
        }

        public final void b(File file, Message message) {
            zc7 h;
            cr3.f(file, "cacheFile");
            cr3.f(message, "data");
            td0 td0Var = null;
            try {
                try {
                    h = te5.h(file, false, 1, null);
                    td0Var = se5.c(h);
                    message.encode(td0Var);
                    td0Var.flush();
                } catch (Exception e) {
                    ProductionEnv.throwExceptForDebugging(e);
                }
            } finally {
                jd3.b(td0Var);
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final File a(Context context, String str) {
        return a.a(context, str);
    }

    public static final void b(File file, Message message) {
        a.b(file, message);
    }
}
