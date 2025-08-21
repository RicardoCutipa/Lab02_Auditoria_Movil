package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import o.dx3;
import o.nx3;
import o.ox3;
import o.rx3;
import o.sx3;
import o.ve6;
/* loaded from: classes5.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements ox3 {
    public MutablePropertyReference0() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public dx3 computeReflected() {
        return ve6.f(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // o.sx3
    @SinceKotlin(version = "1.1")
    public Object getDelegate() {
        return ((ox3) getReflected()).getDelegate();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ rx3.a getGetter() {
        getGetter();
        return null;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public /* bridge */ /* synthetic */ nx3 getSetter() {
        getSetter();
        return null;
    }

    @Override // o.tu2
    public Object invoke() {
        return get();
    }

    public abstract /* synthetic */ void set(Object obj);

    @SinceKotlin(version = "1.1")
    public MutablePropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public sx3.a getGetter() {
        ((ox3) getReflected()).getGetter();
        return null;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public ox3.a getSetter() {
        ((ox3) getReflected()).getSetter();
        return null;
    }

    @SinceKotlin(version = "1.4")
    public MutablePropertyReference0(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
