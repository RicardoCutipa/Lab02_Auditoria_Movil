package org.mozilla.javascript;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import org.mozilla.classfile.ClassFileWriter;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.JavaAdapter;
import org.mozilla.javascript.ObjToIntMap;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
/* loaded from: classes5.dex */
public final class JavaAdapter implements IdFunctionCall {
    private static final Object FTAG = "JavaAdapter";
    private static final int Id_JavaAdapter = 1;

    /* loaded from: classes5.dex */
    public static class JavaAdapterSignature {
        Class<?>[] interfaces;
        ObjToIntMap names;
        Class<?> superClass;

        public JavaAdapterSignature(Class<?> cls, Class<?>[] clsArr, ObjToIntMap objToIntMap) {
            this.superClass = cls;
            this.interfaces = clsArr;
            this.names = objToIntMap;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof JavaAdapterSignature)) {
                return false;
            }
            JavaAdapterSignature javaAdapterSignature = (JavaAdapterSignature) obj;
            if (this.superClass != javaAdapterSignature.superClass) {
                return false;
            }
            Class<?>[] clsArr = this.interfaces;
            Class<?>[] clsArr2 = javaAdapterSignature.interfaces;
            if (clsArr != clsArr2) {
                if (clsArr.length != clsArr2.length) {
                    return false;
                }
                int i = 0;
                while (true) {
                    Class<?>[] clsArr3 = this.interfaces;
                    if (i >= clsArr3.length) {
                        break;
                    } else if (clsArr3[i] != javaAdapterSignature.interfaces[i]) {
                        return false;
                    } else {
                        i++;
                    }
                }
            }
            if (this.names.size() != javaAdapterSignature.names.size()) {
                return false;
            }
            ObjToIntMap.Iterator iterator = new ObjToIntMap.Iterator(this.names);
            iterator.start();
            while (!iterator.done()) {
                int value = iterator.getValue();
                if (value != javaAdapterSignature.names.get((String) iterator.getKey(), value + 1)) {
                    return false;
                }
                iterator.next();
            }
            return true;
        }

        public int hashCode() {
            return (this.superClass.hashCode() + Arrays.hashCode(this.interfaces)) ^ this.names.size();
        }
    }

    public static int appendMethodSignature(Class<?>[] clsArr, Class<?> cls, StringBuilder sb) {
        sb.append('(');
        int length = clsArr.length + 1;
        for (Class<?> cls2 : clsArr) {
            appendTypeString(sb, cls2);
            if (cls2 == Long.TYPE || cls2 == Double.TYPE) {
                length++;
            }
        }
        sb.append(')');
        appendTypeString(sb, cls);
        return length;
    }

    private static void appendOverridableMethods(Class<?> cls, ArrayList<Method> arrayList, HashSet<String> hashSet) {
        Method[] declaredMethods = cls.getDeclaredMethods();
        for (int i = 0; i < declaredMethods.length; i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(declaredMethods[i].getName());
            Method method = declaredMethods[i];
            sb.append(getMethodSignature(method, method.getParameterTypes()));
            String sb2 = sb.toString();
            if (!hashSet.contains(sb2)) {
                int modifiers = declaredMethods[i].getModifiers();
                if (!Modifier.isStatic(modifiers)) {
                    if (Modifier.isFinal(modifiers)) {
                        hashSet.add(sb2);
                    } else if (Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers)) {
                        arrayList.add(declaredMethods[i]);
                        hashSet.add(sb2);
                    }
                }
            }
        }
    }

    private static StringBuilder appendTypeString(StringBuilder sb, Class<?> cls) {
        char upperCase;
        while (cls.isArray()) {
            sb.append('[');
            cls = cls.getComponentType();
        }
        if (cls.isPrimitive()) {
            if (cls == Boolean.TYPE) {
                upperCase = 'Z';
            } else if (cls == Long.TYPE) {
                upperCase = 'J';
            } else {
                upperCase = Character.toUpperCase(cls.getName().charAt(0));
            }
            sb.append(upperCase);
        } else {
            sb.append('L');
            sb.append(cls.getName().replace('.', '/'));
            sb.append(';');
        }
        return sb;
    }

    public static Object callMethod(ContextFactory contextFactory, final Scriptable scriptable, final Function function, final Object[] objArr, final long j) {
        if (function == null) {
            return null;
        }
        if (contextFactory == null) {
            contextFactory = ContextFactory.getGlobal();
        }
        final Scriptable parentScope = function.getParentScope();
        if (j == 0) {
            return Context.call(contextFactory, function, parentScope, scriptable, objArr);
        }
        Context currentContext = Context.getCurrentContext();
        if (currentContext != null) {
            return doCall(currentContext, parentScope, scriptable, function, objArr, j);
        }
        return contextFactory.call(new ContextAction() { // from class: o.vs3
            @Override // org.mozilla.javascript.ContextAction
            public final Object run(Context context) {
                Object lambda$callMethod$0;
                lambda$callMethod$0 = JavaAdapter.lambda$callMethod$0(Scriptable.this, scriptable, function, objArr, j, context);
                return lambda$callMethod$0;
            }
        });
    }

    public static Object convertResult(Object obj, Class<?> cls) {
        if (obj == Undefined.instance && cls != ScriptRuntime.ObjectClass && cls != ScriptRuntime.StringClass) {
            return null;
        }
        return Context.jsToJava(obj, cls);
    }

    public static byte[] createAdapterCode(ObjToIntMap objToIntMap, String str, Class<?> cls, Class<?>[] clsArr, String str2) {
        int length;
        Constructor<?>[] declaredConstructors;
        Method[] methodArr;
        int i;
        Method[] methodArr2;
        boolean isDefault;
        ClassFileWriter classFileWriter = new ClassFileWriter(str, cls.getName(), "<adapter>");
        classFileWriter.B("factory", "Lorg/mozilla/javascript/ContextFactory;", (short) 17);
        classFileWriter.B("delegee", "Lorg/mozilla/javascript/Scriptable;", (short) 17);
        classFileWriter.B("self", "Lorg/mozilla/javascript/Scriptable;", (short) 17);
        if (clsArr == null) {
            length = 0;
        } else {
            length = clsArr.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            Class<?> cls2 = clsArr[i2];
            if (cls2 != null) {
                classFileWriter.E(cls2.getName());
            }
        }
        String replace = cls.getName().replace('.', '/');
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            int modifiers = constructor.getModifiers();
            if (Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers)) {
                generateCtor(classFileWriter, str, replace, constructor);
            }
        }
        generateSerialCtor(classFileWriter, str, replace);
        if (str2 != null) {
            generateEmptyCtor(classFileWriter, str, replace, str2);
        }
        ObjToIntMap objToIntMap2 = new ObjToIntMap();
        ObjToIntMap objToIntMap3 = new ObjToIntMap();
        for (int i3 = 0; i3 < length; i3++) {
            Method[] methods = clsArr[i3].getMethods();
            int i4 = 0;
            while (i4 < methods.length) {
                Method method = methods[i4];
                int modifiers2 = method.getModifiers();
                if (!Modifier.isStatic(modifiers2) && !Modifier.isFinal(modifiers2)) {
                    isDefault = method.isDefault();
                    if (!isDefault) {
                        String name = method.getName();
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (!objToIntMap.has(name)) {
                            try {
                                cls.getMethod(name, parameterTypes);
                            } catch (NoSuchMethodException unused) {
                            }
                        }
                        String str3 = name + getMethodSignature(method, parameterTypes);
                        if (!objToIntMap2.has(str3)) {
                            i = i4;
                            methodArr2 = methods;
                            generateMethod(classFileWriter, str, name, parameterTypes, method.getReturnType(), true);
                            objToIntMap2.put(str3, 0);
                            objToIntMap3.put(name, 0);
                            i4 = i + 1;
                            methods = methodArr2;
                        }
                    }
                }
                i = i4;
                methodArr2 = methods;
                i4 = i + 1;
                methods = methodArr2;
            }
        }
        int i5 = 0;
        for (Method[] overridableMethods = getOverridableMethods(cls); i5 < overridableMethods.length; overridableMethods = methodArr) {
            Method method2 = overridableMethods[i5];
            boolean isAbstract = Modifier.isAbstract(method2.getModifiers());
            String name2 = method2.getName();
            if (isAbstract || objToIntMap.has(name2)) {
                Class<?>[] parameterTypes2 = method2.getParameterTypes();
                String methodSignature = getMethodSignature(method2, parameterTypes2);
                String str4 = name2 + methodSignature;
                if (!objToIntMap2.has(str4)) {
                    methodArr = overridableMethods;
                    generateMethod(classFileWriter, str, name2, parameterTypes2, method2.getReturnType(), true);
                    objToIntMap2.put(str4, 0);
                    objToIntMap3.put(name2, 0);
                    if (!isAbstract) {
                        generateSuper(classFileWriter, str, replace, name2, methodSignature, parameterTypes2, method2.getReturnType());
                        i5++;
                    }
                    i5++;
                }
            }
            methodArr = overridableMethods;
            i5++;
        }
        ObjToIntMap.Iterator iterator = new ObjToIntMap.Iterator(objToIntMap);
        iterator.start();
        while (!iterator.done()) {
            String str5 = (String) iterator.getKey();
            if (!objToIntMap3.has(str5)) {
                int value = iterator.getValue();
                Class[] clsArr2 = new Class[value];
                for (int i6 = 0; i6 < value; i6++) {
                    clsArr2[i6] = ScriptRuntime.ObjectClass;
                }
                generateMethod(classFileWriter, str, str5, clsArr2, ScriptRuntime.ObjectClass, false);
            }
            iterator.next();
        }
        return classFileWriter.G0();
    }

    public static Scriptable createAdapterWrapper(Scriptable scriptable, Object obj) {
        NativeJavaObject nativeJavaObject = new NativeJavaObject(ScriptableObject.getTopLevelScope(scriptable), obj, null, true);
        nativeJavaObject.setPrototype(scriptable);
        return nativeJavaObject;
    }

    private static Object doCall(Context context, Scriptable scriptable, Scriptable scriptable2, Function function, Object[] objArr, long j) {
        for (int i = 0; i != objArr.length; i++) {
            if (0 != ((1 << i) & j)) {
                Object obj = objArr[i];
                if (!(obj instanceof Scriptable)) {
                    objArr[i] = context.getWrapFactory().wrap(context, scriptable, obj, null);
                }
            }
        }
        return function.call(context, scriptable, scriptable2, objArr);
    }

    private static void generateCtor(ClassFileWriter classFileWriter, String str, String str2, Constructor<?> constructor) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        short s = 3;
        if (parameterTypes.length == 0) {
            classFileWriter.E0("<init>", "(Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/ContextFactory;)V", (short) 1);
            classFileWriter.r(42);
            classFileWriter.F(183, str2, "<init>", "()V");
        } else {
            StringBuilder sb = new StringBuilder("(Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/ContextFactory;");
            int length = sb.length();
            for (Class<?> cls : parameterTypes) {
                appendTypeString(sb, cls);
            }
            sb.append(")V");
            classFileWriter.E0("<init>", sb.toString(), (short) 1);
            classFileWriter.r(42);
            for (Class<?> cls2 : parameterTypes) {
                s = (short) (s + generatePushParam(classFileWriter, s, cls2));
            }
            sb.delete(1, length);
            classFileWriter.F(183, str2, "<init>", sb.toString());
        }
        classFileWriter.r(42);
        classFileWriter.r(43);
        classFileWriter.u(181, str, "delegee", "Lorg/mozilla/javascript/Scriptable;");
        classFileWriter.r(42);
        classFileWriter.r(44);
        classFileWriter.u(181, str, "factory", "Lorg/mozilla/javascript/ContextFactory;");
        classFileWriter.r(42);
        classFileWriter.r(43);
        classFileWriter.r(42);
        classFileWriter.F(184, "org/mozilla/javascript/JavaAdapter", "createAdapterWrapper", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;");
        classFileWriter.u(181, str, "self", "Lorg/mozilla/javascript/Scriptable;");
        classFileWriter.r(177);
        classFileWriter.F0(s);
    }

    private static void generateEmptyCtor(ClassFileWriter classFileWriter, String str, String str2, String str3) {
        classFileWriter.E0("<init>", "()V", (short) 1);
        classFileWriter.r(42);
        classFileWriter.F(183, str2, "<init>", "()V");
        classFileWriter.r(42);
        classFileWriter.r(1);
        classFileWriter.u(181, str, "factory", "Lorg/mozilla/javascript/ContextFactory;");
        classFileWriter.t(187, str3);
        classFileWriter.r(89);
        classFileWriter.F(183, str3, "<init>", "()V");
        classFileWriter.F(184, "org/mozilla/javascript/JavaAdapter", "runScript", "(Lorg/mozilla/javascript/Script;)Lorg/mozilla/javascript/Scriptable;");
        classFileWriter.r(76);
        classFileWriter.r(42);
        classFileWriter.r(43);
        classFileWriter.u(181, str, "delegee", "Lorg/mozilla/javascript/Scriptable;");
        classFileWriter.r(42);
        classFileWriter.r(43);
        classFileWriter.r(42);
        classFileWriter.F(184, "org/mozilla/javascript/JavaAdapter", "createAdapterWrapper", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;");
        classFileWriter.u(181, str, "self", "Lorg/mozilla/javascript/Scriptable;");
        classFileWriter.r(177);
        classFileWriter.F0((short) 2);
    }

    private static void generateMethod(ClassFileWriter classFileWriter, String str, String str2, Class<?>[] clsArr, Class<?> cls, boolean z) {
        StringBuilder sb = new StringBuilder();
        int appendMethodSignature = appendMethodSignature(clsArr, cls, sb);
        classFileWriter.E0(str2, sb.toString(), (short) 1);
        classFileWriter.r(42);
        classFileWriter.u(Context.VERSION_1_8, str, "factory", "Lorg/mozilla/javascript/ContextFactory;");
        classFileWriter.r(42);
        classFileWriter.u(Context.VERSION_1_8, str, "self", "Lorg/mozilla/javascript/Scriptable;");
        classFileWriter.r(42);
        classFileWriter.u(Context.VERSION_1_8, str, "delegee", "Lorg/mozilla/javascript/Scriptable;");
        classFileWriter.R(str2);
        classFileWriter.F(184, "org/mozilla/javascript/JavaAdapter", "getFunction", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;)Lorg/mozilla/javascript/Function;");
        generatePushWrappedArgs(classFileWriter, clsArr, clsArr.length);
        if (clsArr.length <= 64) {
            long j = 0;
            for (int i = 0; i != clsArr.length; i++) {
                if (!clsArr[i].isPrimitive()) {
                    j |= 1 << i;
                }
            }
            classFileWriter.Q(j);
            classFileWriter.F(184, "org/mozilla/javascript/JavaAdapter", "callMethod", "(Lorg/mozilla/javascript/ContextFactory;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Function;[Ljava/lang/Object;J)Ljava/lang/Object;");
            generateReturnResult(classFileWriter, cls, z);
            classFileWriter.F0((short) appendMethodSignature);
            return;
        }
        throw Context.reportRuntimeError0("JavaAdapter can not subclass methods with more then 64 arguments.");
    }

    private static void generatePopResult(ClassFileWriter classFileWriter, Class<?> cls) {
        if (cls.isPrimitive()) {
            char charAt = cls.getName().charAt(0);
            if (charAt != 'f') {
                if (charAt != 'i') {
                    if (charAt != 'l') {
                        if (charAt != 's' && charAt != 'z') {
                            switch (charAt) {
                                case 'b':
                                case 'c':
                                    break;
                                case 'd':
                                    classFileWriter.r(175);
                                    return;
                                default:
                                    return;
                            }
                        }
                    } else {
                        classFileWriter.r(173);
                        return;
                    }
                }
                classFileWriter.r(172);
                return;
            }
            classFileWriter.r(174);
            return;
        }
        classFileWriter.r(176);
    }

    private static int generatePushParam(ClassFileWriter classFileWriter, int i, Class<?> cls) {
        if (!cls.isPrimitive()) {
            classFileWriter.v(i);
            return 1;
        }
        char charAt = cls.getName().charAt(0);
        if (charAt != 'f') {
            if (charAt != 'i') {
                if (charAt != 'l') {
                    if (charAt != 's' && charAt != 'z') {
                        switch (charAt) {
                            case 'b':
                            case 'c':
                                break;
                            case 'd':
                                classFileWriter.x(i);
                                return 2;
                            default:
                                throw Kit.codeBug();
                        }
                    }
                } else {
                    classFileWriter.G(i);
                    return 2;
                }
            }
            classFileWriter.C(i);
            return 1;
        }
        classFileWriter.A(i);
        return 1;
    }

    public static void generatePushWrappedArgs(ClassFileWriter classFileWriter, Class<?>[] clsArr, int i) {
        classFileWriter.P(i);
        classFileWriter.t(PsExtractor.PRIVATE_STREAM_1, "java/lang/Object");
        int i2 = 1;
        for (int i3 = 0; i3 != clsArr.length; i3++) {
            classFileWriter.r(89);
            classFileWriter.P(i3);
            i2 += generateWrapArg(classFileWriter, i2, clsArr[i3]);
            classFileWriter.r(83);
        }
    }

    public static void generateReturnResult(ClassFileWriter classFileWriter, Class<?> cls, boolean z) {
        if (cls == Void.TYPE) {
            classFileWriter.r(87);
            classFileWriter.r(177);
        } else if (cls == Boolean.TYPE) {
            classFileWriter.F(184, "org/mozilla/javascript/Context", "toBoolean", "(Ljava/lang/Object;)Z");
            classFileWriter.r(172);
        } else if (cls == Character.TYPE) {
            classFileWriter.F(184, "org/mozilla/javascript/Context", "toString", "(Ljava/lang/Object;)Ljava/lang/String;");
            classFileWriter.r(3);
            classFileWriter.F(182, "java/lang/String", "charAt", "(I)C");
            classFileWriter.r(172);
        } else if (cls.isPrimitive()) {
            classFileWriter.F(184, "org/mozilla/javascript/Context", "toNumber", "(Ljava/lang/Object;)D");
            char charAt = cls.getName().charAt(0);
            if (charAt != 'b') {
                if (charAt != 'd') {
                    if (charAt != 'f') {
                        if (charAt != 'i') {
                            if (charAt != 'l') {
                                if (charAt != 's') {
                                    throw new RuntimeException("Unexpected return type " + cls);
                                }
                            } else {
                                classFileWriter.r(Token.SET_REF_OP);
                                classFileWriter.r(173);
                                return;
                            }
                        }
                    } else {
                        classFileWriter.r(Token.DOTDOT);
                        classFileWriter.r(174);
                        return;
                    }
                } else {
                    classFileWriter.r(175);
                    return;
                }
            }
            classFileWriter.r(Token.LOCAL_BLOCK);
            classFileWriter.r(172);
        } else {
            String name = cls.getName();
            if (z) {
                classFileWriter.M(name);
                classFileWriter.F(184, "java/lang/Class", "forName", "(Ljava/lang/String;)Ljava/lang/Class;");
                classFileWriter.F(184, "org/mozilla/javascript/JavaAdapter", "convertResult", "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;");
            }
            classFileWriter.t(PsExtractor.AUDIO_STREAM, name);
            classFileWriter.r(176);
        }
    }

    private static void generateSerialCtor(ClassFileWriter classFileWriter, String str, String str2) {
        classFileWriter.E0("<init>", "(Lorg/mozilla/javascript/ContextFactory;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;)V", (short) 1);
        classFileWriter.r(42);
        classFileWriter.F(183, str2, "<init>", "()V");
        classFileWriter.r(42);
        classFileWriter.r(43);
        classFileWriter.u(181, str, "factory", "Lorg/mozilla/javascript/ContextFactory;");
        classFileWriter.r(42);
        classFileWriter.r(44);
        classFileWriter.u(181, str, "delegee", "Lorg/mozilla/javascript/Scriptable;");
        classFileWriter.r(42);
        classFileWriter.r(45);
        classFileWriter.u(181, str, "self", "Lorg/mozilla/javascript/Scriptable;");
        classFileWriter.r(177);
        classFileWriter.F0((short) 4);
    }

    private static void generateSuper(ClassFileWriter classFileWriter, String str, String str2, String str3, String str4, Class<?>[] clsArr, Class<?> cls) {
        classFileWriter.E0("super$" + str3, str4, (short) 1);
        classFileWriter.s(25, 0);
        int i = 1;
        for (Class<?> cls2 : clsArr) {
            i += generatePushParam(classFileWriter, i, cls2);
        }
        classFileWriter.F(183, str2, str3, str4);
        if (!cls.equals(Void.TYPE)) {
            generatePopResult(classFileWriter, cls);
        } else {
            classFileWriter.r(177);
        }
        classFileWriter.F0((short) (i + 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
        if (r9 != 's') goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int generateWrapArg(org.mozilla.classfile.ClassFileWriter r7, int r8, java.lang.Class<?> r9) {
        /*
            boolean r0 = r9.isPrimitive()
            r1 = 1
            if (r0 != 0) goto Le
            r9 = 25
            r7.s(r9, r8)
            goto L95
        Le:
            java.lang.Class r0 = java.lang.Boolean.TYPE
            java.lang.String r2 = "<init>"
            r3 = 183(0xb7, float:2.56E-43)
            r4 = 89
            r5 = 187(0xbb, float:2.62E-43)
            r6 = 21
            if (r9 != r0) goto L2d
            java.lang.String r9 = "java/lang/Boolean"
            r7.t(r5, r9)
            r7.r(r4)
            r7.s(r6, r8)
            java.lang.String r8 = "(Z)V"
            r7.F(r3, r9, r2, r8)
            goto L95
        L2d:
            java.lang.Class r0 = java.lang.Character.TYPE
            if (r9 != r0) goto L40
            r7.s(r6, r8)
            java.lang.String r8 = "valueOf"
            java.lang.String r9 = "(C)Ljava/lang/String;"
            r0 = 184(0xb8, float:2.58E-43)
            java.lang.String r2 = "java/lang/String"
            r7.F(r0, r2, r8, r9)
            goto L95
        L40:
            java.lang.String r0 = "java/lang/Double"
            r7.t(r5, r0)
            r7.r(r4)
            java.lang.String r9 = r9.getName()
            r4 = 0
            char r9 = r9.charAt(r4)
            r4 = 98
            if (r9 == r4) goto L88
            r4 = 100
            r5 = 2
            if (r9 == r4) goto L82
            r4 = 102(0x66, float:1.43E-43)
            if (r9 == r4) goto L77
            r4 = 105(0x69, float:1.47E-43)
            if (r9 == r4) goto L88
            r4 = 108(0x6c, float:1.51E-43)
            if (r9 == r4) goto L6b
            r4 = 115(0x73, float:1.61E-43)
            if (r9 == r4) goto L88
            goto L90
        L6b:
            r9 = 22
            r7.s(r9, r8)
            r8 = 138(0x8a, float:1.93E-43)
            r7.r(r8)
        L75:
            r1 = 2
            goto L90
        L77:
            r9 = 23
            r7.s(r9, r8)
            r8 = 141(0x8d, float:1.98E-43)
            r7.r(r8)
            goto L90
        L82:
            r9 = 24
            r7.s(r9, r8)
            goto L75
        L88:
            r7.s(r6, r8)
            r8 = 135(0x87, float:1.89E-43)
            r7.r(r8)
        L90:
            java.lang.String r8 = "(D)V"
            r7.F(r3, r0, r2, r8)
        L95:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.JavaAdapter.generateWrapArg(org.mozilla.classfile.ClassFileWriter, int, java.lang.Class):int");
    }

    private static Class<?> getAdapterClass(Scriptable scriptable, Class<?> cls, Class<?>[] clsArr, Scriptable scriptable2) {
        ClassCache classCache = ClassCache.get(scriptable);
        Map<JavaAdapterSignature, Class<?>> interfaceAdapterCacheMap = classCache.getInterfaceAdapterCacheMap();
        ObjToIntMap objectFunctionNames = getObjectFunctionNames(scriptable2);
        JavaAdapterSignature javaAdapterSignature = new JavaAdapterSignature(cls, clsArr, objectFunctionNames);
        Class<?> cls2 = interfaceAdapterCacheMap.get(javaAdapterSignature);
        if (cls2 == null) {
            String str = PubnativeInsightCrashModel.ERROR_ADAPTER + classCache.newClassSerialNumber();
            cls2 = loadAdapterClass(str, createAdapterCode(objectFunctionNames, str, cls, clsArr, null));
            if (classCache.isCachingEnabled()) {
                interfaceAdapterCacheMap.put(javaAdapterSignature, cls2);
            }
        }
        return cls2;
    }

    public static Object getAdapterSelf(Class<?> cls, Object obj) throws NoSuchFieldException, IllegalAccessException {
        return cls.getDeclaredField("self").get(obj);
    }

    public static int[] getArgsToConvert(Class<?>[] clsArr) {
        int i = 0;
        for (int i2 = 0; i2 != clsArr.length; i2++) {
            if (!clsArr[i2].isPrimitive()) {
                i++;
            }
        }
        if (i == 0) {
            return null;
        }
        int[] iArr = new int[i];
        int i3 = 0;
        for (int i4 = 0; i4 != clsArr.length; i4++) {
            if (!clsArr[i4].isPrimitive()) {
                iArr[i3] = i4;
                i3++;
            }
        }
        return iArr;
    }

    public static Function getFunction(Scriptable scriptable, String str) {
        Object property = ScriptableObject.getProperty(scriptable, str);
        if (property == Scriptable.NOT_FOUND) {
            return null;
        }
        if (property instanceof Function) {
            return (Function) property;
        }
        throw ScriptRuntime.notFunctionError(property, str);
    }

    private static String getMethodSignature(Method method, Class<?>[] clsArr) {
        StringBuilder sb = new StringBuilder();
        appendMethodSignature(clsArr, method.getReturnType(), sb);
        return sb.toString();
    }

    private static ObjToIntMap getObjectFunctionNames(Scriptable scriptable) {
        Object[] propertyIds = ScriptableObject.getPropertyIds(scriptable);
        ObjToIntMap objToIntMap = new ObjToIntMap(propertyIds.length);
        for (int i = 0; i != propertyIds.length; i++) {
            Object obj = propertyIds[i];
            if (obj instanceof String) {
                String str = (String) obj;
                Object property = ScriptableObject.getProperty(scriptable, str);
                if (property instanceof Function) {
                    int int32 = ScriptRuntime.toInt32(ScriptableObject.getProperty((Function) property, "length"));
                    if (int32 < 0) {
                        int32 = 0;
                    }
                    objToIntMap.put(str, int32);
                }
            }
        }
        return objToIntMap;
    }

    public static Method[] getOverridableMethods(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
            appendOverridableMethods(cls2, arrayList, hashSet);
        }
        while (cls != null) {
            for (Class<?> cls3 : cls.getInterfaces()) {
                appendOverridableMethods(cls3, arrayList, hashSet);
            }
            cls = cls.getSuperclass();
        }
        return (Method[]) arrayList.toArray(new Method[arrayList.size()]);
    }

    public static void init(Context context, Scriptable scriptable, boolean z) {
        IdFunctionObject idFunctionObject = new IdFunctionObject(new JavaAdapter(), FTAG, 1, "JavaAdapter", 1, scriptable);
        idFunctionObject.markAsConstructor(null);
        if (z) {
            idFunctionObject.sealObject();
        }
        idFunctionObject.exportAsScopeProperty();
    }

    public static Object js_createAdapter(Context context, Scriptable scriptable, Object[] objArr) {
        Object newInstance;
        int length = objArr.length;
        if (length != 0) {
            int i = 0;
            while (i < length - 1) {
                Object obj = objArr[i];
                if (obj instanceof NativeObject) {
                    break;
                } else if (obj instanceof NativeJavaClass) {
                    i++;
                } else {
                    throw ScriptRuntime.typeError2("msg.not.java.class.arg", String.valueOf(i), ScriptRuntime.toString(obj));
                }
            }
            Class[] clsArr = new Class[i];
            Class<?> cls = null;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Class<?> classObject = ((NativeJavaClass) objArr[i3]).getClassObject();
                if (!classObject.isInterface()) {
                    if (cls == null) {
                        cls = classObject;
                    } else {
                        throw ScriptRuntime.typeError2("msg.only.one.super", cls.getName(), classObject.getName());
                    }
                } else {
                    clsArr[i2] = classObject;
                    i2++;
                }
            }
            if (cls == null) {
                cls = ScriptRuntime.ObjectClass;
            }
            Class[] clsArr2 = new Class[i2];
            System.arraycopy(clsArr, 0, clsArr2, 0, i2);
            Scriptable ensureScriptable = ScriptableObject.ensureScriptable(objArr[i]);
            Class<?> adapterClass = getAdapterClass(scriptable, cls, clsArr2, ensureScriptable);
            int i4 = length - i;
            int i5 = i4 - 1;
            try {
                if (i5 > 0) {
                    Object[] objArr2 = new Object[i4 + 1];
                    objArr2[0] = ensureScriptable;
                    objArr2[1] = context.getFactory();
                    System.arraycopy(objArr, i + 1, objArr2, 2, i5);
                    NativeJavaMethod nativeJavaMethod = new NativeJavaClass(scriptable, adapterClass, true).members.ctors;
                    int findCachedFunction = nativeJavaMethod.findCachedFunction(context, objArr2);
                    if (findCachedFunction >= 0) {
                        newInstance = NativeJavaClass.constructInternal(objArr2, nativeJavaMethod.methods[findCachedFunction]);
                    } else {
                        throw Context.reportRuntimeError2("msg.no.java.ctor", adapterClass.getName(), NativeJavaMethod.scriptSignature(objArr));
                    }
                } else {
                    newInstance = adapterClass.getConstructor(ScriptRuntime.ScriptableClass, ScriptRuntime.ContextFactoryClass).newInstance(ensureScriptable, context.getFactory());
                }
                Object adapterSelf = getAdapterSelf(adapterClass, newInstance);
                if (adapterSelf instanceof Wrapper) {
                    Object unwrap = ((Wrapper) adapterSelf).unwrap();
                    if (unwrap instanceof Scriptable) {
                        if (unwrap instanceof ScriptableObject) {
                            ScriptRuntime.setObjectProtoAndParent((ScriptableObject) unwrap, scriptable);
                        }
                        return unwrap;
                    }
                }
                return adapterSelf;
            } catch (Exception e) {
                throw Context.throwAsScriptRuntimeEx(e);
            }
        }
        throw ScriptRuntime.typeError0("msg.adapter.zero.args");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$callMethod$0(Scriptable scriptable, Scriptable scriptable2, Function function, Object[] objArr, long j, Context context) {
        return doCall(context, scriptable, scriptable2, function, objArr, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScriptableObject lambda$runScript$1(Script script, Context context) {
        ScriptableObject global = ScriptRuntime.getGlobal(context);
        script.exec(context, global);
        return global;
    }

    public static Class<?> loadAdapterClass(String str, byte[] bArr) {
        ProtectionDomain scriptProtectionDomain;
        Class<?> staticSecurityDomainClass = SecurityController.getStaticSecurityDomainClass();
        if (staticSecurityDomainClass == CodeSource.class || staticSecurityDomainClass == ProtectionDomain.class) {
            scriptProtectionDomain = SecurityUtilities.getScriptProtectionDomain();
            if (scriptProtectionDomain == null) {
                scriptProtectionDomain = JavaAdapter.class.getProtectionDomain();
            }
            if (staticSecurityDomainClass == CodeSource.class) {
                if (scriptProtectionDomain != null) {
                    scriptProtectionDomain = scriptProtectionDomain.getCodeSource();
                }
            }
            GeneratedClassLoader createLoader = SecurityController.createLoader(null, scriptProtectionDomain);
            Class<?> defineClass = createLoader.defineClass(str, bArr);
            createLoader.linkClass(defineClass);
            return defineClass;
        }
        scriptProtectionDomain = null;
        GeneratedClassLoader createLoader2 = SecurityController.createLoader(null, scriptProtectionDomain);
        Class<?> defineClass2 = createLoader2.defineClass(str, bArr);
        createLoader2.linkClass(defineClass2);
        return defineClass2;
    }

    public static Object readAdapterObject(Scriptable scriptable, ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        ContextFactory contextFactory;
        Context currentContext = Context.getCurrentContext();
        if (currentContext != null) {
            contextFactory = currentContext.getFactory();
        } else {
            contextFactory = null;
        }
        Class<?> cls = Class.forName((String) objectInputStream.readObject());
        String[] strArr = (String[]) objectInputStream.readObject();
        Class[] clsArr = new Class[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            clsArr[i] = Class.forName(strArr[i]);
        }
        Scriptable scriptable2 = (Scriptable) objectInputStream.readObject();
        Class<?> adapterClass = getAdapterClass(scriptable, cls, clsArr, scriptable2);
        Class<Scriptable> cls2 = ScriptRuntime.ScriptableClass;
        try {
            return adapterClass.getConstructor(ScriptRuntime.ContextFactoryClass, cls2, cls2).newInstance(contextFactory, scriptable2, scriptable);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            throw new ClassNotFoundException(PubnativeInsightCrashModel.ERROR_ADAPTER);
        }
    }

    public static Scriptable runScript(final Script script) {
        return (Scriptable) ContextFactory.getGlobal().call(new ContextAction() { // from class: o.ws3
            @Override // org.mozilla.javascript.ContextAction
            public final Object run(Context context) {
                ScriptableObject lambda$runScript$1;
                lambda$runScript$1 = JavaAdapter.lambda$runScript$1(Script.this, context);
                return lambda$runScript$1;
            }
        });
    }

    public static void writeAdapterObject(Object obj, ObjectOutputStream objectOutputStream) throws IOException {
        Class<?> cls = obj.getClass();
        objectOutputStream.writeObject(cls.getSuperclass().getName());
        Class<?>[] interfaces = cls.getInterfaces();
        String[] strArr = new String[interfaces.length];
        for (int i = 0; i < interfaces.length; i++) {
            strArr[i] = interfaces[i].getName();
        }
        objectOutputStream.writeObject(strArr);
        try {
            objectOutputStream.writeObject(cls.getField("delegee").get(obj));
        } catch (IllegalAccessException | NoSuchFieldException unused) {
            throw new IOException();
        }
    }

    @Override // org.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        if (idFunctionObject.hasTag(FTAG) && idFunctionObject.methodId() == 1) {
            return js_createAdapter(context, scriptable, objArr);
        }
        throw idFunctionObject.unknown();
    }
}
