package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import o.dx3;
import o.rx3;
import o.tx3;
import o.ve6;
/* loaded from: classes5.dex */
public abstract class PropertyReference1 extends PropertyReference implements tx3 {
    public PropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public dx3 computeReflected() {
        return ve6.i(this);
    }

    public abstract /* synthetic */ Object get(Object obj);

    @Override // o.tx3
    @SinceKotlin(version = "1.1")
    public Object getDelegate(Object obj) {
        return ((tx3) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ rx3.a getGetter() {
        getGetter();
        return null;
    }

    @Override // o.vu2
    public Object invoke(Object obj) {
        return get(obj);
    }

    @SinceKotlin(version = "1.1")
    public PropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public tx3.a getGetter() {
        ((tx3) getReflected()).getGetter();
        return null;
    }

    @SinceKotlin(version = "1.4")
    public PropertyReference1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
