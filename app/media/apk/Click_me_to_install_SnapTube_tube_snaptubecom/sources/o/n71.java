package o;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;
/* loaded from: classes2.dex */
public abstract class n71 {
    public static n71 a(CrashlyticsReport crashlyticsReport, String str, File file) {
        return new py(crashlyticsReport, str, file);
    }

    public abstract CrashlyticsReport b();

    public abstract File c();

    public abstract String d();
}
