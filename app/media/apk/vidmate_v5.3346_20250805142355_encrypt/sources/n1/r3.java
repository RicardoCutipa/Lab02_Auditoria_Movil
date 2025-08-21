package n1;

import java.io.Serializable;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public enum r3 {
    VOID(Void.class, null),
    INT(Integer.class, 0),
    LONG(Long.class, 0L),
    FLOAT(Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.class, Boolean.FALSE),
    STRING(String.class, ""),
    BYTE_STRING(o2.class, o2.f2978b),
    ENUM(Integer.class, null),
    MESSAGE(Object.class, null);
    

    /* renamed from: a  reason: collision with root package name */
    public final Object f3031a;

    r3(Class cls, Serializable serializable) {
        this.f3031a = serializable;
    }
}
