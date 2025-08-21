package o;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public interface f43 {
    public static final f43 a = new eg1();

    /* loaded from: classes2.dex */
    public static final class a {
        public final Extractor a;
        public final boolean b;
        public final boolean c;

        public a(Extractor extractor, boolean z, boolean z2) {
            this.a = extractor;
            this.b = z;
            this.c = z2;
        }
    }

    a a(Extractor extractor, Uri uri, Format format, List list, o38 o38Var, Map map, mb2 mb2Var);
}
