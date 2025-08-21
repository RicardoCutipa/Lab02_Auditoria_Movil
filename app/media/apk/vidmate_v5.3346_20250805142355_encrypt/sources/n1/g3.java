package n1;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class g3 implements o4 {

    /* renamed from: a  reason: collision with root package name */
    public static final g3 f2835a = new g3();

    @Override // n1.o4
    public final boolean a(Class<?> cls) {
        return i3.class.isAssignableFrom(cls);
    }

    @Override // n1.o4
    public final l4 b(Class<?> cls) {
        String str;
        String str2;
        if (!i3.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            if (name.length() != 0) {
                str2 = "Unsupported message type: ".concat(name);
            } else {
                str2 = new String("Unsupported message type: ");
            }
            throw new IllegalArgumentException(str2);
        }
        try {
            return (l4) i3.o(cls.asSubclass(i3.class)).m(3);
        } catch (Exception e) {
            String name2 = cls.getName();
            if (name2.length() != 0) {
                str = "Unable to get message info for ".concat(name2);
            } else {
                str = new String("Unable to get message info for ");
            }
            throw new RuntimeException(str, e);
        }
    }
}
