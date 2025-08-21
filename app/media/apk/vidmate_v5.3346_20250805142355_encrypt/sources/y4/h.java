package y4;

import c5.f;
import c5.h;
/* compiled from: MutablePropertyReference0.java */
/* loaded from: classes.dex */
public abstract class h extends i implements c5.f {
    public h() {
    }

    @Override // y4.b
    public c5.b computeReflected() {
        n.f4803a.getClass();
        return this;
    }

    @Override // c5.h
    public Object getDelegate() {
        return ((c5.f) getReflected()).getDelegate();
    }

    @Override // x4.a
    public Object invoke() {
        return get();
    }

    public h(Object obj) {
        super(obj);
    }

    @Override // c5.h
    public h.a getGetter() {
        return ((c5.f) getReflected()).mo4getGetter();
    }

    @Override // c5.f
    public f.a getSetter() {
        return ((c5.f) getReflected()).mo5getSetter();
    }

    public h(Object obj, Class cls, String str, String str2, int i6) {
        super(obj, cls, str, str2, i6);
    }
}
