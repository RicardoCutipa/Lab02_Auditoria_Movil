package o;

import android.content.SharedPreferences;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes4.dex */
public class s77 {
    public static final ExecutorService a = Executors.newSingleThreadExecutor();

    public static void a(SharedPreferences.Editor editor) {
        editor.apply();
    }
}
