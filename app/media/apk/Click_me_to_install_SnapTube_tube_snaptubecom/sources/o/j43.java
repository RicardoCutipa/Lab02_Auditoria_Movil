package o;

import com.google.android.exoplayer2.offline.FilterableManifest;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public abstract class j43 implements FilterableManifest {
    public final String a;
    public final List b;
    public final boolean c;

    public j43(String str, List list, boolean z) {
        this.a = str;
        this.b = Collections.unmodifiableList(list);
        this.c = z;
    }
}
