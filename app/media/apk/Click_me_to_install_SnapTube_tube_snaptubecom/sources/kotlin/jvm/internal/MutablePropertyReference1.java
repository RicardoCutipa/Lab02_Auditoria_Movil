package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import o.dx3;
import o.nx3;
import o.px3;
import o.rx3;
import o.tx3;
import o.ve6;
/* loaded from: classes5.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements px3 {
    public MutablePropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public dx3 computeReflected() {
        return ve6.g(this);
    }

    public abstract /* synthetic */ Object get(Object obj);

    @Override // o.tx3
    @SinceKotlin(version = "1.1")
    public Object getDelegate(Object obj) {
        return ((px3) getReflected()).getDelegate(obj);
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

    @Override // o.vu2
    public Object invoke(Object obj) {
        return get(obj);
    }

    public abstract /* synthetic */ void set(Object obj, Object obj2);

    @SinceKotlin(version = "1.1")
    public MutablePropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public tx3.a getGetter() {
        ((px3) getReflected()).getGetter();
        return null;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public px3.a getSetter() {
        ((px3) getReflected()).getSetter();
        return null;
    }

    @SinceKotlin(version = "1.4")
    public MutablePropertyReference1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
