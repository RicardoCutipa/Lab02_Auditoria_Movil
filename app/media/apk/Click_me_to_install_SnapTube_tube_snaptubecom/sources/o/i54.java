package o;

import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
/* loaded from: classes.dex */
public abstract class i54 {

    /* loaded from: classes.dex */
    public interface a {
        g54 onCreateLoader(int i, Bundle bundle);

        void onLoadFinished(g54 g54Var, Object obj);

        void onLoaderReset(g54 g54Var);
    }

    public static i54 c(j24 j24Var) {
        return new j54(j24Var, ((nt8) j24Var).getViewModelStore());
    }

    public abstract void a(int i);

    public abstract void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract g54 d(int i, Bundle bundle, a aVar);

    public abstract void e();

    public abstract g54 f(int i, Bundle bundle, a aVar);
}
