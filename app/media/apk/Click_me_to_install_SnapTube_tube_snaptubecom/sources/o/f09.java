package o;

import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
/* loaded from: classes.dex */
public class f09 {
    private final WebkitToCompatConverterBoundaryInterface a;

    public f09(@NonNull WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.a = webkitToCompatConverterBoundaryInterface;
    }

    @NonNull
    public wy8 a(@NonNull WebSettings webSettings) {
        return new wy8((WebSettingsBoundaryInterface) lc0.a(WebSettingsBoundaryInterface.class, this.a.convertSettings(webSettings)));
    }
}
