package m;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import m.a;
import m.d;
/* compiled from: FragmentManager.java */
/* loaded from: classes.dex */
public final class g extends a2.a implements LayoutInflater.Factory2 {

    /* renamed from: z  reason: collision with root package name */
    public static final /* synthetic */ int f2356z = 0;

    /* renamed from: a  reason: collision with root package name */
    public ArrayList<d> f2357a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2358b;
    public SparseArray<m.d> e;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList<m.a> f2361f;

    /* renamed from: g  reason: collision with root package name */
    public ArrayList<m.d> f2362g;

    /* renamed from: h  reason: collision with root package name */
    public ArrayList<m.a> f2363h;

    /* renamed from: i  reason: collision with root package name */
    public ArrayList<Integer> f2364i;

    /* renamed from: l  reason: collision with root package name */
    public m.f f2367l;

    /* renamed from: m  reason: collision with root package name */
    public a2.a f2368m;

    /* renamed from: n  reason: collision with root package name */
    public m.d f2369n;

    /* renamed from: o  reason: collision with root package name */
    public m.d f2370o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f2371p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f2372q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f2373r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f2374s;

    /* renamed from: t  reason: collision with root package name */
    public ArrayList<m.a> f2375t;

    /* renamed from: u  reason: collision with root package name */
    public ArrayList<Boolean> f2376u;

    /* renamed from: v  reason: collision with root package name */
    public ArrayList<m.d> f2377v;

    /* renamed from: x  reason: collision with root package name */
    public h f2379x;

    /* renamed from: c  reason: collision with root package name */
    public int f2359c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList<m.d> f2360d = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    public final CopyOnWriteArrayList<b> f2365j = new CopyOnWriteArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    public int f2366k = 0;

    /* renamed from: w  reason: collision with root package name */
    public Bundle f2378w = null;

    /* renamed from: y  reason: collision with root package name */
    public a f2380y = new a();

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            g.this.Z();
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public static final class b {
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public static final int[] f2382a = {16842755, 16842960, 16842961};
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public interface d {
        boolean d(ArrayList<m.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class e implements d {

        /* renamed from: a  reason: collision with root package name */
        public final int f2383a;

        /* renamed from: b  reason: collision with root package name */
        public final int f2384b = 1;

        public e(int i6) {
            this.f2383a = i6;
        }

        @Override // m.g.d
        public final boolean d(ArrayList<m.a> arrayList, ArrayList<Boolean> arrayList2) {
            g gVar;
            m.d dVar = g.this.f2370o;
            if (dVar != null && this.f2383a < 0 && (gVar = dVar.f2325s) != null && gVar.j0()) {
                return false;
            }
            return g.this.k0(arrayList, arrayList2, null, this.f2383a, this.f2384b);
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public int f2386a;

        public final void a() {
            throw null;
        }
    }

    static {
        new DecelerateInterpolator(2.5f);
        new DecelerateInterpolator(1.5f);
        new AccelerateInterpolator(2.5f);
        new AccelerateInterpolator(1.5f);
    }

    public static void t0(h hVar) {
        if (hVar == null) {
            return;
        }
        List<m.d> list = hVar.f2387a;
        if (list != null) {
            for (m.d dVar : list) {
                dVar.C = true;
            }
        }
        List<h> list2 = hVar.f2388b;
        if (list2 != null) {
            for (h hVar2 : list2) {
                t0(hVar2);
            }
        }
    }

    public final void A() {
        this.f2358b = false;
        this.f2376u.clear();
        this.f2375t.clear();
    }

    public final void B(m.a aVar, boolean z5, boolean z6, boolean z7) {
        if (z5) {
            aVar.B(z7);
        } else {
            aVar.A();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z5));
        if (z6) {
            o.i(this, arrayList, arrayList2, 0, 1, true);
        }
        if (z7) {
            g0(this.f2366k, true);
        }
        SparseArray<m.d> sparseArray = this.e;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.e.valueAt(i6);
            }
        }
    }

    public final boolean C() {
        if (this.f2366k < 1) {
            return false;
        }
        for (int i6 = 0; i6 < this.f2360d.size(); i6++) {
            m.d dVar = this.f2360d.get(i6);
            if (dVar != null && dVar.s()) {
                return true;
            }
        }
        return false;
    }

    public final boolean D() {
        boolean z5;
        g gVar;
        if (this.f2366k < 1) {
            return false;
        }
        ArrayList<m.d> arrayList = null;
        boolean z6 = false;
        for (int i6 = 0; i6 < this.f2360d.size(); i6++) {
            m.d dVar = this.f2360d.get(i6);
            if (dVar != null) {
                if (!dVar.f2332z && (gVar = dVar.f2325s) != null) {
                    z5 = gVar.D() | false;
                } else {
                    z5 = false;
                }
                if (z5) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(dVar);
                    z6 = true;
                }
            }
        }
        if (this.f2362g != null) {
            for (int i7 = 0; i7 < this.f2362g.size(); i7++) {
                m.d dVar2 = this.f2362g.get(i7);
                if (arrayList == null || !arrayList.contains(dVar2)) {
                    dVar2.getClass();
                }
            }
        }
        this.f2362g = arrayList;
        return z6;
    }

    public final void E() {
        this.f2373r = true;
        Z();
        V(0);
        this.f2367l = null;
        this.f2368m = null;
        this.f2369n = null;
    }

