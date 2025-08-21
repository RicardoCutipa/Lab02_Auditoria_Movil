package h4;

import c4.e;
import com.google.firebase.crashlytics.internal.proto.CodedOutputStream;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
/* compiled from: SpscLinkedArrayQueue.java */
/* loaded from: classes.dex */
public final class b<T> implements e<T> {

    /* renamed from: i  reason: collision with root package name */
    public static final int f1836i = Integer.getInteger("jctools.spsc.max.lookahead.step", (int) CodedOutputStream.DEFAULT_BUFFER_SIZE).intValue();

    /* renamed from: j  reason: collision with root package name */
    public static final Object f1837j = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final AtomicLong f1838a;

    /* renamed from: b  reason: collision with root package name */
    public int f1839b;

    /* renamed from: c  reason: collision with root package name */
    public long f1840c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1841d;
    public AtomicReferenceArray<Object> e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1842f;

    /* renamed from: g  reason: collision with root package name */
    public AtomicReferenceArray<Object> f1843g;

    /* renamed from: h  reason: collision with root package name */
    public final AtomicLong f1844h;

    public b(int i6) {
        AtomicLong atomicLong = new AtomicLong();
        this.f1838a = atomicLong;
        this.f1844h = new AtomicLong();
        int numberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i6) - 1));
        int i7 = numberOfLeadingZeros - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(numberOfLeadingZeros + 1);
        this.e = atomicReferenceArray;
        this.f1841d = i7;
        this.f1839b = Math.min(numberOfLeadingZeros / 4, f1836i);
        this.f1843g = atomicReferenceArray;
        this.f1842f = i7;
        this.f1840c = i7 - 1;
        atomicLong.lazySet(0L);
    }

    @Override // c4.f
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // c4.f
    public final boolean isEmpty() {
        if (this.f1838a.get() == this.f1844h.get()) {
            return true;
        }
        return false;
    }

    @Override // c4.f
    public final boolean offer(T t6) {
        if (t6 != null) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.e;
            long j6 = this.f1838a.get();
            int i6 = this.f1841d;
            int i7 = ((int) j6) & i6;
            if (j6 < this.f1840c) {
                atomicReferenceArray.lazySet(i7, t6);
                this.f1838a.lazySet(j6 + 1);
                return true;
            }
            long j7 = this.f1839b + j6;
            if (atomicReferenceArray.get(((int) j7) & i6) == null) {
                this.f1840c = j7 - 1;
                atomicReferenceArray.lazySet(i7, t6);
                this.f1838a.lazySet(j6 + 1);
                return true;
            }
            long j8 = j6 + 1;
            if (atomicReferenceArray.get(((int) j8) & i6) == null) {
                atomicReferenceArray.lazySet(i7, t6);
                this.f1838a.lazySet(j8);
                return true;
            }
            AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
            this.e = atomicReferenceArray2;
            this.f1840c = (i6 + j6) - 1;
            atomicReferenceArray2.lazySet(i7, t6);
            atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i7, f1837j);
            this.f1838a.lazySet(j8);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // c4.e, c4.f
    public final T poll() {
        boolean z5;
        AtomicReferenceArray<Object> atomicReferenceArray = this.f1843g;
        long j6 = this.f1844h.get();
        int i6 = this.f1842f;
        int i7 = ((int) j6) & i6;
        T t6 = (T) atomicReferenceArray.get(i7);
        if (t6 == f1837j) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (t6 != null && !z5) {
            atomicReferenceArray.lazySet(i7, null);
            this.f1844h.lazySet(j6 + 1);
            return t6;
        } else if (!z5) {
            return null;
        } else {
            int i8 = i6 + 1;
            AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i8);
            atomicReferenceArray.lazySet(i8, null);
            this.f1843g = atomicReferenceArray2;
            T t7 = (T) atomicReferenceArray2.get(i7);
            if (t7 != null) {
                atomicReferenceArray2.lazySet(i7, null);
                this.f1844h.lazySet(j6 + 1);
            }
            return t7;
        }
    }
}
