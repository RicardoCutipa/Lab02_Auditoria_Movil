package o;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.n;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import o.g54;
import o.i54;
/* loaded from: classes.dex */
public class j54 extends i54 {
    public static boolean c = false;
    public final j24 a;
    public final c b;

    /* loaded from: classes.dex */
    public static class a extends cz4 implements g54.c {
        public final int l;
        public final Bundle m;
        public final g54 n;

        /* renamed from: o  reason: collision with root package name */
        public j24 f584o;
        public b p;
        public g54 q;

        public a(int i, Bundle bundle, g54 g54Var, g54 g54Var2) {
            this.l = i;
            this.m = bundle;
            this.n = g54Var;
            this.q = g54Var2;
            g54Var.registerListener(i, this);
        }

        @Override // o.g54.c
        public void a(g54 g54Var, Object obj) {
            if (j54.c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                p(obj);
                return;
            }
            if (j54.c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            m(obj);
        }

        @Override // androidx.lifecycle.LiveData
        public void k() {
            if (j54.c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.n.startLoading();
        }

        @Override // androidx.lifecycle.LiveData
        public void l() {
            if (j54.c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.n.stopLoading();
        }

        @Override // androidx.lifecycle.LiveData
        public void n(rd5 rd5Var) {
            super.n(rd5Var);
            this.f584o = null;
            this.p = null;
        }

        @Override // o.cz4, androidx.lifecycle.LiveData
        public void p(Object obj) {
            super.p(obj);
            g54 g54Var = this.q;
            if (g54Var != null) {
                g54Var.reset();
                this.q = null;
            }
        }

        public g54 q(boolean z) {
            if (j54.c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.n.cancelLoad();
            this.n.abandon();
            b bVar = this.p;
            if (bVar != null) {
                n(bVar);
                if (z) {
                    bVar.c();
                }
            }
            this.n.unregisterListener(this);
            if ((bVar != null && !bVar.b()) || z) {
                this.n.reset();
                return this.q;
            }
            return this.n;
        }

        public void r(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.l);
            printWriter.print(" mArgs=");
            printWriter.println(this.m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.n);
            g54 g54Var = this.n;
            g54Var.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.p);
                b bVar = this.p;
                bVar.a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(s().dataToString(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(h());
        }

        public g54 s() {
            return this.n;
        }

        public void t() {
            j24 j24Var = this.f584o;
            b bVar = this.p;
            if (j24Var != null && bVar != null) {
                super.n(bVar);
                i(j24Var, bVar);
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.l);
            sb.append(" : ");
            Class<?> cls = this.n.getClass();
            sb.append(cls.getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(cls)));
            sb.append("}}");
            return sb.toString();
        }

        public g54 u(j24 j24Var, i54.a aVar) {
            b bVar = new b(this.n, aVar);
            i(j24Var, bVar);
            rd5 rd5Var = this.p;
            if (rd5Var != null) {
                n(rd5Var);
            }
            this.f584o = j24Var;
            this.p = bVar;
            return this.n;
        }
    }

    /* loaded from: classes.dex */
    public static class b implements rd5 {
        public final g54 a;
        public final i54.a b;
        public boolean c = false;

        public b(g54 g54Var, i54.a aVar) {
            this.a = g54Var;
            this.b = aVar;
        }

        public void a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.c);
        }

        public boolean b() {
            return this.c;
        }

        public void c() {
            if (this.c) {
                if (j54.c) {
                    Log.v("LoaderManager", "  Resetting: " + this.a);
                }
                this.b.onLoaderReset(this.a);
            }
        }

        @Override // o.rd5
        public void onChanged(Object obj) {
            if (j54.c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.a + ": " + this.a.dataToString(obj));
            }
            this.c = true;
            this.b.onLoadFinished(this.a, obj);
        }

        public String toString() {
            return this.b.toString();
        }
    }

    /* loaded from: classes.dex */
    public static class c extends gt8 {
        public static final n.b c = new a();
        public ji7 a = new ji7();
        public boolean b = false;

        /* loaded from: classes.dex */
        public static class a implements n.b {
            @Override // androidx.lifecycle.n.b
            public /* synthetic */ gt8 create(Class cls, x71 x71Var) {
                return jt8.b(this, cls, x71Var);
            }

            @Override // androidx.lifecycle.n.b
            public gt8 create(Class cls) {
                return new c();
            }
        }

        public static c y(mt8 mt8Var) {
            return (c) new androidx.lifecycle.n(mt8Var, c).a(c.class);
        }

        public a C(int i) {
            return (a) this.a.g(i);
        }

        public boolean N() {
            return this.b;
        }

        public void S() {
            int q = this.a.q();
            for (int i = 0; i < q; i++) {
                ((a) this.a.r(i)).t();
            }
        }

        public void T(int i, a aVar) {
            this.a.m(i, aVar);
        }

        public void V(int i) {
            this.a.n(i);
        }

        public void W() {
            this.b = true;
        }

        @Override // o.gt8
        public void onCleared() {
            super.onCleared();
            int q = this.a.q();
            for (int i = 0; i < q; i++) {
                ((a) this.a.r(i)).q(true);
            }
            this.a.b();
        }

        public void s(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.a.q() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.a.q(); i++) {
                    a aVar = (a) this.a.r(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.a.l(i));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.r(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        public void t() {
            this.b = false;
        }
    }

    public j54(j24 j24Var, mt8 mt8Var) {
        this.a = j24Var;
        this.b = c.y(mt8Var);
    }

    @Override // o.i54
    public void a(int i) {
        if (!this.b.N()) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                if (c) {
                    Log.v("LoaderManager", "destroyLoader in " + this + " of " + i);
                }
                a C = this.b.C(i);
                if (C != null) {
                    C.q(true);
                    this.b.V(i);
                    return;
                }
                return;
            }
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    @Override // o.i54
    public void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.b.s(str, fileDescriptor, printWriter, strArr);
    }

    @Override // o.i54
    public g54 d(int i, Bundle bundle, i54.a aVar) {
        if (!this.b.N()) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                a C = this.b.C(i);
                if (c) {
                    Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
                }
                if (C == null) {
                    return g(i, bundle, aVar, null);
                }
                if (c) {
                    Log.v("LoaderManager", "  Re-using existing loader " + C);
                }
                return C.u(this.a, aVar);
            }
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    @Override // o.i54
    public void e() {
        this.b.S();
    }

    @Override // o.i54
    public g54 f(int i, Bundle bundle, i54.a aVar) {
        g54 g54Var;
        if (!this.b.N()) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                if (c) {
                    Log.v("LoaderManager", "restartLoader in " + this + ": args=" + bundle);
                }
                a C = this.b.C(i);
                if (C != null) {
                    g54Var = C.q(false);
                } else {
                    g54Var = null;
                }
                return g(i, bundle, aVar, g54Var);
            }
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    public final g54 g(int i, Bundle bundle, i54.a aVar, g54 g54Var) {
        try {
            this.b.W();
            g54 onCreateLoader = aVar.onCreateLoader(i, bundle);
            if (onCreateLoader != null) {
                if (onCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(onCreateLoader.getClass().getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + onCreateLoader);
                }
                a aVar2 = new a(i, bundle, onCreateLoader, g54Var);
                if (c) {
                    Log.v("LoaderManager", "  Created new loader " + aVar2);
                }
                this.b.T(i, aVar2);
                this.b.t();
                return aVar2.u(this.a, aVar);
            }
            throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
        } catch (Throwable th) {
            this.b.t();
            throw th;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Class<?> cls = this.a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
