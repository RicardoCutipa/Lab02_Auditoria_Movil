package o;

import android.content.Context;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
/* loaded from: classes3.dex */
public class bb2 {
    public volatile Class a;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ Method a;
        public final /* synthetic */ Object b;

        public a(Method method, Object obj) {
            this.a = method;
            this.b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.invoke(this.b, null);
            } catch (IllegalAccessException e) {
                Log.w("ExtractSourceTracker", "invoke cancel method faield", e);
            } catch (InvocationTargetException e2) {
                Log.w("ExtractSourceTracker", "invoke cancel method faield", e2);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class b {
        public Context a;
        public Runnable b;
        public boolean c;

        public Runnable a() {
            return this.b;
        }

        public Context b() {
            return this.a;
        }

        public boolean c() {
            return this.c;
        }

        public void d(Runnable runnable) {
            this.b = runnable;
        }

        public void e(Context context) {
            this.a = context;
        }

        public void f(boolean z) {
            this.c = z;
        }
    }

    public final Method a(Object obj) {
        Method[] declaredMethods;
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            for (Method method : cls.getDeclaredMethods()) {
                if (!method.isSynthetic()) {
                    int modifiers = method.getModifiers();
                    if (Modifier.isPublic(modifiers) && Modifier.isFinal(modifiers) && method.getParameterTypes().length == 0 && method.getReturnType() == Void.TYPE) {
                        return method;
                    }
                }
            }
        }
        return null;
    }

    public final Context b(Object obj) {
        Method method;
        try {
            method = obj.getClass().getMethod("getActivity", null);
        } catch (NoSuchMethodException e) {
            Log.w("ExtractSourceTracker", "cannot find getActivity from fragment object", e);
            method = null;
        }
        if (method != null) {
            try {
                return (Context) method.invoke(obj, null);
            } catch (Throwable th) {
                Log.e("ExtractSourceTracker", "call getActivity failed", th);
            }
        }
        return null;
    }

    public final Object c(Object obj, Class cls, b bVar) {
        Field[] declaredFields;
        Object obj2 = null;
        if (obj == null) {
            return null;
        }
        Class<?> cls2 = obj.getClass();
        Object f = f(obj);
        Log.d("ExtractSourceTracker", "getChooseFormatFragment: parentObject=" + f);
        if (f != null) {
            i(f);
            obj2 = d(f, bVar);
            Log.d("ExtractSourceTracker", "getChooseFormatFragment: fragment=" + obj2);
        }
        if (obj2 == null) {
            for (Field field : cls2.getDeclaredFields()) {
                if (cls.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    try {
                        obj2 = c(field.get(obj), cls, bVar);
                        if (obj2 != null) {
                            Log.d("ExtractSourceTracker", "getChooseFormatFragment: caught fragment=" + obj2);
                            break;
                        }
                        continue;
                    } catch (IllegalAccessException e) {
                        Log.e("ExtractSourceTracker", "", e);
                    }
                }
            }
        }
        return obj2;
    }

    public final Object d(Object obj, b bVar) {
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        int length = declaredFields.length;
        int i = 0;
        while (true) {
            Object obj2 = null;
            if (i >= length) {
                return null;
            }
            Field field = declaredFields[i];
            Log.d("ExtractSourceTracker", "getChooseFormatFragmentFromTask: field=" + field);
            if (Modifier.isPrivate(field.getModifiers()) && WeakReference.class.isAssignableFrom(field.getType())) {
                field.setAccessible(true);
                try {
                    WeakReference weakReference = (WeakReference) field.get(obj);
                    if (weakReference != null) {
                        obj2 = weakReference.get();
                    }
                    if (obj2 == null) {
                        Log.d("ExtractSourceTracker", "getChooseFormatFragmentFromTask: target is null");
                    } else {
                        Log.d("ExtractSourceTracker", "getChooseFormatFragmentFromTask: target=" + obj2);
                        if (g(obj2)) {
                            Log.d("ExtractSourceTracker", "getChooseFormatFragmentFromTask: target is chooseFormatFragment");
                            Method a2 = a(obj);
                            if (a2 == null) {
                                Log.w("ExtractSourceTracker", "cannot find cancel method");
                            } else {
                                bVar.d(new a(a2, obj));
                            }
                            return obj2;
                        }
                        Log.d("ExtractSourceTracker", "getChooseFormatFragmentFromTask: target is NOT chooseFormatFragment");
                    }
                } catch (IllegalAccessException e) {
                    Log.e("ExtractSourceTracker", "read weak reference failed", e);
                }
            }
            i++;
        }
    }

    public final Class e(Object obj) {
        Field[] declaredFields;
        Class<?>[] interfaces;
        for (Field field : obj.getClass().getDeclaredFields()) {
            Log.d("ExtractSourceTracker", "getListenerInterface =" + field);
            if (field.isSynthetic()) {
                field.setAccessible(true);
                try {
                    for (Class<?> cls : field.get(obj).getClass().getInterfaces()) {
                        Method[] methods = cls.getMethods();
                        if (methods.length <= 1) {
                            Method method = methods[0];
                            if (method.getReturnType() == Void.TYPE && method.getParameterTypes().length == 1 && method.getParameterTypes()[0] != String.class) {
                                return cls;
                            }
                        }
                    }
                    continue;
                } catch (IllegalAccessException e) {
                    Log.w("ExtractSourceTracker", "get field of IPartialExtractResultListenerWrapper failed", e);
                }
            }
        }
        return null;
    }

