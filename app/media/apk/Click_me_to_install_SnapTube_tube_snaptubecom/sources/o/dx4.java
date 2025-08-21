package o;

import android.os.Build;
import android.os.FileObserver;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class dx4 {
    public List a;

    /* loaded from: classes4.dex */
    public static final class a extends FileObserver {
        public final /* synthetic */ dx4 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, dx4 dx4Var, String str) {
            super(str, i);
            this.a = dx4Var;
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            this.a.a(i, str);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends FileObserver {
        public final /* synthetic */ dx4 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List list, int i, dx4 dx4Var) {
            super(list, i);
            this.a = dx4Var;
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            this.a.a(i, str);
        }
    }

    public dx4(List list, int i) {
        cr3.f(list, "files");
        this.a = new LinkedList();
        if (Build.VERSION.SDK_INT < 29) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                this.a.add(new a(i, this, ((File) it2.next()).getPath()));
            }
            return;
        }
        this.a.add(new b(list, i, this));
    }

    public abstract void a(int i, String str);

    public final void b() {
        for (FileObserver fileObserver : this.a) {
            fileObserver.startWatching();
        }
    }

    public final void c() {
        for (FileObserver fileObserver : this.a) {
            fileObserver.stopWatching();
        }
    }
}
