package o;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
/* loaded from: classes2.dex */
public abstract class qd1 {
    public static final String a(long j) {
        String format = new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault()).format(new Date(j));
        cr3.e(format, "simpleDateFormat.format(date)");
        return format;
    }
}
