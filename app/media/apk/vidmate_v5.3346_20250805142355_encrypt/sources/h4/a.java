package h4;

import c4.e;
import com.google.firebase.crashlytics.internal.proto.CodedOutputStream;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
/* compiled from: SpscArrayQueue.java */
/* loaded from: classes.dex */
public final class a<E> extends AtomicReferenceArray<E> implements e<E> {

    /* renamed from: f  reason: collision with root package name */
    public static final Integer f1831f = Integer.getInteger("jctools.spsc.max.lookahead.step", (int) CodedOutputStream.DEFAULT_BUFFER_SIZE);

    /* renamed from: a  reason: collision with root package name */
    public final int f1832a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicLong f1833b;

    /* renamed from: c  reason: collision with root package name */
    public long f1834c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicLong f1835d;
    public final int e;

    public a(int i6) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i6 - 1)));
        this.f1832a = length() - 1;
        this.f1833b = new AtomicLong();
        this.f1835d = new AtomicLong();
        this.e = Math.min(i6 / 4, f1831f.intValue());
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
        if (this.f1833b.get() == this.f1835d.get()) {
            return true;
        }
        return false;
    }

    @Override // c4.f
    public final boolean offer(E e) {
        if (e != null) {
            int i6 = this.f1832a;
            long j6 = this.f1833b.get();
            int i7 = ((int) j6) & i6;
            if (j6 >= this.f1834c) {
                long j7 = this.e + j6;
                if (get(i6 & ((int) j7)) == null) {
                    this.f1834c = j7;
                } else if (get(i7) != null) {
                    return false;
                }
            }
            lazySet(i7, e);
            this.f1833b.lazySet(j6 + 1);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // c4.e, c4.f
    public final E poll() {
        long j6 = this.f1835d.get();
        int i6 = ((int) j6) & this.f1832a;
        E e = get(i6);
        if (e == null) {
            return null;
        }
        this.f1835d.lazySet(j6 + 1);
        lazySet(i6, null);
        return e;
    }
}
