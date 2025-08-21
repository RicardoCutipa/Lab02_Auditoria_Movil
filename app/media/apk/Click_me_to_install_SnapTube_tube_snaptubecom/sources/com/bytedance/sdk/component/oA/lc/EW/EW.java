package com.bytedance.sdk.component.oA.lc.EW;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.io.File;
/* loaded from: classes.dex */
public class EW implements com.bytedance.sdk.component.oA.NP, Cloneable {
    private static volatile com.bytedance.sdk.component.oA.NP bTk;
    private long EW;
    private int NP;
    private boolean Zd;
    private boolean lc;
    private File oA;

    public EW(int i, long j, File file) {
        this(i, j, i != 0, j != 0, file);
    }

    private static long dZO() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    public static com.bytedance.sdk.component.oA.NP oIF() {
        return bTk;
    }

    @Override // com.bytedance.sdk.component.oA.NP
    public long EW() {
        return this.EW;
    }

    @Override // com.bytedance.sdk.component.oA.NP
    public int NP() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.oA.NP
    public boolean Zd() {
        return this.Zd;
    }

    @Override // com.bytedance.sdk.component.oA.NP
    public boolean bTk() {
        return true;
    }

    @Override // com.bytedance.sdk.component.oA.NP
    public boolean lc() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.component.oA.NP
    public File oA() {
        return this.oA;
    }

    public EW(int i, long j, boolean z, boolean z2, File file) {
        this.EW = j;
        this.NP = i;
        this.lc = z;
        this.Zd = z2;
        this.oA = file;
    }

    public static void EW(Context context, com.bytedance.sdk.component.oA.NP np) {
        if (np != null) {
            bTk = np;
        } else {
            bTk = EW(new File(context.getCacheDir(), AppearanceType.IMAGE));
        }
    }

    public static com.bytedance.sdk.component.oA.NP EW(File file) {
        int min;
        long min2;
        file.mkdirs();
        if (bTk == null) {
            min = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 31457280);
            min2 = Math.min(dZO() / 16, 41943040L);
        } else {
            min = Math.min(bTk.NP() / 2, 31457280);
            min2 = Math.min(bTk.EW() / 2, 41943040L);
        }
        return new EW(Math.max(min, 26214400), Math.max(min2, 20971520L), file);
    }
}
