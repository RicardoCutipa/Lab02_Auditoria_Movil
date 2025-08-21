package o0;

import java.util.Set;
/* compiled from: TransportFactoryImpl.java */
/* loaded from: classes.dex */
public final class k implements l0.g {

    /* renamed from: a  reason: collision with root package name */
    public final Set<l0.b> f3276a;

    /* renamed from: b  reason: collision with root package name */
    public final j f3277b;

    /* renamed from: c  reason: collision with root package name */
    public final m f3278c;

    public k(Set set, c cVar, m mVar) {
        this.f3276a = set;
        this.f3277b = cVar;
        this.f3278c = mVar;
    }

    @Override // l0.g
    public final l0.f a(String str, l0.b bVar, l0.e eVar) {
        if (this.f3276a.contains(bVar)) {
            return new l(this.f3277b, str, bVar, eVar, this.f3278c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.f3276a));
    }
}
