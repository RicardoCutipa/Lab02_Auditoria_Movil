package o;

import java.io.File;
import java.io.FilenameFilter;
import kotlin.text.StringsKt__StringsKt;
import snap.clean.boost.fast.security.master.util.WhatsAppStatusScanUtil;
/* loaded from: classes5.dex */
public final class c29 implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        String absolutePath;
        if (file == null || (absolutePath = file.getAbsolutePath()) == null) {
            return true;
        }
        WhatsAppStatusScanUtil.a.b(absolutePath);
        String str2 = xr6.a;
        cr3.e(str2, "FILTER_LOCK_PATH");
        if (!StringsKt__StringsKt.R(absolutePath, str2, false, 2, null)) {
            return true;
        }
        hr0.c(absolutePath);
        return false;
    }
}
