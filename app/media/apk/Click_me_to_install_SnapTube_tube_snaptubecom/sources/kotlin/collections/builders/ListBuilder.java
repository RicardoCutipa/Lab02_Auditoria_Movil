package kotlin.collections.builders;

import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.player_guide.f;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.a1;
import o.cr3;
import o.ix3;
import o.lx3;
import o.m34;
import o.nf1;
import o.ut;
import o.uu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0015\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0000\u0018\u0000 ,*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\u00060\u0006j\u0002`\u0007:\u0002,(BO\b\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0012B\t\b\u0016¢\u0006\u0004\b\u0011\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u0013J\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0015J\u0017\u0010 \u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\u0015J\u001b\u0010#\u001a\u00020\r2\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030!H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\n2\u0006\u0010'\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010)J-\u0010,\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\n2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*2\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00028\u00002\u0006\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\u00020\u00192\u0006\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\b2\u0010&J5\u0010\u001d\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*2\u0006\u00103\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u00104J\u0013\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000!¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\rH\u0016¢\u0006\u0004\b7\u00108J\u0018\u0010:\u001a\u00028\u00002\u0006\u00109\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b:\u0010/J \u0010;\u001a\u00028\u00002\u0006\u00109\u001a\u00020\n2\u0006\u0010'\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\n2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\n2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0004\b?\u0010>J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000@H\u0096\u0002¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000CH\u0016¢\u0006\u0004\bD\u0010EJ\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000C2\u0006\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\bD\u0010FJ\u0017\u0010G\u001a\u00020\r2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0004\bG\u0010HJ\u001f\u0010G\u001a\u00020\u00192\u0006\u00109\u001a\u00020\n2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0004\bG\u0010)J\u001d\u0010I\u001a\u00020\r2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0016¢\u0006\u0004\bI\u0010JJ%\u0010I\u001a\u00020\r2\u0006\u00109\u001a\u00020\n2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0016¢\u0006\u0004\bI\u0010KJ\u000f\u0010L\u001a\u00020\u0019H\u0016¢\u0006\u0004\bL\u0010\u0013J\u0017\u0010M\u001a\u00028\u00002\u0006\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\bM\u0010/J\u0017\u0010N\u001a\u00020\r2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0004\bN\u0010HJ\u001d\u0010O\u001a\u00020\r2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0016¢\u0006\u0004\bO\u0010JJ\u001d\u0010P\u001a\u00020\r2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0016¢\u0006\u0004\bP\u0010JJ%\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010Q\u001a\u00020\n2\u0006\u0010R\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010TJ)\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00010\b\"\u0004\b\u0001\u0010U2\f\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\bH\u0016¢\u0006\u0004\bW\u0010YJ\u001a\u0010Z\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\bZ\u0010HJ\u000f\u0010[\u001a\u00020\nH\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\b^\u0010_R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010`R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010aR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010aR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010bR\u001c\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010cR\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010cR\u0014\u0010e\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u00108R\u0014\u0010g\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010\\¨\u0006h"}, d2 = {"Lkotlin/collections/builders/ListBuilder;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lo/a1;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "array", "", "offset", "length", "", "isReadOnly", "backing", "root", "<init>", "([Ljava/lang/Object;IIZLkotlin/collections/builders/ListBuilder;Lkotlin/collections/builders/ListBuilder;)V", "()V", "initialCapacity", "(I)V", "", "writeReplace", "()Ljava/lang/Object;", "Lo/dd8;", CampaignEx.JSON_KEY_AD_K, "d", "e", "n", h.a, "minCapacity", "g", "", "other", f.c, "(Ljava/util/List;)Z", "i", "(II)V", "element", "b", "(ILjava/lang/Object;)V", "", "elements", "a", "(ILjava/util/Collection;I)V", "l", "(I)Ljava/lang/Object;", "rangeOffset", "rangeLength", "m", "retain", "(IILjava/util/Collection;Z)I", "build", "()Ljava/util/List;", "isEmpty", "()Z", "index", QuickDownloadConfigProvider.METHOD_GET, "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "add", "(Ljava/lang/Object;)Z", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "clear", "removeAt", "remove", "removeAll", "retainAll", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "T", "destination", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "[Ljava/lang/Object;", "I", "Z", "Lkotlin/collections/builders/ListBuilder;", "j", "isEffectivelyReadOnly", "getSize", Format.Fields.SIZE, "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,487:1\n1#2:488\n*E\n"})
/* loaded from: classes5.dex */
public final class ListBuilder<E> extends a1 implements List<E>, RandomAccess, Serializable, lx3 {
    public static final a a = new a(null);
    public static final ListBuilder b;
    @NotNull
    private E[] array;
    @Nullable
    private final ListBuilder<E> backing;
    private boolean isReadOnly;
    private int length;
    private int offset;
    @Nullable
    private final ListBuilder<E> root;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements ListIterator, ix3 {
        public final ListBuilder a;
        public int b;
        public int c;
        public int d;

        public b(ListBuilder listBuilder, int i) {
            cr3.f(listBuilder, "list");
            this.a = listBuilder;
            this.b = i;
            this.c = -1;
            this.d = ((AbstractList) listBuilder).modCount;
        }

        public final void a() {
            if (((AbstractList) this.a).modCount == this.d) {
                return;
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            a();
            ListBuilder listBuilder = this.a;
            int i = this.b;
            this.b = i + 1;
            listBuilder.add(i, obj);
            this.c = -1;
            this.d = ((AbstractList) this.a).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            if (this.b < this.a.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (this.b > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            a();
            if (this.b < this.a.length) {
                int i = this.b;
                this.b = i + 1;
                this.c = i;
                return this.a.array[this.a.offset + this.c];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.b;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            a();
            int i = this.b;
            if (i > 0) {
                int i2 = i - 1;
                this.b = i2;
                this.c = i2;
                return this.a.array[this.a.offset + this.c];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            a();
            int i = this.c;
            if (i != -1) {
                this.a.remove(i);
                this.b = this.c;
                this.c = -1;
                this.d = ((AbstractList) this.a).modCount;
                return;
            }
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            a();
            int i = this.c;
            if (i != -1) {
                this.a.set(i, obj);
                return;
            }
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
        }
    }

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.isReadOnly = true;
        b = listBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ListBuilder(Object[] objArr, int i, int i2, boolean z, ListBuilder listBuilder, ListBuilder listBuilder2) {
        this.array = objArr;
        this.offset = i;
        this.length = i2;
        this.isReadOnly = z;
        this.backing = listBuilder;
        this.root = listBuilder2;
        if (listBuilder != null) {
            ((AbstractList) this).modCount = ((AbstractList) listBuilder).modCount;
        }
    }

    private final void d() {
        ListBuilder<E> listBuilder = this.root;
        if (listBuilder != null && ((AbstractList) listBuilder).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    private final Object writeReplace() {
        if (j()) {
            return new SerializedCollection(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    public final void a(int i, Collection collection, int i2) {
        k();
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            listBuilder.a(i, collection, i2);
            this.array = this.backing.array;
            this.length += i2;
            return;
        }
        i(i, i2);
        Iterator<E> it2 = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.array[i + i3] = it2.next();
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        e();
        d();
        b(this.offset + this.length, e);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<? extends E> collection) {
        cr3.f(collection, "elements");
        e();
        d();
        int size = collection.size();
        a(this.offset + this.length, collection, size);
        return size > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i, Object obj) {
        k();
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            listBuilder.b(i, obj);
            this.array = this.backing.array;
            this.length++;
            return;
        }
        i(i, 1);
        this.array[i] = obj;
    }

    @NotNull
    public final List<E> build() {
        if (this.backing == null) {
            e();
            this.isReadOnly = true;
            if (this.length > 0) {
                return this;
            }
            return b;
        }
        throw new IllegalStateException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        e();
        d();
        m(this.offset, this.length);
    }

    public final void e() {
        if (!j()) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(@Nullable Object obj) {
        d();
        if (obj != this && (!(obj instanceof List) || !f((List) obj))) {
            return false;
        }
        return true;
    }

    public final boolean f(List list) {
        boolean h;
        h = m34.h(this.array, this.offset, this.length, list);
        return h;
    }

    public final void g(int i) {
        if (i >= 0) {
            E[] eArr = this.array;
            if (i > eArr.length) {
                this.array = (E[]) m34.e(this.array, kotlin.collections.b.Companion.e(eArr.length, i));
                return;
            }
            return;
        }
        throw new OutOfMemoryError();
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        d();
        kotlin.collections.b.Companion.b(i, this.length);
        return this.array[this.offset + i];
    }

    @Override // o.a1
    public int getSize() {
        d();
        return this.length;
    }

    public final void h(int i) {
        g(this.length + i);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i;
        d();
        i = m34.i(this.array, this.offset, this.length);
        return i;
    }

    public final void i(int i, int i2) {
        h(i2);
        E[] eArr = this.array;
        ut.e(eArr, eArr, i + i2, i, this.offset + this.length);
        this.length += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        d();
        for (int i = 0; i < this.length; i++) {
            if (cr3.a(this.array[this.offset + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        d();
        if (this.length == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    public final boolean j() {
        ListBuilder<E> listBuilder;
        if (!this.isReadOnly && ((listBuilder = this.root) == null || !listBuilder.isReadOnly)) {
            return false;
        }
        return true;
    }

    public final void k() {
        ((AbstractList) this).modCount++;
    }

    public final Object l(int i) {
        k();
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            this.length--;
            return listBuilder.l(i);
        }
        E[] eArr = this.array;
        E e = eArr[i];
        ut.e(eArr, eArr, i, i + 1, this.offset + this.length);
        m34.f(this.array, (this.offset + this.length) - 1);
        this.length--;
        return e;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        d();
        for (int i = this.length - 1; i >= 0; i--) {
            if (cr3.a(this.array[this.offset + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    public final void m(int i, int i2) {
        if (i2 > 0) {
            k();
        }
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            listBuilder.m(i, i2);
        } else {
            E[] eArr = this.array;
            ut.e(eArr, eArr, i, i + i2, this.length);
            E[] eArr2 = this.array;
            int i3 = this.length;
            m34.g(eArr2, i3 - i2, i3);
        }
        this.length -= i2;
    }

    public final int n(int i, int i2, Collection collection, boolean z) {
        int i3;
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            i3 = listBuilder.n(i, i2, collection, z);
        } else {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i2) {
                int i6 = i + i4;
                if (collection.contains(this.array[i6]) == z) {
                    E[] eArr = this.array;
                    i4++;
                    eArr[i5 + i] = eArr[i6];
                    i5++;
                } else {
                    i4++;
                }
            }
            int i7 = i2 - i5;
            E[] eArr2 = this.array;
            ut.e(eArr2, eArr2, i + i5, i2 + i, this.length);
            E[] eArr3 = this.array;
            int i8 = this.length;
            m34.g(eArr3, i8 - i7, i8);
            i3 = i7;
        }
        if (i3 > 0) {
            k();
        }
        this.length -= i3;
        return i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        e();
        d();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            remove(indexOf);
        }
        if (indexOf >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<? extends Object> collection) {
        cr3.f(collection, "elements");
        e();
        d();
        if (n(this.offset, this.length, collection, false) <= 0) {
            return false;
        }
        return true;
    }

    @Override // o.a1
    public E removeAt(int i) {
        e();
        d();
        kotlin.collections.b.Companion.b(i, this.length);
        return (E) l(this.offset + i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@NotNull Collection<? extends Object> collection) {
        cr3.f(collection, "elements");
        e();
        d();
        if (n(this.offset, this.length, collection, true) > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        e();
        d();
        kotlin.collections.b.Companion.b(i, this.length);
        E[] eArr = this.array;
        int i2 = this.offset;
        E e2 = eArr[i2 + i];
        eArr[i2 + i] = e;
        return e2;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public List<E> subList(int i, int i2) {
        ListBuilder<E> listBuilder;
        kotlin.collections.b.Companion.d(i, i2, this.length);
        E[] eArr = this.array;
        int i3 = this.offset + i;
        int i4 = i2 - i;
        boolean z = this.isReadOnly;
        ListBuilder<E> listBuilder2 = this.root;
        if (listBuilder2 == null) {
            listBuilder = this;
        } else {
            listBuilder = listBuilder2;
        }
        return new ListBuilder(eArr, i3, i4, z, this, listBuilder);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        cr3.f(tArr, "destination");
        d();
        int length = tArr.length;
        int i = this.length;
        if (length < i) {
            E[] eArr = this.array;
            int i2 = this.offset;
            T[] tArr2 = (T[]) Arrays.copyOfRange(eArr, i2, i + i2, tArr.getClass());
            cr3.e(tArr2, "copyOfRange(...)");
            return tArr2;
        }
        E[] eArr2 = this.array;
        int i3 = this.offset;
        ut.e(eArr2, tArr, 0, i3, i + i3);
        return (T[]) uu0.e(this.length, tArr);
    }

    @Override // java.util.AbstractCollection
    @NotNull
    public String toString() {
        String j;
        d();
        j = m34.j(this.array, this.offset, this.length, this);
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator(int i) {
        d();
        kotlin.collections.b.Companion.c(i, this.length);
        return new b(this, i);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        e();
        d();
        kotlin.collections.b.Companion.c(i, this.length);
        b(this.offset + i, e);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, @NotNull Collection<? extends E> collection) {
        cr3.f(collection, "elements");
        e();
        d();
        kotlin.collections.b.Companion.c(i, this.length);
        int size = collection.size();
        a(this.offset + i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        d();
        E[] eArr = this.array;
        int i = this.offset;
        return ut.i(eArr, i, this.length + i);
    }

    public ListBuilder() {
        this(10);
    }

    public ListBuilder(int i) {
        this(m34.d(i), 0, 0, false, null, null);
    }
}