    public final void F(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.F(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final void G(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.G(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final void H(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.H(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final void I(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.I(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final void J(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.J(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final void K(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.K(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final void L(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.L(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final void M(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.M(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final void N(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.N(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final void O(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.O(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final void P(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.P(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final void Q(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.Q(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final void R(boolean z5) {
        m.d dVar = this.f2369n;
        if (dVar != null) {
            g gVar = dVar.f2323q;
            if (gVar instanceof g) {
                gVar.R(true);
            }
        }
        Iterator<b> it = this.f2365j.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (z5) {
                next.getClass();
            } else {
                next.getClass();
                throw null;
            }
        }
    }

    public final boolean S() {
        if (this.f2366k < 1) {
            return false;
        }
        for (int i6 = 0; i6 < this.f2360d.size(); i6++) {
            m.d dVar = this.f2360d.get(i6);
            if (dVar != null && dVar.v()) {
                return true;
            }
        }
        return false;
    }

    public final void T() {
        if (this.f2366k < 1) {
            return;
        }
        for (int i6 = 0; i6 < this.f2360d.size(); i6++) {
            m.d dVar = this.f2360d.get(i6);
            if (dVar != null) {
                dVar.w();
            }
        }
    }

    public final boolean U() {
        if (this.f2366k < 1) {
            return false;
        }
        boolean z5 = false;
        for (int i6 = 0; i6 < this.f2360d.size(); i6++) {
            m.d dVar = this.f2360d.get(i6);
            if (dVar != null && dVar.y()) {
                z5 = true;
            }
        }
        return z5;
    }

    public final void V(int i6) {
        try {
            this.f2358b = true;
            g0(i6, false);
            this.f2358b = false;
            Z();
        } catch (Throwable th) {
            this.f2358b = false;
            throw th;
        }
    }

    public final void W(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        int size5;
        String e6 = k3.e.e(str, "    ");
        SparseArray<m.d> sparseArray = this.e;
        if (sparseArray != null && (size5 = sparseArray.size()) > 0) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(":");
            for (int i6 = 0; i6 < size5; i6++) {
                m.d valueAt = this.e.valueAt(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(valueAt);
                if (valueAt != null) {
                    printWriter.print(e6);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(valueAt.f2329w));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(valueAt.f2330x));
                    printWriter.print(" mTag=");
                    printWriter.println(valueAt.f2331y);
                    printWriter.print(e6);
                    printWriter.print("mState=");
                    printWriter.print(valueAt.f2308a);
                    printWriter.print(" mIndex=");
                    printWriter.print(valueAt.f2311d);
                    printWriter.print(" mWho=");
                    printWriter.print(valueAt.e);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(valueAt.f2322p);
                    printWriter.print(e6);
                    printWriter.print("mAdded=");
                    printWriter.print(valueAt.f2316j);
                    printWriter.print(" mRemoving=");
                    printWriter.print(valueAt.f2317k);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(valueAt.f2318l);
                    printWriter.print(" mInLayout=");
                    printWriter.println(valueAt.f2319m);
                    printWriter.print(e6);
                    printWriter.print("mHidden=");
                    printWriter.print(valueAt.f2332z);
                    printWriter.print(" mDetached=");
                    printWriter.print(valueAt.A);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(valueAt.D);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(e6);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(valueAt.B);
                    printWriter.print(" mRetaining=");
                    printWriter.print(valueAt.C);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(valueAt.I);
                    if (valueAt.f2323q != null) {
                        printWriter.print(e6);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(valueAt.f2323q);
                    }
                    if (valueAt.f2324r != null) {
                        printWriter.print(e6);
                        printWriter.print("mHost=");
                        printWriter.println(valueAt.f2324r);
                    }
                    if (valueAt.f2328v != null) {
                        printWriter.print(e6);
                        printWriter.print("mParentFragment=");
                        printWriter.println(valueAt.f2328v);
                    }
                    if (valueAt.f2312f != null) {
                        printWriter.print(e6);
                        printWriter.print("mArguments=");
                        printWriter.println(valueAt.f2312f);
                    }
                    if (valueAt.f2309b != null) {
                        printWriter.print(e6);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(valueAt.f2309b);
                    }
                    if (valueAt.f2310c != null) {
                        printWriter.print(e6);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(valueAt.f2310c);
                    }
                    if (valueAt.f2313g != null) {
                        printWriter.print(e6);
                        printWriter.print("mTarget=");
                        printWriter.print(valueAt.f2313g);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(valueAt.f2315i);
                    }
                    d.b bVar = valueAt.J;
                    if ((bVar == null ? 0 : bVar.f2337d) != 0) {
                        printWriter.print(e6);
                        printWriter.print("mNextAnim=");
                        d.b bVar2 = valueAt.J;
                        printWriter.println(bVar2 == null ? 0 : bVar2.f2337d);
                    }
                    if (valueAt.F != null) {
                        printWriter.print(e6);
                        printWriter.print("mContainer=");
                        printWriter.println(valueAt.F);
                    }
                    if (valueAt.G != null) {
                        printWriter.print(e6);
                        printWriter.print("mInnerView=");
                        printWriter.println((Object) null);
                    }
                    if (valueAt.e() != null) {
                        printWriter.print(e6);
                        printWriter.print("mAnimatingAway=");
                        printWriter.println(valueAt.e());
                        printWriter.print(e6);
                        printWriter.print("mStateAfterAnimating=");
                        d.b bVar3 = valueAt.J;
                        printWriter.println(bVar3 == null ? 0 : bVar3.f2336c);
                    }
                    m.f fVar = valueAt.f2324r;
                    if ((fVar != null ? fVar.f2353b : null) != null) {
                        new o.a(valueAt, valueAt.b()).w(e6, printWriter);
                    }
                    if (valueAt.f2325s != null) {
                        printWriter.print(e6);
                        printWriter.println("Child " + valueAt.f2325s + ":");
                        valueAt.f2325s.W(k3.e.e(e6, "  "), fileDescriptor, printWriter, strArr);
                    }
                }
            }
        }
        int size6 = this.f2360d.size();
        if (size6 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i7 = 0; i7 < size6; i7++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(this.f2360d.get(i7).toString());
            }
        }
        ArrayList<m.d> arrayList = this.f2362g;
        if (arrayList != null && (size4 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i8 = 0; i8 < size4; i8++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.println(this.f2362g.get(i8).toString());
            }
        }
        ArrayList<m.a> arrayList2 = this.f2361f;
        if (arrayList2 != null && (size3 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i9 = 0; i9 < size3; i9++) {
                m.a aVar = this.f2361f.get(i9);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i9);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.z(e6, printWriter);
            }
        }
        synchronized (this) {
            ArrayList<m.a> arrayList3 = this.f2363h;
            if (arrayList3 != null && (size2 = arrayList3.size()) > 0) {
                printWriter.print(str);
                printWriter.println("Back Stack Indices:");
                for (int i10 = 0; i10 < size2; i10++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i10);
                    printWriter.print(": ");
                    printWriter.println((m.a) this.f2363h.get(i10));
                }
            }
            ArrayList<Integer> arrayList4 = this.f2364i;
            if (arrayList4 != null && arrayList4.size() > 0) {
                printWriter.print(str);
                printWriter.print("mAvailBackStackIndices: ");
                printWriter.println(Arrays.toString(this.f2364i.toArray()));
            }
        }
        ArrayList<d> arrayList5 = this.f2357a;
        if (arrayList5 != null && (size = arrayList5.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i11 = 0; i11 < size; i11++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println((d) this.f2357a.get(i11));
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f2367l);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f2368m);
        if (this.f2369n != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f2369n);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f2366k);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f2371p);
        printWriter.print(" mStopped=");
        printWriter.print(this.f2372q);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f2373r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x003b, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(m.g.d r2, boolean r3) {
        /*
            r1 = this;
            if (r3 != 0) goto L19
            boolean r0 = r1.f2371p
            if (r0 != 0) goto Ld
            boolean r0 = r1.f2372q
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            goto Le
        Ld:
            r0 = 1
        Le:
            if (r0 != 0) goto L11
            goto L19
        L11:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Can not perform this action after onSaveInstanceState"
            r2.<init>(r3)
            throw r2
        L19:
            monitor-enter(r1)
            boolean r0 = r1.f2373r     // Catch: java.lang.Throwable -> L44
            if (r0 != 0) goto L38
            m.f r0 = r1.f2367l     // Catch: java.lang.Throwable -> L44
            if (r0 != 0) goto L23
            goto L38
        L23:
            java.util.ArrayList<m.g$d> r3 = r1.f2357a     // Catch: java.lang.Throwable -> L44
            if (r3 != 0) goto L2e
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L44
            r3.<init>()     // Catch: java.lang.Throwable -> L44
            r1.f2357a = r3     // Catch: java.lang.Throwable -> L44
        L2e:
            java.util.ArrayList<m.g$d> r3 = r1.f2357a     // Catch: java.lang.Throwable -> L44
            r3.add(r2)     // Catch: java.lang.Throwable -> L44
            r1.r0()     // Catch: java.lang.Throwable -> L44
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L44
            return
        L38:
            if (r3 == 0) goto L3c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L44
            return
        L3c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L44
            java.lang.String r3 = "Activity has been destroyed"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L44
            throw r2     // Catch: java.lang.Throwable -> L44
        L44:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L44
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: m.g.X(m.g$d, boolean):void");
    }

    public final void Y() {
        if (!this.f2358b) {
            if (this.f2367l != null) {
                if (Looper.myLooper() == this.f2367l.f2354c.getLooper()) {
                    if (this.f2375t == null) {
                        this.f2375t = new ArrayList<>();
                        this.f2376u = new ArrayList<>();
                    }
                    this.f2358b = true;
                    try {
                        b0(null, null);
                        return;
                    } finally {
                        this.f2358b = false;
                    }
                }
                throw new IllegalStateException("Must be called from main thread of fragment host");
            }
            throw new IllegalStateException("Fragment host has been destroyed");
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    public final boolean Z() {
        boolean z5;
        Y();
        boolean z6 = false;
        while (true) {
            ArrayList<m.a> arrayList = this.f2375t;
            ArrayList<Boolean> arrayList2 = this.f2376u;
            synchronized (this) {
                ArrayList<d> arrayList3 = this.f2357a;
                if (arrayList3 != null && arrayList3.size() != 0) {
                    int size = this.f2357a.size();
                    z5 = false;
                    for (int i6 = 0; i6 < size; i6++) {
                        z5 |= this.f2357a.get(i6).d(arrayList, arrayList2);
                    }
                    this.f2357a.clear();
                    this.f2367l.f2354c.removeCallbacks(this.f2380y);
                }
                z5 = false;
            }
            if (!z5) {
                break;
            }
            this.f2358b = true;
            try {
                n0(this.f2375t, this.f2376u);
                A();
                z6 = true;
            } catch (Throwable th) {
                A();
                throw th;
            }
        }
        if (this.f2374s) {
            this.f2374s = false;
            u0();
        }
        z();
        return z6;
    }

    public final void a0(ArrayList<m.a> arrayList, ArrayList<Boolean> arrayList2, int i6, int i7) {
        int i8;
        boolean z5;
        int i9;
        int i10;
        ArrayList<Boolean> arrayList3 = arrayList2;
        boolean z6 = arrayList.get(i6).f2291s;
        ArrayList<m.d> arrayList4 = this.f2377v;
        if (arrayList4 == null) {
            this.f2377v = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        this.f2377v.addAll(this.f2360d);
        m.d dVar = this.f2370o;
        int i11 = i6;
        boolean z7 = false;
        while (true) {
            int i12 = 1;
            if (i11 < i7) {
                m.a aVar = arrayList.get(i11);
                int i13 = 3;
                if (!arrayList3.get(i11).booleanValue()) {
                    ArrayList<m.d> arrayList5 = this.f2377v;
                    int i14 = 0;
                    while (i14 < aVar.f2275b.size()) {
                        a.C0038a c0038a = aVar.f2275b.get(i14);
                        int i15 = c0038a.f2292a;
                        if (i15 != i12) {
                            if (i15 != 2) {
                                if (i15 != i13 && i15 != 6) {
                                    if (i15 != 7) {
                                        if (i15 == 8) {
                                            aVar.f2275b.add(i14, new a.C0038a(9, dVar));
                                            i14++;
                                            dVar = c0038a.f2293b;
                                        }
                                    }
                                } else {
                                    arrayList5.remove(c0038a.f2293b);
                                    m.d dVar2 = c0038a.f2293b;
                                    if (dVar2 == dVar) {
                                        aVar.f2275b.add(i14, new a.C0038a(9, dVar2));
                                        i14++;
                                        dVar = null;
                                    }
                                }
                            } else {
                                m.d dVar3 = c0038a.f2293b;
                                int i16 = dVar3.f2330x;
                                int size = arrayList5.size() - 1;
                                boolean z8 = false;
                                while (size >= 0) {
                                    m.d dVar4 = arrayList5.get(size);
                                    if (dVar4.f2330x == i16) {
                                        if (dVar4 == dVar3) {
                                            i10 = i16;
                                            z8 = true;
                                        } else {
                                            if (dVar4 == dVar) {
                                                i10 = i16;
                                                aVar.f2275b.add(i14, new a.C0038a(9, dVar4));
                                                i14++;
                                                dVar = null;
                                            } else {
                                                i10 = i16;
                                            }
                                            a.C0038a c0038a2 = new a.C0038a(3, dVar4);
                                            c0038a2.f2294c = c0038a.f2294c;
                                            c0038a2.e = c0038a.e;
                                            c0038a2.f2295d = c0038a.f2295d;
                                            c0038a2.f2296f = c0038a.f2296f;
                                            aVar.f2275b.add(i14, c0038a2);
                                            arrayList5.remove(dVar4);
                                            i14++;
                                        }
                                    } else {
                                        i10 = i16;
                                    }
                                    size--;
                                    i16 = i10;
                                }
                                if (z8) {
                                    aVar.f2275b.remove(i14);
                                    i14--;
                                } else {
                                    i9 = 1;
                                    c0038a.f2292a = 1;
                                    arrayList5.add(dVar3);
                                    i14 += i9;
                                    i13 = 3;
                                    i12 = 1;
                                }
                            }
                            i9 = 1;
                            i14 += i9;
                            i13 = 3;
                            i12 = 1;
                        }
                        i9 = 1;
                        arrayList5.add(c0038a.f2293b);
                        i14 += i9;
                        i13 = 3;
                        i12 = 1;
                    }
                } else {
                    ArrayList<m.d> arrayList6 = this.f2377v;
                    for (int i17 = 0; i17 < aVar.f2275b.size(); i17++) {
                        a.C0038a c0038a3 = aVar.f2275b.get(i17);
                        int i18 = c0038a3.f2292a;
                        if (i18 != 1) {
                            if (i18 != 3) {
                                switch (i18) {
                                    case 8:
                                        dVar = null;
                                        break;
                                    case 9:
                                        dVar = c0038a3.f2293b;
                                        break;
                                }
                            }
                            arrayList6.add(c0038a3.f2293b);
                        }
                        arrayList6.remove(c0038a3.f2293b);
                    }
                }
                if (!z7 && !aVar.f2281i) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                i11++;
                arrayList3 = arrayList2;
            } else {
                this.f2377v.clear();
                if (!z6) {
                    o.i(this, arrayList, arrayList2, i6, i7, false);
                }
                for (int i19 = i6; i19 < i7; i19++) {
                    m.a aVar2 = arrayList.get(i19);
                    if (arrayList2.get(i19).booleanValue()) {
                        aVar2.x(-1);
                        if (i19 == i7 - 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        aVar2.B(z5);
                    } else {
                        aVar2.x(1);
                        aVar2.A();
                    }
                }
                if (z6) {
                    d.d<m.d> dVar5 = new d.d<>();
                    w(dVar5);
                    l0(arrayList, arrayList2, i6, i7, dVar5);
                    int i20 = dVar5.f1091c;
                    for (int i21 = 0; i21 < i20; i21++) {
                        if (!((m.d) dVar5.f1090b[i21]).f2316j) {
                            throw null;
                        }
                    }
                }
                int i22 = i6;
                if (i7 != i22 && z6) {
                    o.i(this, arrayList, arrayList2, i6, i7, true);
                    g0(this.f2366k, true);
                }
                while (i22 < i7) {
                    m.a aVar3 = arrayList.get(i22);
                    if (arrayList2.get(i22).booleanValue() && (i8 = aVar3.f2284l) >= 0) {
                        synchronized (this) {
                            this.f2363h.set(i8, null);
                            if (this.f2364i == null) {
                                this.f2364i = new ArrayList<>();
                            }
                            this.f2364i.add(Integer.valueOf(i8));
                        }
                        aVar3.f2284l = -1;
                    }
                    aVar3.getClass();
                    i22++;
                }
                return;
            }
        }
    }

    public final void b0(ArrayList<m.a> arrayList, ArrayList<Boolean> arrayList2) {
    }

    public final m.d c0(int i6) {
        for (int size = this.f2360d.size() - 1; size >= 0; size--) {
            m.d dVar = this.f2360d.get(size);
            if (dVar != null && dVar.f2329w == i6) {
                return dVar;
            }
        }
        SparseArray<m.d> sparseArray = this.e;
        if (sparseArray != null) {
            for (int size2 = sparseArray.size() - 1; size2 >= 0; size2--) {
                m.d valueAt = this.e.valueAt(size2);
                if (valueAt != null && valueAt.f2329w == i6) {
                    return valueAt;
                }
            }
            return null;
        }
        return null;
    }

    public final m.d d0(String str) {
        m.d d2;
        SparseArray<m.d> sparseArray = this.e;
        if (sparseArray != null) {
            int size = sparseArray.size();
            while (true) {
                size--;
                if (size >= 0) {
                    m.d valueAt = this.e.valueAt(size);
                    if (valueAt != null && (d2 = valueAt.d(str)) != null) {
                        return d2;
                    }
                } else {
                    return null;
                }
            }
        } else {
            return null;
        }
    }

    public final void e0(m.d dVar) {
        if (dVar.f2311d >= 0) {
            return;
        }
        int i6 = this.f2359c;
        this.f2359c = i6 + 1;
        dVar.C(i6, this.f2369n);
        if (this.e == null) {
            this.e = new SparseArray<>();
        }
        this.e.put(dVar.f2311d, dVar);
    }

    public final void f0(m.d dVar) {
        int i6;
        int i7;
        boolean z5;
        if (dVar == null) {
            return;
        }
        int i8 = this.f2366k;
        if (dVar.f2317k) {
            if (dVar.f2322p > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                i8 = Math.min(i8, 1);
            } else {
                i8 = Math.min(i8, 0);
            }
        }
        int i9 = i8;
        d.b bVar = dVar.J;
        if (bVar == null) {
            i6 = 0;
        } else {
            i6 = bVar.e;
        }
        if (bVar == null) {
            i7 = 0;
        } else {
            i7 = bVar.f2338f;
        }
        h0(dVar, i9, i6, i7, false);
        if (dVar.K) {
            dVar.K = false;
        }
    }

    public final void g0(int i6, boolean z5) {
        if (this.f2367l == null && i6 != 0) {
            throw new IllegalStateException("No activity");
        }
        if (!z5 && i6 == this.f2366k) {
            return;
        }
        this.f2366k = i6;
        if (this.e != null) {
            int size = this.f2360d.size();
            for (int i7 = 0; i7 < size; i7++) {
                f0(this.f2360d.get(i7));
            }
            int size2 = this.e.size();
            for (int i8 = 0; i8 < size2; i8++) {
                m.d valueAt = this.e.valueAt(i8);
                if (valueAt != null && (valueAt.f2317k || valueAt.A)) {
                    valueAt.getClass();
                    f0(valueAt);
                }
            }
            u0();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0082, code lost:
        if (r0 != 3) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:278:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h0(m.d r17, int r18, int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 1465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.g.h0(m.d, int, int, int, boolean):void");
    }

    public final void i0() {
        g gVar;
        this.f2379x = null;
        this.f2371p = false;
        this.f2372q = false;
        int size = this.f2360d.size();
        for (int i6 = 0; i6 < size; i6++) {
            m.d dVar = this.f2360d.get(i6);
            if (dVar != null && (gVar = dVar.f2325s) != null) {
                gVar.i0();
            }
        }
    }

    public final boolean j0() {
        boolean z5;
        g gVar;
        if (!this.f2371p && !this.f2372q) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5) {
            Z();
            Y();
            m.d dVar = this.f2370o;
            if (dVar != null && (gVar = dVar.f2325s) != null && gVar.j0()) {
                return true;
            }
            boolean k02 = k0(this.f2375t, this.f2376u, null, -1, 0);
            if (k02) {
                this.f2358b = true;
                try {
                    n0(this.f2375t, this.f2376u);
                } finally {
                    A();
                }
            }
            if (this.f2374s) {
                this.f2374s = false;
                u0();
            }
            z();
            return k02;
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }

    public final boolean k0(ArrayList<m.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i6, int i7) {
        int i8;
        ArrayList<m.a> arrayList3 = this.f2361f;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i6 < 0 && (i7 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f2361f.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            if (str == null && i6 < 0) {
                i8 = -1;
            } else {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    m.a aVar = this.f2361f.get(size2);
                    if ((str != null && str.equals(aVar.f2282j)) || (i6 >= 0 && i6 == aVar.f2284l)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i7 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        m.a aVar2 = this.f2361f.get(size2);
                        if (str == null || !str.equals(aVar2.f2282j)) {
                            if (i6 < 0 || i6 != aVar2.f2284l) {
                                break;
                            }
                        }
                    }
                }
                i8 = size2;
            }
            if (i8 == this.f2361f.size() - 1) {
                return false;
            }
            for (int size3 = this.f2361f.size() - 1; size3 > i8; size3--) {
                arrayList.add(this.f2361f.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    public final int l0(ArrayList<m.a> arrayList, ArrayList<Boolean> arrayList2, int i6, int i7, d.d<m.d> dVar) {
        for (int i8 = i7 - 1; i8 >= i6; i8--) {
            m.a aVar = arrayList.get(i8);
            arrayList2.get(i8).booleanValue();
            for (int i9 = 0; i9 < aVar.f2275b.size(); i9++) {
                m.d dVar2 = aVar.f2275b.get(i9).f2293b;
            }
        }
        return i7;
    }

    public final void m0(m.d dVar) {
        boolean z5;
        if (dVar.f2322p > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z6 = !z5;
        if (!dVar.A || z6) {
            synchronized (this.f2360d) {
                this.f2360d.remove(dVar);
            }
            dVar.f2316j = false;
            dVar.f2317k = true;
        }
    }

    public final void n0(ArrayList<m.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList2 != null && arrayList.size() == arrayList2.size()) {
                b0(arrayList, arrayList2);
                int size = arrayList.size();
                int i6 = 0;
                int i7 = 0;
                while (i6 < size) {
                    if (!arrayList.get(i6).f2291s) {
                        if (i7 != i6) {
                            a0(arrayList, arrayList2, i7, i6);
                        }
                        i7 = i6 + 1;
                        if (arrayList2.get(i6).booleanValue()) {
                            while (i7 < size && arrayList2.get(i7).booleanValue() && !arrayList.get(i7).f2291s) {
                                i7++;
                            }
                        }
                        a0(arrayList, arrayList2, i6, i7);
                        i6 = i7 - 1;
                    }
                    i6++;
                }
                if (i7 != size) {
                    a0(arrayList, arrayList2, i7, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(Parcelable parcelable, h hVar) {
        List<h> list;
        List<androidx.lifecycle.o> list2;
        int i6;
        h hVar2;
        int i7;
        j[] jVarArr;
        if (parcelable == null) {
            return;
        }
        i iVar = (i) parcelable;
        if (iVar.f2390a == null) {
            return;
        }
        androidx.lifecycle.o oVar = null;
        if (hVar != null) {
            List<m.d> list3 = hVar.f2387a;
            list = hVar.f2388b;
            list2 = hVar.f2389c;
            if (list3 != null) {
                i7 = list3.size();
            } else {
                i7 = 0;
            }
            for (int i8 = 0; i8 < i7; i8++) {
                m.d dVar = list3.get(i8);
                int i9 = 0;
                while (true) {
                    jVarArr = iVar.f2390a;
                    if (i9 >= jVarArr.length || jVarArr[i9].f2395b == dVar.f2311d) {
                        break;
                    }
                    i9++;
                }
                if (i9 != jVarArr.length) {
                    j jVar = jVarArr[i9];
                    jVar.f2404l = dVar;
                    dVar.f2310c = null;
                    dVar.f2322p = 0;
                    dVar.f2319m = false;
                    dVar.f2316j = false;
                    dVar.f2313g = null;
                    Bundle bundle = jVar.f2403k;
                    if (bundle != null) {
                        bundle.setClassLoader(this.f2367l.f2353b.getClassLoader());
                        dVar.f2310c = jVar.f2403k.getSparseParcelableArray("android:view_state");
                        dVar.f2309b = jVar.f2403k;
                    }
                } else {
                    StringBuilder c6 = c.b.c("Could not find active fragment with index ");
                    c6.append(dVar.f2311d);
                    v0(new IllegalStateException(c6.toString()));
                    throw null;
                }
            }
        } else {
            list = null;
            list2 = null;
        }
        this.e = new SparseArray<>(iVar.f2390a.length);
        int i10 = 0;
        while (true) {
            j[] jVarArr2 = iVar.f2390a;
            if (i10 >= jVarArr2.length) {
                break;
            }
            j jVar2 = jVarArr2[i10];
            if (jVar2 != null) {
                if (list != null && i10 < list.size()) {
                    hVar2 = list.get(i10);
                } else {
                    hVar2 = oVar;
                }
                if (list2 != null && i10 < list2.size()) {
                    oVar = list2.get(i10);
                }
                m.f fVar = this.f2367l;
                a2.a aVar = this.f2368m;
                m.d dVar2 = this.f2369n;
                if (jVar2.f2404l == null) {
                    Context context = fVar.f2353b;
                    Bundle bundle2 = jVar2.f2401i;
                    if (bundle2 != null) {
                        bundle2.setClassLoader(context.getClassLoader());
                    }
                    if (aVar != null) {
                        jVar2.f2404l = aVar.i(context, jVar2.f2394a, jVar2.f2401i);
                    } else {
                        jVar2.f2404l = m.d.g(context, jVar2.f2394a, jVar2.f2401i);
                    }
                    Bundle bundle3 = jVar2.f2403k;
                    if (bundle3 != null) {
                        bundle3.setClassLoader(context.getClassLoader());
                        jVar2.f2404l.f2309b = jVar2.f2403k;
                    }
                    jVar2.f2404l.C(jVar2.f2395b, dVar2);
                    m.d dVar3 = jVar2.f2404l;
                    dVar3.f2318l = jVar2.f2396c;
                    dVar3.f2320n = true;
                    dVar3.f2329w = jVar2.f2397d;
                    dVar3.f2330x = jVar2.e;
                    dVar3.f2331y = jVar2.f2398f;
                    dVar3.B = jVar2.f2399g;
                    dVar3.A = jVar2.f2400h;
                    dVar3.f2332z = jVar2.f2402j;
                    dVar3.f2323q = fVar.f2355d;
                }
                m.d dVar4 = jVar2.f2404l;
                dVar4.f2326t = hVar2;
                dVar4.f2327u = oVar;
                this.e.put(dVar4.f2311d, dVar4);
                jVar2.f2404l = null;
            }
            i10++;
            oVar = null;
        }
        if (hVar != null) {
            List<m.d> list4 = hVar.f2387a;
            if (list4 != null) {
                i6 = list4.size();
            } else {
                i6 = 0;
            }
            for (int i11 = 0; i11 < i6; i11++) {
                m.d dVar5 = list4.get(i11);
                int i12 = dVar5.f2314h;
                if (i12 >= 0) {
                    m.d dVar6 = this.e.get(i12);
                    dVar5.f2313g = dVar6;
                    if (dVar6 == null) {
                        Log.w("FragmentManager", "Re-attaching retained fragment " + dVar5 + " target no longer exists: " + dVar5.f2314h);
                    }
                }
            }
        }
        this.f2360d.clear();
        if (iVar.f2391b != null) {
            int i13 = 0;
            while (true) {
                int[] iArr = iVar.f2391b;
                if (i13 >= iArr.length) {
                    break;
                }
                m.d dVar7 = this.e.get(iArr[i13]);
                if (dVar7 != null) {
                    dVar7.f2316j = true;
                    if (!this.f2360d.contains(dVar7)) {
                        synchronized (this.f2360d) {
                            this.f2360d.add(dVar7);
                        }
                        i13++;
                    } else {
                        throw new IllegalStateException("Already added!");
                    }
                } else {
                    StringBuilder c7 = c.b.c("No instantiated fragment for index #");
                    c7.append(iVar.f2391b[i13]);
                    v0(new IllegalStateException(c7.toString()));
                    throw null;
                }
            }
        }
        if (iVar.f2392c != null) {
            this.f2361f = new ArrayList<>(iVar.f2392c.length);
            int i14 = 0;
            while (true) {
                m.b[] bVarArr = iVar.f2392c;
                if (i14 >= bVarArr.length) {
                    break;
                }
                m.b bVar = bVarArr[i14];
                bVar.getClass();
                m.a aVar2 = new m.a(this);
                int i15 = 0;
                while (i15 < bVar.f2297a.length) {
                    a.C0038a c0038a = new a.C0038a();
                    int[] iArr2 = bVar.f2297a;
                    int i16 = i15 + 1;
                    c0038a.f2292a = iArr2[i15];
                    int i17 = i16 + 1;
                    int i18 = iArr2[i16];
                    if (i18 >= 0) {
                        c0038a.f2293b = this.e.get(i18);
                    } else {
                        c0038a.f2293b = null;
                    }
                    int[] iArr3 = bVar.f2297a;
                    int i19 = i17 + 1;
                    int i20 = iArr3[i17];
                    c0038a.f2294c = i20;
                    int i21 = i19 + 1;
                    int i22 = iArr3[i19];
                    c0038a.f2295d = i22;
                    int i23 = i21 + 1;
                    int i24 = iArr3[i21];
                    c0038a.e = i24;
                    int i25 = iArr3[i23];
                    c0038a.f2296f = i25;
                    aVar2.f2276c = i20;
                    aVar2.f2277d = i22;
                    aVar2.e = i24;
                    aVar2.f2278f = i25;
                    aVar2.w(c0038a);
                    i15 = i23 + 1;
                }
                aVar2.f2279g = bVar.f2298b;
                aVar2.f2280h = bVar.f2299c;
                aVar2.f2282j = bVar.f2300d;
                aVar2.f2284l = bVar.e;
                aVar2.f2281i = true;
                aVar2.f2285m = bVar.f2301f;
                aVar2.f2286n = bVar.f2302g;
                aVar2.f2287o = bVar.f2303h;
                aVar2.f2288p = bVar.f2304i;
                aVar2.f2289q = bVar.f2305j;
                aVar2.f2290r = bVar.f2306k;
                aVar2.f2291s = bVar.f2307l;
                aVar2.x(1);
                this.f2361f.add(aVar2);
                int i26 = aVar2.f2284l;
                if (i26 >= 0) {
                    synchronized (this) {
                        if (this.f2363h == null) {
                            this.f2363h = new ArrayList<>();
                        }
                        int size = this.f2363h.size();
                        if (i26 < size) {
                            this.f2363h.set(i26, aVar2);
                        } else {
                            while (size < i26) {
                                this.f2363h.add(null);
                                if (this.f2364i == null) {
                                    this.f2364i = new ArrayList<>();
                                }
                                this.f2364i.add(Integer.valueOf(size));
                                size++;
                            }
                            this.f2363h.add(aVar2);
                        }
                    }
                }
                i14++;
            }
        } else {
            this.f2361f = null;
        }
        int i27 = iVar.f2393d;
        if (i27 >= 0) {
            this.f2370o = this.e.get(i27);
        }
        this.f2359c = iVar.e;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z5;
        m.d valueAt;
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.f2382a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            Context context2 = this.f2367l.f2353b;
            try {
                d.f<String, Class<?>> fVar = m.d.O;
                Class<?> cls = fVar.get(attributeValue);
                if (cls == null) {
                    cls = context2.getClassLoader().loadClass(attributeValue);
                    fVar.put(attributeValue, cls);
                }
                z5 = m.d.class.isAssignableFrom(cls);
            } catch (ClassNotFoundException unused) {
                z5 = false;
            }
            if (z5) {
                int id = view != null ? view.getId() : 0;
                if (id == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                m.d c02 = resourceId != -1 ? c0(resourceId) : null;
                if (c02 == null && string != null) {
                    int size = this.f2360d.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            valueAt = this.f2360d.get(size);
                            if (valueAt != null && string.equals(valueAt.f2331y)) {
                                break;
                            }
                            size--;
                        } else {
                            SparseArray<m.d> sparseArray = this.e;
                            if (sparseArray != null) {
                                for (int size2 = sparseArray.size() - 1; size2 >= 0; size2--) {
                                    valueAt = this.e.valueAt(size2);
                                    if (valueAt == null || !string.equals(valueAt.f2331y)) {
                                    }
                                }
                            }
                            c02 = null;
                        }
                    }
                    c02 = valueAt;
                }
                if (c02 == null && id != -1) {
                    c02 = c0(id);
                }
                if (c02 == null) {
                    c02 = this.f2368m.i(context, attributeValue, null);
                    c02.f2318l = true;
                    if (resourceId == 0) {
                        resourceId = id;
                    }
                    c02.f2329w = resourceId;
                    c02.f2330x = id;
                    c02.f2331y = string;
                    c02.f2319m = true;
                    c02.f2323q = this;
                    m.f fVar2 = this.f2367l;
                    c02.f2324r = fVar2;
                    Context context3 = fVar2.f2353b;
                    c02.E = true;
                    if ((fVar2 != null ? fVar2.f2352a : null) != null) {
                        c02.E = true;
                    }
                    x(c02, true);
                } else if (!c02.f2319m) {
                    c02.f2319m = true;
                    m.f fVar3 = this.f2367l;
                    c02.f2324r = fVar3;
                    if (!c02.C) {
                        Context context4 = fVar3.f2353b;
                        c02.E = true;
                        if ((fVar3 != null ? fVar3.f2352a : null) != null) {
                            c02.E = true;
                        }
                    }
                } else {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                }
                m.d dVar = c02;
                int i6 = this.f2366k;
                if (i6 < 1 && dVar.f2318l) {
                    h0(dVar, 1, 0, 0, false);
                } else {
                    h0(dVar, i6, 0, 0, false);
                }
                throw new IllegalStateException(c.b.b("Fragment ", attributeValue, " did not create a view."));
            }
            return null;
        }
        return null;
    }

    public final i p0() {
        int size;
        m.b[] bVarArr;
        int[] iArr;
        int size2;
        Bundle bundle;
        int i6;
        SparseArray<m.d> sparseArray = this.e;
        if (sparseArray == null) {
            size = 0;
        } else {
            size = sparseArray.size();
        }
        int i7 = 0;
        while (true) {
            bVarArr = null;
            if (i7 >= size) {
                break;
            }
            m.d valueAt = this.e.valueAt(i7);
            if (valueAt != null) {
                if (valueAt.e() != null) {
                    d.b bVar = valueAt.J;
                    if (bVar == null) {
                        i6 = 0;
                    } else {
                        i6 = bVar.f2336c;
                    }
                    View e6 = valueAt.e();
                    Animation animation = e6.getAnimation();
                    if (animation != null) {
                        animation.cancel();
                        e6.clearAnimation();
                    }
                    valueAt.c().f2334a = null;
                    h0(valueAt, i6, 0, 0, false);
                } else if (valueAt.f() != null) {
                    valueAt.f().end();
                }
            }
            i7++;
        }
        Z();
        this.f2371p = true;
        this.f2379x = null;
        SparseArray<m.d> sparseArray2 = this.e;
        if (sparseArray2 == null || sparseArray2.size() <= 0) {
            return null;
        }
        int size3 = this.e.size();
        j[] jVarArr = new j[size3];
        boolean z5 = false;
        for (int i8 = 0; i8 < size3; i8++) {
            m.d valueAt2 = this.e.valueAt(i8);
            if (valueAt2 != null) {
                if (valueAt2.f2311d >= 0) {
                    j jVar = new j(valueAt2);
                    jVarArr[i8] = jVar;
                    if (valueAt2.f2308a > 0 && jVar.f2403k == null) {
                        if (this.f2378w == null) {
                            this.f2378w = new Bundle();
                        }
                        valueAt2.z(this.f2378w);
                        O(false);
                        if (!this.f2378w.isEmpty()) {
                            bundle = this.f2378w;
                            this.f2378w = null;
                        } else {
                            bundle = null;
                        }
                        if (valueAt2.f2310c != null) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putSparseParcelableArray("android:view_state", valueAt2.f2310c);
                        }
                        if (!valueAt2.I) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putBoolean("android:user_visible_hint", valueAt2.I);
                        }
                        jVar.f2403k = bundle;
                        m.d dVar = valueAt2.f2313g;
                        if (dVar != null) {
                            if (dVar.f2311d >= 0) {
                                if (bundle == null) {
                                    jVar.f2403k = new Bundle();
                                }
                                Bundle bundle2 = jVar.f2403k;
                                m.d dVar2 = valueAt2.f2313g;
                                int i9 = dVar2.f2311d;
                                if (i9 >= 0) {
                                    bundle2.putInt("android:target_state", i9);
                                    int i10 = valueAt2.f2315i;
                                    if (i10 != 0) {
                                        jVar.f2403k.putInt("android:target_req_state", i10);
                                    }
                                } else {
                                    v0(new IllegalStateException("Fragment " + dVar2 + " is not currently in the FragmentManager"));
                                    throw null;
                                }
                            } else {
                                v0(new IllegalStateException("Failure saving state: " + valueAt2 + " has target not in fragment manager: " + valueAt2.f2313g));
                                throw null;
                            }
                        }
                    } else {
                        jVar.f2403k = valueAt2.f2309b;
                    }
                    z5 = true;
                } else {
                    v0(new IllegalStateException("Failure saving state: active " + valueAt2 + " has cleared index: " + valueAt2.f2311d));
                    throw null;
                }
            }
        }
        if (!z5) {
            return null;
        }
        int size4 = this.f2360d.size();
        if (size4 > 0) {
            iArr = new int[size4];
            for (int i11 = 0; i11 < size4; i11++) {
                int i12 = this.f2360d.get(i11).f2311d;
                iArr[i11] = i12;
                if (i12 < 0) {
                    StringBuilder c6 = c.b.c("Failure saving state: active ");
                    c6.append(this.f2360d.get(i11));
                    c6.append(" has cleared index: ");
                    c6.append(iArr[i11]);
                    v0(new IllegalStateException(c6.toString()));
                    throw null;
                }
            }
        } else {
            iArr = null;
        }
        ArrayList<m.a> arrayList = this.f2361f;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            bVarArr = new m.b[size2];
            for (int i13 = 0; i13 < size2; i13++) {
                bVarArr[i13] = new m.b(this.f2361f.get(i13));
            }
        }
        i iVar = new i();
        iVar.f2390a = jVarArr;
        iVar.f2391b = iArr;
        iVar.f2392c = bVarArr;
        m.d dVar3 = this.f2370o;
        if (dVar3 != null) {
            iVar.f2393d = dVar3.f2311d;
        }
        iVar.e = this.f2359c;
        q0();
        return iVar;
    }

    public final void q0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        h hVar;
        int i6;
        if (this.e != null) {
            arrayList = null;
            arrayList2 = null;
            arrayList3 = null;
            for (int i7 = 0; i7 < this.e.size(); i7++) {
                m.d valueAt = this.e.valueAt(i7);
                if (valueAt != null) {
                    if (valueAt.B) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(valueAt);
                        m.d dVar = valueAt.f2313g;
                        if (dVar != null) {
                            i6 = dVar.f2311d;
                        } else {
                            i6 = -1;
                        }
                        valueAt.f2314h = i6;
                    }
                    g gVar = valueAt.f2325s;
                    if (gVar != null) {
                        gVar.q0();
                        hVar = valueAt.f2325s.f2379x;
                    } else {
                        hVar = valueAt.f2326t;
                    }
                    if (arrayList2 == null && hVar != null) {
                        arrayList2 = new ArrayList(this.e.size());
                        for (int i8 = 0; i8 < i7; i8++) {
                            arrayList2.add(null);
                        }
                    }
                    if (arrayList2 != null) {
                        arrayList2.add(hVar);
                    }
                    if (arrayList3 == null && valueAt.f2327u != null) {
                        arrayList3 = new ArrayList(this.e.size());
                        for (int i9 = 0; i9 < i7; i9++) {
                            arrayList3.add(null);
                        }
                    }
                    if (arrayList3 != null) {
                        arrayList3.add(valueAt.f2327u);
                    }
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
            arrayList3 = null;
        }
        if (arrayList == null && arrayList2 == null && arrayList3 == null) {
            this.f2379x = null;
        } else {
            this.f2379x = new h(arrayList, arrayList2, arrayList3);
        }
    }

    public final void r0() {
        synchronized (this) {
            boolean z5 = false;
            ArrayList<d> arrayList = this.f2357a;
            if (arrayList != null && arrayList.size() == 1) {
                z5 = true;
            }
            if (z5) {
                this.f2367l.f2354c.removeCallbacks(this.f2380y);
                this.f2367l.f2354c.post(this.f2380y);
            }
        }
    }

    public final void s0(m.d dVar) {
        if (dVar != null && (this.e.get(dVar.f2311d) != dVar || (dVar.f2324r != null && dVar.f2323q != this))) {
            throw new IllegalArgumentException("Fragment " + dVar + " is not an active fragment of FragmentManager " + this);
        }
        this.f2370o = dVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        m.d dVar = this.f2369n;
        if (dVar != null) {
            u1.a.k(dVar, sb);
        } else {
            u1.a.k(this.f2367l, sb);
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u0() {
        if (this.e == null) {
            return;
        }
        for (int i6 = 0; i6 < this.e.size(); i6++) {
            m.d valueAt = this.e.valueAt(i6);
            if (valueAt != null && valueAt.H) {
                if (this.f2358b) {
                    this.f2374s = true;
                } else {
                    valueAt.H = false;
                    h0(valueAt, this.f2366k, 0, 0, false);
                }
            }
        }
    }

    public final void v0(RuntimeException runtimeException) {
        PrintWriter printWriter = new PrintWriter(new k.a());
        m.f fVar = this.f2367l;
        try {
            if (fVar != null) {
                m.e.this.dump("  ", null, printWriter, new String[0]);
            } else {
                W("  ", null, printWriter, new String[0]);
            }
        } catch (Exception unused) {
        }
        throw runtimeException;
    }

    public final void w(d.d<m.d> dVar) {
        int i6;
        int i7;
        int i8 = this.f2366k;
        if (i8 < 1) {
            return;
        }
        int min = Math.min(i8, 3);
        int size = this.f2360d.size();
        for (int i9 = 0; i9 < size; i9++) {
            m.d dVar2 = this.f2360d.get(i9);
            if (dVar2.f2308a < min) {
                d.b bVar = dVar2.J;
                if (bVar == null) {
                    i6 = 0;
                } else {
                    i6 = bVar.f2337d;
                }
                if (bVar == null) {
                    i7 = 0;
                } else {
                    i7 = bVar.e;
                }
                h0(dVar2, min, i6, i7, false);
            }
        }
    }

    public final void x(m.d dVar, boolean z5) {
        e0(dVar);
        if (!dVar.A) {
            if (!this.f2360d.contains(dVar)) {
                synchronized (this.f2360d) {
                    this.f2360d.add(dVar);
                }
                dVar.f2316j = true;
                dVar.f2317k = false;
                dVar.K = false;
                if (z5) {
                    h0(dVar, this.f2366k, 0, 0, false);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Fragment already added: " + dVar);
        }
    }

    public final void y(m.d dVar) {
        if (dVar.A) {
            dVar.A = false;
            if (!dVar.f2316j) {
                if (!this.f2360d.contains(dVar)) {
                    synchronized (this.f2360d) {
                        this.f2360d.add(dVar);
                    }
                    dVar.f2316j = true;
                    return;
                }
                throw new IllegalStateException("Fragment already added: " + dVar);
            }
        }
    }

    public final void z() {
        SparseArray<m.d> sparseArray = this.e;
        if (sparseArray != null) {
            for (int size = sparseArray.size() - 1; size >= 0; size--) {
                if (this.e.valueAt(size) == null) {
                    SparseArray<m.d> sparseArray2 = this.e;
                    sparseArray2.delete(sparseArray2.keyAt(size));
                }
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        onCreateView(null, str, context, attributeSet);
        return null;
    }
}
