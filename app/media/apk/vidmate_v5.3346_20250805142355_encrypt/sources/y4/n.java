package y4;
/* compiled from: Reflection.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public static final o f4803a;

    /* renamed from: b  reason: collision with root package name */
    public static final c5.c[] f4804b;

    static {
        o oVar = null;
        try {
            oVar = (o) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (oVar == null) {
            oVar = new o();
        }
        f4803a = oVar;
        f4804b = new c5.c[0];
    }
}
