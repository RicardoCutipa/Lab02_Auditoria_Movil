package com.tencent.shadow.core.loader.classloaders;
/* compiled from: CombineClassLoader.kt */
/* loaded from: classes.dex */
public final class CombineClassLoader extends ClassLoader {
    private final ClassLoader[] classLoaders;

    public CombineClassLoader(ClassLoader[] classLoaderArr, ClassLoader classLoader) {
        super(classLoader);
        this.classLoaders = classLoaderArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
        if (r0 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
        throw r1;
     */
    @Override // java.lang.ClassLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Class<?> loadClass(java.lang.String r6, boolean r7) {
        /*
            r5 = this;
            java.lang.Class r0 = r5.findLoadedClass(r6)
            java.lang.ClassNotFoundException r1 = new java.lang.ClassNotFoundException
            r1.<init>(r6)
            if (r0 != 0) goto L36
            java.lang.Class r0 = super.loadClass(r6, r7)     // Catch: java.lang.ClassNotFoundException -> L10
            goto L14
        L10:
            r7 = move-exception
            r1.addSuppressed(r7)
        L14:
            if (r0 != 0) goto L36
            java.lang.ClassLoader[] r7 = r5.classLoaders
            int r2 = r7.length
            r3 = 0
        L1a:
            if (r3 >= r2) goto L32
            r4 = r7[r3]
            java.lang.Class r4 = r4.loadClass(r6)     // Catch: java.lang.ClassNotFoundException -> L2b
            if (r4 == 0) goto L26
            r0 = r4
            goto L32
        L26:
            y4.f.i()     // Catch: java.lang.ClassNotFoundException -> L2b
            r4 = 0
            throw r4     // Catch: java.lang.ClassNotFoundException -> L2b
        L2b:
            r4 = move-exception
            r1.addSuppressed(r4)
            int r3 = r3 + 1
            goto L1a
        L32:
            if (r0 == 0) goto L35
            goto L36
        L35:
            throw r1
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.shadow.core.loader.classloaders.CombineClassLoader.loadClass(java.lang.String, boolean):java.lang.Class");
    }
}
