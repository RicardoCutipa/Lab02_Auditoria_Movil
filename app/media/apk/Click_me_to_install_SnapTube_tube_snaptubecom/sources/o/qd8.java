package o;

import com.google.protobuf.ByteString;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
/* loaded from: classes2.dex */
public class qd8 extends AbstractList implements q14, RandomAccess {
    private final q14 list;

    /* loaded from: classes2.dex */
    public class a implements ListIterator {
        ListIterator<String> iter;
        final /* synthetic */ int val$index;

        public a(int i) {
            this.val$index = i;
            this.iter = qd8.this.list.listIterator(i);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.iter.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.iter.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.iter.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.iter.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public String next() {
            return this.iter.next();
        }

        @Override // java.util.ListIterator
        public String previous() {
            return this.iter.previous();
        }

        @Override // java.util.ListIterator
        public void set(String str) {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Iterator {
        Iterator<String> iter;

        public b() {
            this.iter = qd8.this.list.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iter.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public String next() {
            return this.iter.next();
        }
    }

    public qd8(q14 q14Var) {
        this.list = q14Var;
    }

    @Override // o.q14
    public void add(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // o.q14
    public boolean addAllByteArray(Collection<byte[]> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // o.q14
    public boolean addAllByteString(Collection<? extends ByteString> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // o.q14
    public List<byte[]> asByteArrayList() {
        return Collections.unmodifiableList(this.list.asByteArrayList());
    }

    @Override // o.q14, o.x66
    public List<ByteString> asByteStringList() {
        return Collections.unmodifiableList(this.list.asByteStringList());
    }

    @Override // o.q14
    public byte[] getByteArray(int i) {
        return this.list.getByteArray(i);
    }

    @Override // o.q14
    public ByteString getByteString(int i) {
        return this.list.getByteString(i);
    }

    @Override // o.q14
    public Object getRaw(int i) {
        return this.list.getRaw(i);
    }

    @Override // o.q14
    public List<?> getUnderlyingElements() {
        return this.list.getUnderlyingElements();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i) {
        return new a(i);
    }

    @Override // o.q14
    public void mergeFrom(q14 q14Var) {
        throw new UnsupportedOperationException();
    }

    @Override // o.q14
    public void set(int i, ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.list.size();
    }

    @Override // o.q14
    public void add(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i) {
        return (String) this.list.get(i);
    }

    @Override // o.q14
    public void set(int i, byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @Override // o.q14
    public q14 getUnmodifiableView() {
        return this;
    }
}
