package n1;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class w3 extends j2<String> implements z3, RandomAccess {

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f3118b;

    static {
        new w3(10).f2887a = false;
    }

    public w3(int i6) {
        this(new ArrayList(i6));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i6, Object obj) {
        h();
        this.f3118b.add(i6, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // n1.j2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // n1.q3
    public final /* synthetic */ q3 c(int i6) {
        if (i6 >= size()) {
            ArrayList arrayList = new ArrayList(i6);
            arrayList.addAll(this.f3118b);
            return new w3(arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // n1.j2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.f3118b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // n1.z3
    public final List<?> d() {
        return Collections.unmodifiableList(this.f3118b);
    }

    @Override // n1.z3
    public final z3 e() {
        if (this.f2887a) {
            return new q5(this);
        }
        return this;
    }

    @Override // n1.z3
    public final void f(o2 o2Var) {
        h();
        this.f3118b.add(o2Var);
        ((AbstractList) this).modCount++;
    }

    @Override // n1.z3
    public final Object g(int i6) {
        return this.f3118b.get(i6);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        String j6;
        Object obj = this.f3118b.get(i6);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof o2) {
            o2 o2Var = (o2) obj;
            o2Var.getClass();
            Charset charset = l3.f2928a;
            if (o2Var.n() == 0) {
                j6 = "";
            } else {
                j6 = o2Var.j(charset);
            }
            if (o2Var.q()) {
                this.f3118b.set(i6, j6);
            }
            return j6;
        }
        byte[] bArr = (byte[]) obj;
        String str = new String(bArr, l3.f2928a);
        boolean z5 = false;
        if (w5.f3121a.s(bArr, 0, bArr.length) == 0) {
            z5 = true;
        }
        if (z5) {
            this.f3118b.set(i6, str);
        }
        return str;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i6) {
        h();
        Object remove = this.f3118b.remove(i6);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof o2) {
            o2 o2Var = (o2) remove;
            o2Var.getClass();
            Charset charset = l3.f2928a;
            if (o2Var.n() == 0) {
                return "";
            }
            return o2Var.j(charset);
        }
        return new String((byte[]) remove, l3.f2928a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        h();
        Object obj2 = this.f3118b.set(i6, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof o2) {
            o2 o2Var = (o2) obj2;
            o2Var.getClass();
            Charset charset = l3.f2928a;
            if (o2Var.n() == 0) {
                return "";
            }
            return o2Var.j(charset);
        }
        return new String((byte[]) obj2, l3.f2928a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3118b.size();
    }

    public w3(ArrayList<Object> arrayList) {
        this.f3118b = arrayList;
    }

    @Override // n1.j2, java.util.AbstractList, java.util.List
    public final boolean addAll(int i6, Collection<? extends String> collection) {
        h();
        if (collection instanceof z3) {
            collection = ((z3) collection).d();
        }
        boolean addAll = this.f3118b.addAll(i6, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }
}
