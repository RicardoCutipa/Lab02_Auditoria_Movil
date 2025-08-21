package o;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.snaptube.premium.files.view.DownloadThumbView;
import java.util.List;
/* loaded from: classes2.dex */
public interface fk8 {

    /* loaded from: classes2.dex */
    public static final class a {
        public static /* synthetic */ void a(fk8 fk8Var, List list, boolean z, tu2 tu2Var, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    tu2Var = null;
                }
                fk8Var.a(list, z, tu2Var);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteMediaByPathList");
        }
    }

    void a(List list, boolean z, tu2 tu2Var);

    dw b();

    void c();

    void d();

    void e();

    void f(MediaFile mediaFile, ImageView imageView);

    View g();

    Long h(long j);

    void i(boolean z, List list);

    void j(Context context, List list, List list2, List list3);

    rx.c k(boolean z, int i);

    rx.c l(int i);

    void m();

    String n(String str);

    void o(Context context, boolean z, List list);

    void p(MediaFile mediaFile);

    rx.c q(String str, String str2);

    void r(View view);

    void s(String str, int i);

    void t();

    void u(MediaFile mediaFile, DownloadThumbView downloadThumbView);

    void v(MediaFile mediaFile);
}
