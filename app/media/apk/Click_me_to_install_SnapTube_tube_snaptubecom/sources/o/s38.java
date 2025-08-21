package o;

import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public class s38 {

    /* loaded from: classes3.dex */
    public static final class a {
        public static void b(ClassLoader classLoader, File file) {
            Object obj = u77.a(classLoader, "pathList").get(classLoader);
            Field a = u77.a(obj, "nativeLibraryDirectories");
            File[] fileArr = (File[]) a.get(obj);
            ArrayList arrayList = new ArrayList(fileArr.length + 1);
            arrayList.add(file);
            for (File file2 : fileArr) {
                if (!file.equals(file2)) {
                    arrayList.add(file2);
                }
            }
            a.set(obj, arrayList.toArray(new File[0]));
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public static void b(ClassLoader classLoader, File file) {
            Object obj = u77.a(classLoader, "pathList").get(classLoader);
            List list = (List) u77.a(obj, "nativeLibraryDirectories").get(obj);
            if (list == null) {
                list = new ArrayList(2);
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (file.equals((File) it2.next())) {
                    it2.remove();
                    break;
                }
            }
            list.add(0, file);
            List list2 = (List) u77.a(obj, "systemNativeLibraryDirectories").get(obj);
            if (list2 == null) {
                list2 = new ArrayList(2);
            }
            ArrayList arrayList = new ArrayList(list.size() + list2.size() + 1);
            arrayList.addAll(list);
            arrayList.addAll(list2);
            u77.a(obj, "nativeLibraryPathElements").set(obj, (Object[]) u77.b(obj, "makePathElements", List.class, File.class, List.class).invoke(obj, arrayList, null, new ArrayList()));
        }
    }

    /* loaded from: classes3.dex */
    public static final class c {
        public static void b(ClassLoader classLoader, File file) {
            Object obj = u77.a(classLoader, "pathList").get(classLoader);
            List list = (List) u77.a(obj, "nativeLibraryDirectories").get(obj);
            if (list == null) {
                list = new ArrayList(2);
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (file.equals((File) it2.next())) {
                    it2.remove();
                    break;
                }
            }
            list.add(0, file);
            List list2 = (List) u77.a(obj, "systemNativeLibraryDirectories").get(obj);
            if (list2 == null) {
                list2 = new ArrayList(2);
            }
            ArrayList arrayList = new ArrayList(list.size() + list2.size() + 1);
            arrayList.addAll(list);
            arrayList.addAll(list2);
            u77.a(obj, "nativeLibraryPathElements").set(obj, (Object[]) u77.b(obj, "makePathElements", List.class).invoke(obj, arrayList));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0013, code lost:
        if (r2 == 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(java.lang.ClassLoader r3, java.io.File r4) {
        /*
            if (r4 == 0) goto L2e
            boolean r0 = r4.exists()
            if (r0 != 0) goto L9
            goto L2e
        L9:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 25
            if (r0 != r1) goto L15
            int r2 = o.r38.a()
            if (r2 != 0) goto L17
        L15:
            if (r0 <= r1) goto L1f
        L17:
            o.s38.c.a(r3, r4)     // Catch: java.lang.Throwable -> L1b
            goto L2e
        L1b:
            o.s38.b.a(r3, r4)
            goto L2e
        L1f:
            r1 = 23
            if (r0 < r1) goto L2b
            o.s38.b.a(r3, r4)     // Catch: java.lang.Throwable -> L27
            goto L2e
        L27:
            o.s38.a.a(r3, r4)
            goto L2e
        L2b:
            o.s38.a.a(r3, r4)
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.s38.a(java.lang.ClassLoader, java.io.File):void");
    }
}
