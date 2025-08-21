package com.bytedance.sdk.component.adexpress.EW.NP;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.EW.lc.EW;
import com.bytedance.sdk.component.utils.PVN;
import com.bytedance.sdk.component.utils.ypP;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class lc {
    public abstract File EW();

    public boolean EW(Map<String, com.bytedance.sdk.component.adexpress.EW.lc.EW> map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        for (String str : map.keySet()) {
            com.bytedance.sdk.component.adexpress.EW.lc.EW ew = map.get(str);
            if (ew != null && !EW(ew.bTk())) {
                return false;
            }
        }
        return true;
    }

    public List<EW.C0105EW> NP(com.bytedance.sdk.component.adexpress.EW.lc.EW ew, com.bytedance.sdk.component.adexpress.EW.lc.EW ew2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (ew2 != null && !ew2.bTk().isEmpty()) {
            if (ew.bTk().isEmpty()) {
                arrayList.addAll(ew2.bTk());
            } else {
                for (EW.C0105EW c0105ew : ew.bTk()) {
                    if (!ew2.bTk().contains(c0105ew) && c0105ew != null && c0105ew.EW() != null && c0105ew.NP() != null) {
                        arrayList2.add(c0105ew);
                    }
                }
                for (EW.C0105EW c0105ew2 : ew2.bTk()) {
                    if (!ew.bTk().contains(c0105ew2)) {
                        arrayList.add(c0105ew2);
                    }
                }
            }
        } else {
            arrayList2.addAll(ew.bTk());
        }
        if (EW(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public void lc(List<EW.C0105EW> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (EW.C0105EW c0105ew : list) {
            File file = new File(EW(), com.bytedance.sdk.component.utils.oA.EW(c0105ew.EW()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean EW(java.util.List<com.bytedance.sdk.component.adexpress.EW.lc.EW.C0105EW> r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L5b
            int r1 = r6.size()
            if (r1 <= 0) goto L5b
            java.io.File r1 = r5.EW()
            if (r1 != 0) goto L10
            goto L5b
        L10:
            java.util.Iterator r6 = r6.iterator()
        L14:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L59
            java.lang.Object r1 = r6.next()
            com.bytedance.sdk.component.adexpress.EW.lc.EW$EW r1 = (com.bytedance.sdk.component.adexpress.EW.lc.EW.C0105EW) r1
            java.lang.String r2 = r1.EW()
            java.lang.String r2 = com.bytedance.sdk.component.utils.oA.EW(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L2f
            return r0
        L2f:
            java.io.File r3 = new java.io.File
            java.io.File r4 = r5.EW()
            r3.<init>(r4, r2)
            java.lang.String r2 = com.bytedance.sdk.component.utils.oA.EW(r3)
            boolean r4 = r3.exists()
            if (r4 == 0) goto L58
            boolean r3 = r3.isFile()
            if (r3 == 0) goto L58
            java.lang.String r3 = r1.NP()
            if (r3 == 0) goto L58
            java.lang.String r1 = r1.NP()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L14
        L58:
            return r0
        L59:
            r6 = 1
            return r6
        L5b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.EW.NP.lc.EW(java.util.List):boolean");
    }

    public static boolean lc(com.bytedance.sdk.component.adexpress.EW.lc.EW ew, com.bytedance.sdk.component.adexpress.EW.lc.EW ew2) {
        if (ew != null) {
            try {
                if (!TextUtils.isEmpty(ew.lc())) {
                    if (ew2 == null) {
                        return false;
                    }
                    if (EW(ew.lc(), ew2.lc())) {
                        return true;
                    }
                    Map<String, com.bytedance.sdk.component.adexpress.EW.lc.EW> EW = ew.EW();
                    Map<String, com.bytedance.sdk.component.adexpress.EW.lc.EW> EW2 = ew2.EW();
                    if (EW.isEmpty()) {
                        return !EW2.isEmpty();
                    } else if (EW2.isEmpty()) {
                        return false;
                    } else {
                        return EW(EW, EW2);
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean EW(com.bytedance.sdk.component.adexpress.EW.lc.EW.NP r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L42
            java.io.File r1 = r4.EW()
            if (r1 != 0) goto La
            goto L42
        La:
            java.util.List r5 = r5.NP()
            if (r5 == 0) goto L40
            int r1 = r5.size()
            if (r1 <= 0) goto L40
            java.util.Iterator r5 = r5.iterator()
        L1a:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L40
            java.lang.Object r1 = r5.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.io.File r2 = new java.io.File
            java.io.File r3 = r4.EW()
            java.lang.Object r1 = r1.first
            java.lang.String r1 = (java.lang.String) r1
            r2.<init>(r3, r1)
            boolean r1 = r2.exists()
            if (r1 == 0) goto L3f
            boolean r1 = r2.isFile()
            if (r1 != 0) goto L1a
        L3f:
            return r0
        L40:
            r5 = 1
            return r5
        L42:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.EW.NP.lc.EW(com.bytedance.sdk.component.adexpress.EW.lc.EW$NP):boolean");
    }

    public void NP(List<EW.C0105EW> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (EW.C0105EW c0105ew : list) {
            File file = new File(EW(), com.bytedance.sdk.component.utils.oA.EW(c0105ew.EW()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public List<EW.C0105EW> EW(com.bytedance.sdk.component.adexpress.EW.lc.EW ew, com.bytedance.sdk.component.adexpress.EW.lc.EW ew2) {
        Map<String, com.bytedance.sdk.component.adexpress.EW.lc.EW> EW = ew.EW();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (EW.size() == 0) {
            if (ew2 != null && ew2.EW().size() != 0) {
                Map<String, com.bytedance.sdk.component.adexpress.EW.lc.EW> EW2 = ew2.EW();
                for (String str : EW2.keySet()) {
                    com.bytedance.sdk.component.adexpress.EW.lc.EW ew3 = EW2.get(str);
                    if (ew3 != null) {
                        arrayList.addAll(ew3.bTk());
                    }
                }
            }
        } else if (ew2 != null && ew2.EW().size() != 0) {
            Map<String, com.bytedance.sdk.component.adexpress.EW.lc.EW> EW3 = ew2.EW();
            for (String str2 : EW.keySet()) {
                com.bytedance.sdk.component.adexpress.EW.lc.EW ew4 = EW.get(str2);
                com.bytedance.sdk.component.adexpress.EW.lc.EW ew5 = EW3.get(str2);
                if (ew5 == null && ew4 != null) {
                    arrayList2.addAll(ew4.bTk());
                } else if (ew4 == null && ew5 != null) {
                    arrayList.addAll(ew5.bTk());
                } else if (ew4 != null) {
                    for (EW.C0105EW c0105ew : ew4.bTk()) {
                        if (c0105ew != null && !ew5.bTk().contains(c0105ew) && c0105ew.NP() != null && c0105ew.EW() != null) {
                            arrayList2.add(c0105ew);
                        }
                    }
                    for (EW.C0105EW c0105ew2 : ew5.bTk()) {
                        if (c0105ew2 != null && !ew4.bTk().contains(c0105ew2)) {
                            arrayList.add(c0105ew2);
                        }
                    }
                }
            }
        } else if (EW.size() != 0) {
            for (String str3 : EW.keySet()) {
                com.bytedance.sdk.component.adexpress.EW.lc.EW ew6 = EW.get(str3);
                if (ew6 != null) {
                    arrayList2.addAll(ew6.bTk());
                }
            }
        }
        if (EW(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public static void NP(File file, com.bytedance.sdk.component.adexpress.EW.lc.EW ew, String str) {
        if (ew == null || file == null) {
            return;
        }
        try {
            new File(file, str).delete();
        } catch (Throwable unused) {
        }
        if (ew.bTk() != null) {
            for (EW.C0105EW c0105ew : ew.bTk()) {
                try {
                    new File(file, com.bytedance.sdk.component.utils.oA.EW(c0105ew.EW())).delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean EW(java.util.List<com.bytedance.sdk.component.adexpress.EW.lc.EW.C0105EW> r8, java.util.List<com.bytedance.sdk.component.adexpress.EW.lc.EW.C0105EW> r9) {
        /*
            r7 = this;
            java.util.Iterator r8 = r8.iterator()
        L4:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r8.next()
            com.bytedance.sdk.component.adexpress.EW.lc.EW$EW r0 = (com.bytedance.sdk.component.adexpress.EW.lc.EW.C0105EW) r0
            java.lang.String r1 = r0.EW()
            java.lang.String r2 = com.bytedance.sdk.component.utils.oA.EW(r1)
            java.io.File r3 = new java.io.File
            java.io.File r4 = r7.EW()
            r3.<init>(r4, r2)
            java.io.File r4 = new java.io.File
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            java.lang.String r6 = ".tmp"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            boolean r5 = r3.exists()
            if (r5 == 0) goto L42
            r3.delete()     // Catch: java.lang.Throwable -> L41
            goto L42
        L41:
        L42:
            boolean r3 = r4.exists()
            if (r3 == 0) goto L4d
            r4.delete()     // Catch: java.lang.Throwable -> L4c
            goto L4d
        L4c:
        L4d:
            com.bytedance.sdk.component.adexpress.EW.EW.EW r3 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW()
            com.bytedance.sdk.component.adexpress.EW.EW.lc r3 = r3.lc()
            com.bytedance.sdk.component.oIF.NP.EW r3 = r3.bTk()
            r3.NP(r1)
            java.io.File r1 = r7.EW()
            java.lang.String r1 = r1.getAbsolutePath()
            r3.EW(r1, r2)
            com.bytedance.sdk.component.oIF.NP r1 = r3.EW()
            r9.add(r0)
            if (r1 == 0) goto L86
            boolean r0 = r1.bTk()
            if (r0 == 0) goto L86
            java.io.File r0 = r1.oA()
            if (r0 == 0) goto L86
            java.io.File r0 = r1.oA()
            boolean r0 = r0.exists()
            if (r0 != 0) goto L4
        L86:
            r7.lc(r9)
            r8 = 0
            return r8
        L8b:
            r8 = 1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.EW.NP.lc.EW(java.util.List, java.util.List):boolean");
    }

    public boolean EW(String str) {
        String EW = com.bytedance.sdk.component.utils.oA.EW(str);
        File absoluteFile = EW().getAbsoluteFile();
        File file = new File(absoluteFile, EW + ".zip");
        com.bytedance.sdk.component.oIF.NP.EW bTk = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().bTk();
        bTk.NP(str);
        bTk.EW(file.getParent(), file.getName());
        com.bytedance.sdk.component.oIF.NP EW2 = bTk.EW();
        if (EW2.bTk() && EW2.oA() != null && EW2.oA().exists()) {
            File oA = EW2.oA();
            try {
                PVN.EW(oA.getAbsolutePath(), file.getParent());
                if (oA.exists()) {
                    oA.delete();
                    return true;
                }
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public void EW(int i) {
        if (com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().Zd() != null) {
            com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().Zd().EW(i);
        }
    }

    public static void EW(File file, com.bytedance.sdk.component.adexpress.EW.lc.EW ew, String str) {
        FileOutputStream fileOutputStream;
        if (ew == null) {
            return;
        }
        String seu = ew.seu();
        if (TextUtils.isEmpty(seu)) {
            return;
        }
        File file2 = new File(file, str);
        File file3 = new File(file2 + ".tmp");
        if (file3.exists()) {
            file3.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file3);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(seu.getBytes("utf-8"));
            if (file2.exists()) {
                file2.delete();
            }
            file3.renameTo(file2);
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            try {
                ypP.EW("PlayComponentEngineCacheManager", "version save error3", th);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused2) {
                    }
                }
            } catch (Throwable th3) {
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th3;
            }
        }
    }

    private static boolean EW(Map<String, com.bytedance.sdk.component.adexpress.EW.lc.EW> map, Map<String, com.bytedance.sdk.component.adexpress.EW.lc.EW> map2) {
        if (map.size() != map2.size()) {
            return true;
        }
        for (String str : map2.keySet()) {
            com.bytedance.sdk.component.adexpress.EW.lc.EW ew = map.get(str);
            if (ew == null) {
                return true;
            }
            com.bytedance.sdk.component.adexpress.EW.lc.EW ew2 = map2.get(str);
            if (ew2 == null) {
                return false;
            }
            if (EW(ew.lc(), ew2.lc())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean EW(java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "\\."
            java.lang.String[] r7 = r7.split(r0)
            java.lang.String[] r6 = r6.split(r0)
            int r0 = r7.length
            int r1 = r6.length
            int r0 = java.lang.Math.min(r0, r1)
            r1 = 0
            r2 = 0
        L12:
            if (r2 >= r0) goto L42
            r3 = r7[r2]
            int r3 = r3.length()
            r4 = r6[r2]
            int r4 = r4.length()
            int r3 = r3 - r4
            r4 = 1
            if (r3 != 0) goto L3f
            r3 = r7[r2]
            r5 = r6[r2]
            int r3 = r3.compareTo(r5)
            if (r3 <= 0) goto L2f
            return r4
        L2f:
            if (r3 >= 0) goto L32
            return r1
        L32:
            int r3 = r0 + (-1)
            if (r2 != r3) goto L3c
            int r7 = r7.length
            int r6 = r6.length
            if (r7 <= r6) goto L3b
            return r4
        L3b:
            return r1
        L3c:
            int r2 = r2 + 1
            goto L12
        L3f:
            if (r3 <= 0) goto L42
            return r4
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.EW.NP.lc.EW(java.lang.String, java.lang.String):boolean");
    }

    @Deprecated
    public static boolean EW(com.bytedance.sdk.component.adexpress.EW.lc.EW ew, String str) {
        if (ew != null) {
            try {
                if (TextUtils.isEmpty(ew.lc())) {
                    return true;
                }
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                return EW(ew.lc(), str);
            } catch (Throwable unused) {
                return false;
            }
        }
        return true;
    }
}
