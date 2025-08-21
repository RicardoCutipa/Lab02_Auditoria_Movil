package b5;

import java.util.NoSuchElementException;
import r4.j;
/* compiled from: ProgressionIterators.kt */
/* loaded from: classes.dex */
public final class b extends j {

    /* renamed from: a  reason: collision with root package name */
    public final int f336a;

    /* renamed from: b  reason: collision with root package name */
    public final int f337b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f338c;

    /* renamed from: d  reason: collision with root package name */
    public int f339d;

    public b(int i6, int i7, int i8) {
        this.f336a = i8;
        this.f337b = i7;
        boolean z5 = true;
        if (i8 <= 0 ? i6 < i7 : i6 > i7) {
            z5 = false;
        }
        this.f338c = z5;
        this.f339d = z5 ? i6 : i7;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f338c;
    }

    @Override // r4.j
    public final int nextInt() {
        int i6 = this.f339d;
        if (i6 == this.f337b) {
            if (this.f338c) {
                this.f338c = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.f339d = this.f336a + i6;
        }
        return i6;
    }
}
