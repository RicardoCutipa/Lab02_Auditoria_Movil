package o;

import com.google.gson.ReflectionAccessFilter$FilterResult;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes2.dex */
public abstract class we6 {

    /* loaded from: classes2.dex */
    public static abstract class b {
        public static final b a;

        /* loaded from: classes2.dex */
        public class a extends b {
            public final /* synthetic */ Method b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method) {
                super();
                this.b = method;
            }

            @Override // o.we6.b
            public boolean a(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.b.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e) {
                    throw new RuntimeException("Failed invoking canAccess", e);
                }
            }
        }

        /* renamed from: o.we6$b$b  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0570b extends b {
            public C0570b() {
                super();
            }

            @Override // o.we6.b
            public boolean a(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
        static {
            /*
                boolean r0 = o.et3.d()
                if (r0 == 0) goto L1c
                java.lang.Class<java.lang.reflect.AccessibleObject> r0 = java.lang.reflect.AccessibleObject.class
                java.lang.String r1 = "canAccess"
                r2 = 1
                java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L1c
                java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
                r4 = 0
                r2[r4] = r3     // Catch: java.lang.NoSuchMethodException -> L1c
                java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L1c
                o.we6$b$a r1 = new o.we6$b$a     // Catch: java.lang.NoSuchMethodException -> L1c
                r1.<init>(r0)     // Catch: java.lang.NoSuchMethodException -> L1c
                goto L1d
            L1c:
                r1 = 0
            L1d:
                if (r1 != 0) goto L24
                o.we6$b$b r1 = new o.we6$b$b
                r1.<init>()
            L24:
                o.we6.b.a = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: o.we6.b.<clinit>():void");
        }

        public b() {
        }

        public abstract boolean a(AccessibleObject accessibleObject, Object obj);
    }

    public static boolean a(AccessibleObject accessibleObject, Object obj) {
        return b.a.a(accessibleObject, obj);
    }

    public static ReflectionAccessFilter$FilterResult b(List list, Class cls) {
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            return ReflectionAccessFilter$FilterResult.ALLOW;
        }
        j58.a(it2.next());
        throw null;
    }
}
