package o;

import com.google.android.exoplayer2.source.TrackGroup;
import java.util.List;
/* loaded from: classes2.dex */
public final class sm2 extends m70 {
    public final int g;
    public final Object h;

    public sm2(TrackGroup trackGroup, int i, int i2, Object obj) {
        super(trackGroup, i);
        this.g = i2;
        this.h = obj;
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public int getSelectedIndex() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public Object getSelectionData() {
        return this.h;
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public int getSelectionReason() {
        return this.g;
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public void b(long j, long j2, long j3, List list, vk4[] vk4VarArr) {
    }
}
