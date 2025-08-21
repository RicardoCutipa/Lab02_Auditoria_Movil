package n1;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import n1.i3;
import n1.i3.a;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public abstract class i3<MessageType extends i3<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends f2<MessageType, BuilderType> {
    private static Map<Object, i3<?, ?>> zzd = new ConcurrentHashMap();
    public o5 zzb = o5.f2981f;
    private int zzc = -1;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
    /* loaded from: classes.dex */
    public static abstract class a<MessageType extends i3<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends e2<MessageType, BuilderType> {

        /* renamed from: a  reason: collision with root package name */
        public final MessageType f2873a;

        /* renamed from: b  reason: collision with root package name */
        public MessageType f2874b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f2875c = false;

        public a(MessageType messagetype) {
            this.f2873a = messagetype;
            this.f2874b = (MessageType) messagetype.m(4);
        }

        @Override // n1.p4
        public final /* synthetic */ i3 c() {
            return this.f2873a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final /* synthetic */ Object clone() {
            a aVar = (a) this.f2873a.m(5);
            aVar.i(l());
            return aVar;
        }

        public final BuilderType i(MessageType messagetype) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            MessageType messagetype2 = this.f2874b;
            c5 c5Var = c5.f2771c;
            c5Var.getClass();
            c5Var.a(messagetype2.getClass()).e(messagetype2, messagetype);
            return this;
        }

        public final void j(byte[] bArr, int i6, v2 v2Var) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            try {
                c5 c5Var = c5.f2771c;
                MessageType messagetype = this.f2874b;
                c5Var.getClass();
                c5Var.a(messagetype.getClass()).b(this.f2874b, bArr, 0, i6 + 0, new k2(v2Var));
            } catch (IndexOutOfBoundsException unused) {
                throw p3.a();
            } catch (p3 e) {
                throw e;
            } catch (IOException e6) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e6);
            }
        }

        public final void k() {
            MessageType messagetype = (MessageType) this.f2874b.m(4);
            MessageType messagetype2 = this.f2874b;
            c5 c5Var = c5.f2771c;
            c5Var.getClass();
            c5Var.a(messagetype.getClass()).e(messagetype, messagetype2);
            this.f2874b = messagetype;
        }

        public final i3 l() {
            if (this.f2875c) {
                return this.f2874b;
            }
            MessageType messagetype = this.f2874b;
            c5 c5Var = c5.f2771c;
            c5Var.getClass();
            c5Var.a(messagetype.getClass()).i(messagetype);
            this.f2875c = true;
            return this.f2874b;
        }

        public final i3 m() {
            i3 l6 = l();
            if (l6.b()) {
                return l6;
            }
            throw new a2.p();
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
    /* loaded from: classes.dex */
    public static abstract class b<MessageType extends b<MessageType, BuilderType>, BuilderType> extends i3<MessageType, BuilderType> implements p4 {
        public y2<e> zzc = y2.f3166d;

        public final y2<e> u() {
            y2<e> y2Var = this.zzc;
            if (y2Var.f3168b) {
                this.zzc = (y2) y2Var.clone();
            }
            return this.zzc;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
    /* loaded from: classes.dex */
    public static class c<T extends i3<T, ?>> extends g2<T> {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
    /* loaded from: classes.dex */
    public static class d<ContainingType extends n4, Type> extends q2 {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class e implements a3<e> {
        @Override // n1.a3
        public final int a() {
            throw new NoSuchMethodError();
        }

        @Override // n1.a3
        public final a6 b() {
            throw new NoSuchMethodError();
        }

        @Override // n1.a3
        public final f6 c() {
            throw new NoSuchMethodError();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // n1.a3
        public final boolean d() {
            throw new NoSuchMethodError();
        }

        @Override // n1.a3
        public final boolean e() {
            throw new NoSuchMethodError();
        }

        @Override // n1.a3
        /* renamed from: a */
        public final q4 mo0a() {
            throw new NoSuchMethodError();
        }

        @Override // n1.a3
        /* renamed from: a */
        public final v4 mo1a() {
            throw new NoSuchMethodError();
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
    /* loaded from: classes.dex */
    public enum f {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2876a = {1, 2, 3, 4, 5, 6, 7};
    }

    public static Object n(Object obj, Method method, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e6) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e6);
        } catch (InvocationTargetException e7) {
            Throwable cause = e7.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static <T extends i3<?, ?>> T o(Class<T> cls) {
        i3<?, ?> i3Var = zzd.get(cls);
        if (i3Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                i3Var = zzd.get(cls);
            } catch (ClassNotFoundException e6) {
                throw new IllegalStateException("Class initialization cannot fail.", e6);
            }
        }
        if (i3Var == null) {
            i3Var = (T) ((i3) v5.c(cls)).m(6);
            if (i3Var != null) {
                zzd.put(cls, i3Var);
            } else {
                throw new IllegalStateException();
            }
        }
        return (T) i3Var;
    }

    public static <E> q3<E> p(q3<E> q3Var) {
        int i6;
        int size = q3Var.size();
        if (size == 0) {
            i6 = 10;
        } else {
            i6 = size << 1;
        }
        return q3Var.c(i6);
    }

    public static c4 q(n3 n3Var) {
        int i6;
        c4 c4Var = (c4) n3Var;
        int i7 = c4Var.f2770c;
        if (i7 == 0) {
            i6 = 10;
        } else {
            i6 = i7 << 1;
        }
        if (i6 >= i7) {
            return new c4(Arrays.copyOf(c4Var.f2769b, i6), c4Var.f2770c);
        }
        throw new IllegalArgumentException();
    }

    public static <T extends i3<?, ?>> void r(Class<T> cls, T t6) {
        zzd.put(cls, t6);
    }

    @Override // n1.p4
    public final boolean b() {
        byte byteValue = ((Byte) m(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        c5 c5Var = c5.f2771c;
        c5Var.getClass();
        boolean h6 = c5Var.a(getClass()).h(this);
        m(2);
        return h6;
    }

    @Override // n1.p4
    public final /* synthetic */ i3 c() {
        return (i3) m(6);
    }

    @Override // n1.n4
    public final int d() {
        if (this.zzc == -1) {
            c5 c5Var = c5.f2771c;
            c5Var.getClass();
            this.zzc = c5Var.a(getClass()).j(this);
        }
        return this.zzc;
    }

    @Override // n1.n4
    public final /* synthetic */ a e() {
        a aVar = (a) m(5);
        aVar.i(this);
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c5 c5Var = c5.f2771c;
        c5Var.getClass();
        return c5Var.a(getClass()).a(this, (i3) obj);
    }

    @Override // n1.n4
    public final /* synthetic */ a g() {
        return (a) m(5);
    }

    @Override // n1.n4
    public final void h(s2 s2Var) {
        c5 c5Var = c5.f2771c;
        c5Var.getClass();
        e5 a6 = c5Var.a(getClass());
        t2 t2Var = s2Var.f3058a;
        if (t2Var == null) {
            t2Var = new t2(s2Var);
        }
        a6.d(this, t2Var);
    }

    public final int hashCode() {
        int i6 = this.zza;
        if (i6 != 0) {
            return i6;
        }
        c5 c5Var = c5.f2771c;
        c5Var.getClass();
        int g6 = c5Var.a(getClass()).g(this);
        this.zza = g6;
        return g6;
    }

    @Override // n1.f2
    public final int k() {
        return this.zzc;
    }

    @Override // n1.f2
    public final void l(int i6) {
        this.zzc = i6;
    }

    public abstract Object m(int i6);

    public final <MessageType extends i3<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType s() {
        return (BuilderType) m(5);
    }

    public final BuilderType t() {
        BuilderType buildertype = (BuilderType) m(5);
        buildertype.i(this);
        return buildertype;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        s4.c(this, sb, 0);
        return sb.toString();
    }
}
