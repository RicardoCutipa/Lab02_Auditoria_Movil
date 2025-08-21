package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import o.dx3;
import o.rx3;
import o.sx3;
import o.ve6;
/* loaded from: classes5.dex */
public abstract class PropertyReference0 extends PropertyReference implements sx3 {
    public PropertyReference0() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public dx3 computeReflected() {
        return ve6.h(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // o.sx3
    @SinceKotlin(version = "1.1")
    public Object getDelegate() {
        return ((sx3) getReflected()).getDelegate();
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ rx3.a getGetter() {
        getGetter();
        return null;
    }

    @Override // o.tu2
    public Object invoke() {
        return get();
    }

    @SinceKotlin(version = "1.1")
    public PropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public sx3.a getGetter() {
        ((sx3) getReflected()).getGetter();
        return null;
    }

    @SinceKotlin(version = "1.4")
    public PropertyReference0(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
