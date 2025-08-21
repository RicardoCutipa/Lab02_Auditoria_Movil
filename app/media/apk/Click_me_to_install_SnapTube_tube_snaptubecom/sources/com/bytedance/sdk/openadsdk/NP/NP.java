package com.bytedance.sdk.openadsdk.NP;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
/* loaded from: classes.dex */
public class NP extends EW {
    private int NP;
    private volatile boolean Zd;
    private int lc;

    public NP(int i, int i2) {
        this.NP = 15;
        this.lc = 3;
        if (i > 0) {
            this.NP = i;
            this.lc = i2;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    private void Zd(List<File> list) {
        long NP;
        int size;
        boolean EW;
        if (list != null) {
            try {
                if (list.size() == 0 || (EW = EW((NP = NP(list)), (size = list.size())))) {
                    return;
                }
                TreeMap treeMap = new TreeMap();
                for (File file : list) {
                    treeMap.put(Long.valueOf(file.lastModified()), file);
                }
                for (Map.Entry entry : treeMap.entrySet()) {
                    if (entry != null && !EW) {
                        ((Long) entry.getKey()).longValue();
                        File file2 = (File) entry.getValue();
                        long length = file2.length();
                        if (file2.delete()) {
                            size--;
                            NP -= length;
                        }
                        if (EW(file2, NP, size)) {
                            return;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void lc(List<File> list) {
        long NP = NP(list);
        int size = list.size();
        if (!EW(NP, size)) {
            for (File file : list) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    NP -= length;
                }
                if (EW(file, NP, size)) {
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.NP.EW
    public boolean EW(long j, int i) {
        return i <= this.NP;
    }

    @Override // com.bytedance.sdk.openadsdk.NP.EW
    public boolean EW(File file, long j, int i) {
        return i <= this.lc;
    }

    @Override // com.bytedance.sdk.openadsdk.NP.EW
    public void EW(List<File> list) {
        if (this.Zd) {
            Zd(list);
            this.Zd = false;
            return;
        }
        lc(list);
    }

    public NP(int i, int i2, boolean z) {
        this.NP = 15;
        this.lc = 3;
        if (i > 0) {
            this.NP = i;
            this.lc = i2;
            this.Zd = z;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }
}
