package o;

import android.app.Activity;
import android.support.v4.media.session.MediaControllerCompat;
import com.snaptube.util.ProductionEnv;
import kotlin.Result;
/* loaded from: classes4.dex */
public abstract class z5 {
    public static final MediaControllerCompat a(Activity activity) {
        cr3.f(activity, "<this>");
        return MediaControllerCompat.getMediaController(activity);
    }

    public static final void b(Activity activity, int i) {
        Object m508constructorimpl;
        cr3.f(activity, "<this>");
        try {
            Result.a aVar = Result.Companion;
            activity.setRequestedOrientation(i);
            m508constructorimpl = Result.m508constructorimpl(dd8.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
        }
        Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(m508constructorimpl);
        if (m511exceptionOrNullimpl != null) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", m511exceptionOrNullimpl);
        }
    }
}