    public final Object f(Object obj) {
        Field[] declaredFields;
        if (obj == null) {
            Log.d("ExtractSourceTracker", "getParentObject: object is null");
            return null;
        }
        Log.d("ExtractSourceTracker", "getParentObject: object type=" + obj.toString());
        try {
            Class<?> cls = obj.getClass();
            Class<?>[] parameterTypes = cls.getDeclaredConstructors()[0].getParameterTypes();
            if (parameterTypes != null && parameterTypes.length > 0) {
                Class<?> cls2 = parameterTypes[0];
                Log.d("ExtractSourceTracker", "getParentObject: parentType found = " + cls2);
                for (Field field : cls.getDeclaredFields()) {
                    Log.d("ExtractSourceTracker", "getParentObject: field=" + field.toString());
                    if (field.isSynthetic() && field.getType() == cls2) {
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        Log.d("ExtractSourceTracker", "getParentObject: parentObject found = " + obj2);
                        return obj2;
                    }
                }
                Log.d("ExtractSourceTracker", "getParentObject: field not found");
                return null;
            }
            Log.d("ExtractSourceTracker", "getParentObject: parentType not found");
            return null;
        } catch (IllegalAccessException unused) {
            Log.d("ExtractSourceTracker", "getParentObject: IllegalAccessException");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Class r0 = r10.getClass()
            java.lang.reflect.Field[] r0 = r0.getDeclaredFields()
            int r1 = r0.length
            r2 = 0
            r3 = 0
        Lb:
            if (r3 >= r1) goto L82
            r4 = r0[r3]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "isChooseFormatPopupFragment: field="
            r5.append(r6)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "ExtractSourceTracker"
            android.util.Log.d(r6, r5)
            java.lang.Class r5 = r4.getType()
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L32
            goto L7f
        L32:
            int r5 = r4.getModifiers()
            boolean r5 = java.lang.reflect.Modifier.isPrivate(r5)
            if (r5 == 0) goto L7f
            int r5 = r4.getModifiers()
            boolean r5 = java.lang.reflect.Modifier.isStatic(r5)
            if (r5 == 0) goto L7f
            int r5 = r4.getModifiers()
            boolean r5 = java.lang.reflect.Modifier.isFinal(r5)
            if (r5 == 0) goto L7f
            r5 = 1
            r4.setAccessible(r5)
            java.lang.Object r4 = r4.get(r10)     // Catch: java.lang.IllegalAccessException -> L6f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.IllegalAccessException -> L6d
            r7.<init>()     // Catch: java.lang.IllegalAccessException -> L6d
            java.lang.String r8 = "isChooseFormatPopupFragment: string value="
            r7.append(r8)     // Catch: java.lang.IllegalAccessException -> L6d
            r7.append(r4)     // Catch: java.lang.IllegalAccessException -> L6d
            java.lang.String r7 = r7.toString()     // Catch: java.lang.IllegalAccessException -> L6d
            android.util.Log.d(r6, r7)     // Catch: java.lang.IllegalAccessException -> L6d
            goto L76
        L6d:
            r7 = move-exception
            goto L71
        L6f:
            r7 = move-exception
            r4 = 0
        L71:
            java.lang.String r8 = "read psfs failed"
            android.util.Log.e(r6, r8, r7)
        L76:
            java.lang.String r6 = "ChooseFormatPopupFragment"
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L7f
            return r5
        L7f:
            int r3 = r3 + 1
            goto Lb
        L82:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o.bb2.g(java.lang.Object):boolean");
    }

    public b h(Object obj) {
        Log.d("ExtractSourceTracker", "Track " + obj);
        b bVar = new b();
        bVar.f(false);
        Class cls = this.a;
        if (cls == null && obj != null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        cls = e(obj);
                        this.a = cls;
                    }
                } finally {
                }
            }
        }
        if (cls != null) {
            Object c = c(obj, cls, bVar);
            if (c != null) {
                bVar.f(true);
                bVar.e(b(c));
            }
        } else {
            Log.w("ExtractSourceTracker", "get listener type failed");
        }
        return bVar;
    }

    public final boolean i(Object obj) {
        Constructor<?>[] declaredConstructors;
        Field[] declaredFields;
        Class<?> cls = obj.getClass();
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            if (constructor.getParameterTypes().length == 1 && constructor.getParameterTypes()[0] == Context.class) {
                for (Field field : cls.getDeclaredFields()) {
                    if (!field.isSynthetic() && Modifier.isVolatile(field.getModifiers()) && field.getType().isArray()) {
                        field.setAccessible(true);
                        try {
                            Object[] objArr = (Object[]) field.get(obj);
                            if (objArr != null && objArr.length == 2 && objArr[0] != null && objArr[1] != null) {
                                objArr[1] = null;
                                Log.i("ExtractSourceTracker", "native extractor removed");
                                return true;
                            }
                        } catch (IllegalAccessException e) {
                            Log.w("ExtractSourceTracker", "get extractors failed", e);
                        }
                    }
                }
                return false;
            }
        }
        return false;
    }
}
