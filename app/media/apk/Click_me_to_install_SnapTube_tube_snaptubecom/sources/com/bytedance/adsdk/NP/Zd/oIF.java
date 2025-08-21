package com.bytedance.adsdk.NP.Zd;

import android.util.Pair;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class oIF {
    private final oA EW;

    public oIF(oA oAVar) {
        this.EW = oAVar;
    }

    private File NP(String str) throws FileNotFoundException {
        File file = new File(EW(), EW(str, lc.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(EW(), EW(str, lc.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    @WorkerThread
    public Pair<lc, InputStream> EW(String str) {
        lc lcVar;
        try {
            File NP = NP(str);
            if (NP == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(NP);
            if (NP.getAbsolutePath().endsWith(".zip")) {
                lcVar = lc.ZIP;
            } else {
                lcVar = lc.JSON;
            }
            NP.getAbsolutePath();
            return new Pair<>(lcVar, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public File EW(String str, InputStream inputStream, lc lcVar) throws IOException {
        File file = new File(EW(), EW(str, lcVar, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return file;
                }
            }
        } finally {
            inputStream.close();
        }
    }

    public void EW(String str, lc lcVar) {
        File file = new File(EW(), EW(str, lcVar, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean renameTo = file.renameTo(file2);
        file2.toString();
        if (renameTo) {
            return;
        }
        file.getAbsolutePath();
        file2.getAbsolutePath();
    }

    private File EW() {
        File EW = this.EW.EW();
        if (EW.isFile()) {
            EW.delete();
        }
        if (!EW.exists()) {
            EW.mkdirs();
        }
        return EW;
    }

    private static String EW(String str, lc lcVar, boolean z) {
        StringBuilder sb = new StringBuilder("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? lcVar.EW() : lcVar.lc);
        return sb.toString();
    }
}
