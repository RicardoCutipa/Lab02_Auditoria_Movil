package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;
import o.ix3;
/* loaded from: classes5.dex */
public abstract class a implements Iterator, ix3 {
    public State a = State.NotReady;
    public Object b;

    /* renamed from: kotlin.collections.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public /* synthetic */ class C0494a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.Done.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.Ready.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public abstract void a();

    public final void b() {
        this.a = State.Done;
    }

    public final void d(Object obj) {
        this.b = obj;
        this.a = State.Ready;
    }

    public final boolean e() {
        this.a = State.Failed;
        a();
        if (this.a == State.Ready) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        State state = this.a;
        if (state != State.Failed) {
            int i = C0494a.a[state.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return true;
                }
                return e();
            }
            return false;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // java.util.Iterator
    public Object next() {
        if (hasNext()) {
            this.a = State.NotReady;
            return this.b;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
