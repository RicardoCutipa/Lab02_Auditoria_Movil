package d5;

import e5.c;
import java.util.Iterator;
/* compiled from: Iterables.kt */
/* loaded from: classes.dex */
public final class b implements Iterable<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f1162a;

    public b(c cVar) {
        this.f1162a = cVar;
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        return this.f1162a.iterator();
    }
}
