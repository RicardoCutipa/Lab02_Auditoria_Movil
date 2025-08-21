package n1;

import java.util.Collections;
import java.util.List;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class h5 extends f5 {
    public h5(int i6) {
        super(i6);
    }

    @Override // n1.f5
    public final void c() {
        if (!this.f2816d) {
            for (int i6 = 0; i6 < e(); i6++) {
                Map.Entry d2 = d(i6);
                if (((a3) d2.getKey()).d()) {
                    d2.setValue(Collections.unmodifiableList((List) d2.getValue()));
                }
            }
            for (Map.Entry entry : g()) {
                if (((a3) entry.getKey()).d()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.c();
    }
}
