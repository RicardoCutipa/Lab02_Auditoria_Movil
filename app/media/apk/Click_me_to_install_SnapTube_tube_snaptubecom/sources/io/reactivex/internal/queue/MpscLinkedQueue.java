package io.reactivex.internal.queue;

import java.util.concurrent.atomic.AtomicReference;
import o.jb7;
/* loaded from: classes5.dex */
public final class MpscLinkedQueue implements jb7 {
    public final AtomicReference a = new AtomicReference();
    public final AtomicReference b = new AtomicReference();

    /* loaded from: classes5.dex */
    public static final class LinkedQueueNode<E> extends AtomicReference<LinkedQueueNode<E>> {
        private static final long serialVersionUID = 2404266111789071508L;
        private E value;

        public LinkedQueueNode() {
        }

        public E getAndNullValue() {
            E lpValue = lpValue();
            spValue(null);
            return lpValue;
        }

        public E lpValue() {
            return this.value;
        }

        public LinkedQueueNode<E> lvNext() {
            return get();
        }

        public void soNext(LinkedQueueNode<E> linkedQueueNode) {
            lazySet(linkedQueueNode);
        }

        public void spValue(E e) {
            this.value = e;
        }

        public LinkedQueueNode(E e) {
            spValue(e);
        }
    }

    public MpscLinkedQueue() {
        LinkedQueueNode linkedQueueNode = new LinkedQueueNode();
        d(linkedQueueNode);
        e(linkedQueueNode);
    }

    public LinkedQueueNode a() {
        return (LinkedQueueNode) this.b.get();
    }

    public LinkedQueueNode b() {
        return (LinkedQueueNode) this.b.get();
    }

    public LinkedQueueNode c() {
        return (LinkedQueueNode) this.a.get();
    }

    @Override // o.ob7
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    public void d(LinkedQueueNode linkedQueueNode) {
        this.b.lazySet(linkedQueueNode);
    }

    public LinkedQueueNode e(LinkedQueueNode linkedQueueNode) {
        return (LinkedQueueNode) this.a.getAndSet(linkedQueueNode);
    }

    @Override // o.ob7
    public boolean isEmpty() {
        if (b() == c()) {
            return true;
        }
        return false;
    }

    @Override // o.ob7
    public boolean offer(Object obj) {
        if (obj != null) {
            LinkedQueueNode linkedQueueNode = new LinkedQueueNode(obj);
            e(linkedQueueNode).soNext(linkedQueueNode);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // o.jb7, o.ob7
    public Object poll() {
        LinkedQueueNode lvNext;
        LinkedQueueNode a = a();
        LinkedQueueNode lvNext2 = a.lvNext();
        if (lvNext2 != null) {
            Object andNullValue = lvNext2.getAndNullValue();
            d(lvNext2);
            return andNullValue;
        } else if (a != c()) {
            do {
                lvNext = a.lvNext();
            } while (lvNext == null);
            Object andNullValue2 = lvNext.getAndNullValue();
            d(lvNext);
            return andNullValue2;
        } else {
            return null;
        }
    }
}
