package m;

import java.io.PrintWriter;
import java.util.ArrayList;
import m.d;
import m.g;
/* compiled from: BackStackRecord.java */
/* loaded from: classes.dex */
public final class a extends a2.a implements g.d {

    /* renamed from: a  reason: collision with root package name */
    public final g f2274a;

    /* renamed from: c  reason: collision with root package name */
    public int f2276c;

    /* renamed from: d  reason: collision with root package name */
    public int f2277d;
    public int e;

    /* renamed from: f  reason: collision with root package name */
    public int f2278f;

    /* renamed from: g  reason: collision with root package name */
    public int f2279g;

    /* renamed from: h  reason: collision with root package name */
    public int f2280h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2281i;

    /* renamed from: j  reason: collision with root package name */
    public String f2282j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f2283k;

    /* renamed from: m  reason: collision with root package name */
    public int f2285m;

    /* renamed from: n  reason: collision with root package name */
    public CharSequence f2286n;

    /* renamed from: o  reason: collision with root package name */
    public int f2287o;

    /* renamed from: p  reason: collision with root package name */
    public CharSequence f2288p;

    /* renamed from: q  reason: collision with root package name */
    public ArrayList<String> f2289q;

    /* renamed from: r  reason: collision with root package name */
    public ArrayList<String> f2290r;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<C0038a> f2275b = new ArrayList<>();

    /* renamed from: l  reason: collision with root package name */
    public int f2284l = -1;

    /* renamed from: s  reason: collision with root package name */
    public boolean f2291s = false;

    /* compiled from: BackStackRecord.java */
    /* renamed from: m.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0038a {

        /* renamed from: a  reason: collision with root package name */
        public int f2292a;

        /* renamed from: b  reason: collision with root package name */
        public d f2293b;

        /* renamed from: c  reason: collision with root package name */
        public int f2294c;

        /* renamed from: d  reason: collision with root package name */
        public int f2295d;
        public int e;

        /* renamed from: f  reason: collision with root package name */
        public int f2296f;

        public C0038a() {
        }

