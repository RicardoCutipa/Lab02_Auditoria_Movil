package o;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes4.dex */
public final class xf4 {
    public static final xf4 a = new xf4();

    public final long a(String str) {
        long parseLong;
        cr3.f(str, SiteExtractLog.INFO_TIME);
        String[] strArr = (String[]) StringsKt__StringsKt.C0(wq7.G(wq7.G(str, ":", ".", false, 4, null), ".", "@", false, 4, null), new String[]{"@"}, false, 0, 6, null).toArray(new String[0]);
        if (strArr.length == 3) {
            long parseLong2 = Long.parseLong(strArr[0]);
            long parseLong3 = Long.parseLong(strArr[1]);
            if (strArr[2].length() == 3) {
                parseLong = Long.parseLong(strArr[2]);
            } else {
                parseLong = Long.parseLong(strArr[2]) * 10;
            }
            return (((parseLong2 * 60) + parseLong3) * 1000) + parseLong;
        } else if (strArr.length == 2) {
            return ((Long.parseLong(strArr[0]) * 60) + Long.parseLong(strArr[1])) * 1000;
        } else {
            return 0L;
        }
    }
}
