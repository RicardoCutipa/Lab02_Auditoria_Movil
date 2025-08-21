package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
/* loaded from: classes.dex */
public interface g {

    /* loaded from: classes.dex */
    public interface a {
        void b(MenuBuilder menuBuilder, boolean z);

        boolean c(MenuBuilder menuBuilder);
    }

    void b(MenuBuilder menuBuilder, boolean z);

    boolean c(MenuBuilder menuBuilder, e eVar);

    void e(a aVar);

    void f(Parcelable parcelable);

    boolean g(j jVar);

    int getId();

    Parcelable h();

    void i(boolean z);

    boolean j();

    boolean k(MenuBuilder menuBuilder, e eVar);

    void l(Context context, MenuBuilder menuBuilder);
}
