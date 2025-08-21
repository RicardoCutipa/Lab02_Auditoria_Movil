package com.bytedance.boost_multidex;

import android.content.SharedPreferences;
import c.b;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipFile;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class DexLoader {
    public ElementConstructor mElementConstructor;

    /* loaded from: classes.dex */
    public interface ElementConstructor {
        Object newInstance(File file, Object obj);
    }

    /* loaded from: classes.dex */
    public static class ICSElementConstructor implements ElementConstructor {
        private final Constructor<?> mConstructor;

        public ICSElementConstructor(Class<?> cls) {
            Constructor<?> constructor = cls.getConstructor(File.class, ZipFile.class, DexFile.class);
            this.mConstructor = constructor;
            constructor.setAccessible(true);
        }

        @Override // com.bytedance.boost_multidex.DexLoader.ElementConstructor
        public Object newInstance(File file, Object obj) {
            return this.mConstructor.newInstance(file, null, obj);
        }
    }

    /* loaded from: classes.dex */
    public static class JBMR11ElementConstructor implements ElementConstructor {
        private final Constructor<?> mConstructor;

        public JBMR11ElementConstructor(Class<?> cls) {
            Constructor<?> constructor = cls.getConstructor(File.class, File.class, DexFile.class);
            this.mConstructor = constructor;
            constructor.setAccessible(true);
        }

        @Override // com.bytedance.boost_multidex.DexLoader.ElementConstructor
        public Object newInstance(File file, Object obj) {
            return this.mConstructor.newInstance(file, null, obj);
        }
    }

    /* loaded from: classes.dex */
    public static class JBMR2ElementConstructor implements ElementConstructor {
        private final Constructor<?> mConstructor;

        public JBMR2ElementConstructor(Class<?> cls) {
            Constructor<?> constructor = cls.getConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
            this.mConstructor = constructor;
            constructor.setAccessible(true);
        }

        @Override // com.bytedance.boost_multidex.DexLoader.ElementConstructor
        public Object newInstance(File file, Object obj) {
            return this.mConstructor.newInstance(file, Boolean.FALSE, null, obj);
        }
    }

    /* loaded from: classes.dex */
    public static class KKElementConstructor implements ElementConstructor {
        private final Constructor<?> mConstructor;

        public KKElementConstructor(Class<?> cls) {
            Constructor<?> findConstructor = Utility.findConstructor(cls, File.class, Boolean.TYPE, File.class, DexFile.class);
            this.mConstructor = findConstructor;
            findConstructor.setAccessible(true);
        }

        @Override // com.bytedance.boost_multidex.DexLoader.ElementConstructor
        public Object newInstance(File file, Object obj) {
            return this.mConstructor.newInstance(file, Boolean.FALSE, null, obj);
        }
    }

    /* loaded from: classes.dex */
    public static class V14 extends DexLoader {
        private V14() {
            ElementConstructor elementConstructor;
            try {
                Class<?> cls = Class.forName("dalvik.system.DexPathList$Element");
                try {
                    elementConstructor = new ICSElementConstructor(cls);
                } catch (Exception unused) {
                    elementConstructor = null;
                }
                if (elementConstructor == null) {
                    try {
                        elementConstructor = new JBMR11ElementConstructor(cls);
                    } catch (Exception unused2) {
                    }
                }
                if (elementConstructor == null) {
                    try {
                        elementConstructor = new JBMR2ElementConstructor(cls);
                    } catch (Exception unused3) {
                    }
                }
                this.mElementConstructor = elementConstructor;
            } catch (Exception e) {
                Monitor.get().logError("can not find DexPathList$Element", e);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class V19 extends DexLoader {
        private V19() {
            try {
                this.mElementConstructor = new KKElementConstructor(Class.forName("dalvik.system.DexPathList$Element"));
            } catch (Throwable th) {
                Monitor.get().logError("fail to get Element constructor", th);
            }
        }
    }

    public static DexLoader create(int i6) {
        if (i6 >= 19) {
            return new V19();
        }
        if (i6 >= 14) {
            return new V14();
        }
        throw new UnsupportedOperationException("only support SDK_INT >= 14, give up when < 14");
    }

    private Object[] makeDexElements(List<DexHolder> list, SharedPreferences sharedPreferences) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            DexHolder dexHolder = list.get(i6);
            Object dexListElement = dexHolder.toDexListElement(this.mElementConstructor);
            while (dexListElement == null && dexHolder != null) {
                Monitor monitor = Monitor.get();
                StringBuilder c6 = b.c("Load faster dex in holder ");
                c6.append(dexHolder.toString());
                monitor.logWarning(c6.toString());
                dexHolder = dexHolder.toFasterHolder(sharedPreferences);
                if (dexHolder != null) {
                    dexListElement = dexHolder.toDexListElement(this.mElementConstructor);
                }
            }
            if (dexListElement != null) {
                Monitor monitor2 = Monitor.get();
                StringBuilder c7 = b.c("Load dex in holder ");
                c7.append(dexHolder.toString());
                monitor2.logInfo(c7.toString());
                list.set(i6, dexHolder);
                arrayList.add(dexListElement);
                String obj = dexHolder.toString();
                Result.get().addDexInfo(obj);
                Monitor monitor3 = Monitor.get();
                monitor3.logInfo("Add info: " + obj);
            } else {
                throw new RuntimeException("Fail to load dex, index is " + i6);
            }
        }
        return arrayList.toArray();
    }

    public void install(ClassLoader classLoader, List<DexHolder> list, SharedPreferences sharedPreferences) {
        Utility.expandFieldArray(Utility.findFieldRecursively(classLoader.getClass(), "pathList").get(classLoader), "dexElements", makeDexElements(list, sharedPreferences));
    }

    public void install(ClassLoader classLoader, List<DexHolder> list) {
        Object obj = Utility.findFieldRecursively(classLoader.getClass(), "pathList").get(classLoader);
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            DexHolder dexHolder = list.get(i6);
            arrayList.add(dexHolder.toDexListElement(this.mElementConstructor));
            Monitor monitor = Monitor.get();
            StringBuilder c6 = b.c("Install holder: ");
            c6.append(dexHolder.getClass().getName());
            c6.append(", index ");
            c6.append(i6);
            monitor.logInfo(c6.toString());
        }
        Utility.expandFieldArray(obj, "dexElements", arrayList.toArray());
    }
}
