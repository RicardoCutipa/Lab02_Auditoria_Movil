package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import o.nx3;
import o.rx3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class MutablePropertyReference extends PropertyReference implements rx3 {
    public MutablePropertyReference() {
    }

    @Override // kotlin.jvm.internal.PropertyReference
    @NotNull
    public abstract /* synthetic */ rx3.a getGetter();

    @NotNull
    public abstract /* synthetic */ nx3 getSetter();

    @SinceKotlin(version = "1.1")
    public MutablePropertyReference(Object obj) {
        super(obj);
    }

    @SinceKotlin(version = "1.4")
    public MutablePropertyReference(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
