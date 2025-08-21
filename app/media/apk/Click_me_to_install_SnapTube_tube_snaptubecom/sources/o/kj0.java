package o;

import android.text.Layout;
import com.google.android.exoplayer2.text.Cue;
/* loaded from: classes2.dex */
public final class kj0 extends Cue implements Comparable {
    public final int p;

    public kj0(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3, z, i4);
        this.p = i5;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(kj0 kj0Var) {
        int i = kj0Var.p;
        int i2 = this.p;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        return 0;
    }
}