        public C0038a(int i6, d dVar) {
            this.f2292a = i6;
            this.f2293b = dVar;
        }
    }

    public a(g gVar) {
        this.f2274a = gVar;
    }

    public final void A() {
        int size = this.f2275b.size();
        for (int i6 = 0; i6 < size; i6++) {
            C0038a c0038a = this.f2275b.get(i6);
            d dVar = c0038a.f2293b;
            if (dVar != null) {
                int i7 = this.f2279g;
                int i8 = this.f2280h;
                if (dVar.J != null || i7 != 0 || i8 != 0) {
                    dVar.c();
                    d.b bVar = dVar.J;
                    bVar.e = i7;
                    bVar.f2338f = i8;
                }
            }
            switch (c0038a.f2292a) {
                case 1:
                    dVar.D(c0038a.f2294c);
                    this.f2274a.x(dVar, false);
                    break;
                case 2:
                default:
                    StringBuilder c6 = c.b.c("Unknown cmd: ");
                    c6.append(c0038a.f2292a);
                    throw new IllegalArgumentException(c6.toString());
                case 3:
                    dVar.D(c0038a.f2295d);
                    this.f2274a.m0(dVar);
                    break;
                case 4:
                    dVar.D(c0038a.f2295d);
                    this.f2274a.getClass();
                    if (!dVar.f2332z) {
                        dVar.f2332z = true;
                        dVar.K = !dVar.K;
                        break;
                    }
                    break;
                case 5:
                    dVar.D(c0038a.f2294c);
                    this.f2274a.getClass();
                    if (dVar.f2332z) {
                        dVar.f2332z = false;
                        dVar.K = !dVar.K;
                        break;
                    }
                    break;
                case 6:
                    dVar.D(c0038a.f2295d);
                    g gVar = this.f2274a;
                    gVar.getClass();
                    if (!dVar.A) {
                        dVar.A = true;
                        if (dVar.f2316j) {
                            synchronized (gVar.f2360d) {
                                gVar.f2360d.remove(dVar);
                            }
                            dVar.f2316j = false;
                            break;
                        }
                    }
                    break;
                case 7:
                    dVar.D(c0038a.f2294c);
                    this.f2274a.y(dVar);
                    break;
                case 8:
                    this.f2274a.s0(dVar);
                    break;
                case 9:
                    this.f2274a.s0(null);
                    break;
            }
            if (!this.f2291s && c0038a.f2292a != 1 && dVar != null) {
                this.f2274a.f0(dVar);
            }
        }
        if (!this.f2291s) {
            g gVar2 = this.f2274a;
            gVar2.g0(gVar2.f2366k, true);
        }
    }

    public final void B(boolean z5) {
        for (int size = this.f2275b.size() - 1; size >= 0; size--) {
            C0038a c0038a = this.f2275b.get(size);
            d dVar = c0038a.f2293b;
            if (dVar != null) {
                int i6 = this.f2279g;
                int i7 = g.f2356z;
                int i8 = 8194;
                if (i6 != 4097) {
                    if (i6 != 4099) {
                        if (i6 != 8194) {
                            i8 = 0;
                        } else {
                            i8 = 4097;
                        }
                    } else {
                        i8 = 4099;
                    }
                }
                int i9 = this.f2280h;
                if (dVar.J != null || i8 != 0 || i9 != 0) {
                    dVar.c();
                    d.b bVar = dVar.J;
                    bVar.e = i8;
                    bVar.f2338f = i9;
                }
            }
            switch (c0038a.f2292a) {
                case 1:
                    dVar.D(c0038a.f2296f);
                    this.f2274a.m0(dVar);
                    break;
                case 2:
                default:
                    StringBuilder c6 = c.b.c("Unknown cmd: ");
                    c6.append(c0038a.f2292a);
                    throw new IllegalArgumentException(c6.toString());
                case 3:
                    dVar.D(c0038a.e);
                    this.f2274a.x(dVar, false);
                    break;
                case 4:
                    dVar.D(c0038a.e);
                    this.f2274a.getClass();
                    if (dVar.f2332z) {
                        dVar.f2332z = false;
                        dVar.K = !dVar.K;
                        break;
                    }
                    break;
                case 5:
                    dVar.D(c0038a.f2296f);
                    this.f2274a.getClass();
                    if (!dVar.f2332z) {
                        dVar.f2332z = true;
                        dVar.K = !dVar.K;
                        break;
                    }
                    break;
                case 6:
                    dVar.D(c0038a.e);
                    this.f2274a.y(dVar);
                    break;
                case 7:
                    dVar.D(c0038a.f2296f);
                    g gVar = this.f2274a;
                    gVar.getClass();
                    if (!dVar.A) {
                        dVar.A = true;
                        if (dVar.f2316j) {
                            synchronized (gVar.f2360d) {
                                gVar.f2360d.remove(dVar);
                            }
                            dVar.f2316j = false;
                            break;
                        }
                    }
                    break;
                case 8:
                    this.f2274a.s0(null);
                    break;
                case 9:
                    this.f2274a.s0(dVar);
                    break;
            }
            if (!this.f2291s && c0038a.f2292a != 3 && dVar != null) {
                this.f2274a.f0(dVar);
            }
        }
        if (!this.f2291s && z5) {
            g gVar2 = this.f2274a;
            gVar2.g0(gVar2.f2366k, true);
        }
    }

    public final boolean C(ArrayList<a> arrayList, int i6, int i7) {
        int i8;
        int i9;
        if (i7 == i6) {
            return false;
        }
        int size = this.f2275b.size();
        int i10 = -1;
        for (int i11 = 0; i11 < size; i11++) {
            d dVar = this.f2275b.get(i11).f2293b;
            if (dVar != null) {
                i8 = dVar.f2330x;
            } else {
                i8 = 0;
            }
            if (i8 != 0 && i8 != i10) {
                for (int i12 = i6; i12 < i7; i12++) {
                    a aVar = arrayList.get(i12);
                    int size2 = aVar.f2275b.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        d dVar2 = aVar.f2275b.get(i13).f2293b;
                        if (dVar2 != null) {
                            i9 = dVar2.f2330x;
                        } else {
                            i9 = 0;
                        }
                        if (i9 == i8) {
                            return true;
                        }
                    }
                }
                i10 = i8;
            }
        }
        return false;
    }

    @Override // m.g.d
    public final boolean d(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        int i6 = g.f2356z;
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.f2281i) {
            g gVar = this.f2274a;
            if (gVar.f2361f == null) {
                gVar.f2361f = new ArrayList<>();
            }
            gVar.f2361f.add(this);
            return true;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f2284l >= 0) {
            sb.append(" #");
            sb.append(this.f2284l);
        }
        if (this.f2282j != null) {
            sb.append(" ");
            sb.append(this.f2282j);
        }
        sb.append("}");
        return sb.toString();
    }

    public final void w(C0038a c0038a) {
        this.f2275b.add(c0038a);
        c0038a.f2294c = this.f2276c;
        c0038a.f2295d = this.f2277d;
        c0038a.e = this.e;
        c0038a.f2296f = this.f2278f;
    }

    public final void x(int i6) {
        if (!this.f2281i) {
            return;
        }
        int i7 = g.f2356z;
        int size = this.f2275b.size();
        for (int i8 = 0; i8 < size; i8++) {
            d dVar = this.f2275b.get(i8).f2293b;
            if (dVar != null) {
                dVar.f2322p += i6;
                int i9 = g.f2356z;
            }
        }
    }

    public final int y(boolean z5) {
        int size;
        if (!this.f2283k) {
            int i6 = g.f2356z;
            this.f2283k = true;
            if (this.f2281i) {
                g gVar = this.f2274a;
                synchronized (gVar) {
                    ArrayList<Integer> arrayList = gVar.f2364i;
                    if (arrayList != null && arrayList.size() > 0) {
                        ArrayList<Integer> arrayList2 = gVar.f2364i;
                        size = arrayList2.remove(arrayList2.size() - 1).intValue();
                        gVar.f2363h.set(size, this);
                    }
                    if (gVar.f2363h == null) {
                        gVar.f2363h = new ArrayList<>();
                    }
                    size = gVar.f2363h.size();
                    gVar.f2363h.add(this);
                }
                this.f2284l = size;
            } else {
                this.f2284l = -1;
            }
            this.f2274a.X(this, z5);
            return this.f2284l;
        }
        throw new IllegalStateException("commit already called");
    }

    public final void z(String str, PrintWriter printWriter) {
        String str2;
        printWriter.print(str);
        printWriter.print("mName=");
        printWriter.print(this.f2282j);
        printWriter.print(" mIndex=");
        printWriter.print(this.f2284l);
        printWriter.print(" mCommitted=");
        printWriter.println(this.f2283k);
        if (this.f2279g != 0) {
            printWriter.print(str);
            printWriter.print("mTransition=#");
            printWriter.print(Integer.toHexString(this.f2279g));
            printWriter.print(" mTransitionStyle=#");
            printWriter.println(Integer.toHexString(this.f2280h));
        }
        if (this.f2276c != 0 || this.f2277d != 0) {
            printWriter.print(str);
            printWriter.print("mEnterAnim=#");
            printWriter.print(Integer.toHexString(this.f2276c));
            printWriter.print(" mExitAnim=#");
            printWriter.println(Integer.toHexString(this.f2277d));
        }
        if (this.e != 0 || this.f2278f != 0) {
            printWriter.print(str);
            printWriter.print("mPopEnterAnim=#");
            printWriter.print(Integer.toHexString(this.e));
            printWriter.print(" mPopExitAnim=#");
            printWriter.println(Integer.toHexString(this.f2278f));
        }
        if (this.f2285m != 0 || this.f2286n != null) {
            printWriter.print(str);
            printWriter.print("mBreadCrumbTitleRes=#");
            printWriter.print(Integer.toHexString(this.f2285m));
            printWriter.print(" mBreadCrumbTitleText=");
            printWriter.println(this.f2286n);
        }
        if (this.f2287o != 0 || this.f2288p != null) {
            printWriter.print(str);
            printWriter.print("mBreadCrumbShortTitleRes=#");
            printWriter.print(Integer.toHexString(this.f2287o));
            printWriter.print(" mBreadCrumbShortTitleText=");
            printWriter.println(this.f2288p);
        }
        if (!this.f2275b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f2275b.size();
            for (int i6 = 0; i6 < size; i6++) {
                C0038a c0038a = this.f2275b.get(i6);
                switch (c0038a.f2292a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    default:
                        StringBuilder c6 = c.b.c("cmd=");
                        c6.append(c0038a.f2292a);
                        str2 = c6.toString();
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(c0038a.f2293b);
                if (c0038a.f2294c != 0 || c0038a.f2295d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(c0038a.f2294c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c0038a.f2295d));
                }
                if (c0038a.e != 0 || c0038a.f2296f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(c0038a.e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c0038a.f2296f));
                }
            }
        }
    }
}
