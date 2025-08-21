package o;

import androidx.lifecycle.g;
import androidx.lifecycle.k;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import java.io.PrintWriter;
import k3.e;
/* compiled from: LoaderManagerImpl.java */
/* loaded from: classes.dex */
public final class a extends a2.a {

    /* renamed from: a  reason: collision with root package name */
    public final g f3245a;

    /* renamed from: b  reason: collision with root package name */
    public final b f3246b;

    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: o.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0045a<D> extends k<D> {
        @Override // androidx.lifecycle.k, androidx.lifecycle.LiveData
        public final void d(D d2) {
            super.d(d2);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(0);
            sb.append(" : ");
            u1.a.k(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* compiled from: LoaderManagerImpl.java */
    /* loaded from: classes.dex */
    public static class b extends n {

        /* renamed from: a  reason: collision with root package name */
        public d.g<C0045a> f3247a = new d.g<>();

        /* compiled from: LoaderManagerImpl.java */
        /* renamed from: o.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0046a {
        }

        static {
            new C0046a();
        }

        @Override // androidx.lifecycle.n
        public final void a() {
            if (this.f3247a.c() <= 0) {
                d.g<C0045a> gVar = this.f3247a;
                int i6 = gVar.f1116d;
                Object[] objArr = gVar.f1115c;
                for (int i7 = 0; i7 < i6; i7++) {
                    objArr[i7] = null;
                }
                gVar.f1116d = 0;
                gVar.f1113a = false;
                return;
            }
            this.f3247a.d(0).getClass();
            throw null;
        }
    }

    public a(g gVar, o oVar) {
        n put;
        this.f3245a = gVar;
        String canonicalName = b.class.getCanonicalName();
        if (canonicalName != null) {
            String e = e.e("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
            n nVar = oVar.f194a.get(e);
            if (!b.class.isInstance(nVar) && (put = oVar.f194a.put(e, (nVar = new b()))) != null) {
                put.a();
            }
            this.f3246b = (b) nVar;
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        u1.a.k(this.f3245a, sb);
        sb.append("}}");
        return sb.toString();
    }

    @Deprecated
    public final void w(String str, PrintWriter printWriter) {
        b bVar = this.f3246b;
        if (bVar.f3247a.c() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            if (bVar.f3247a.c() > 0) {
                C0045a d2 = bVar.f3247a.d(0);
                printWriter.print(str);
                printWriter.print("  #");
                d.g<C0045a> gVar = bVar.f3247a;
                if (gVar.f1113a) {
                    gVar.b();
                }
                printWriter.print(gVar.f1114b[0]);
                printWriter.print(": ");
                printWriter.println(d2.toString());
                printWriter.print(str2);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(str2);
                printWriter.print("mLoader=");
                printWriter.println((Object) null);
                throw null;
            }
        }
    }
}
