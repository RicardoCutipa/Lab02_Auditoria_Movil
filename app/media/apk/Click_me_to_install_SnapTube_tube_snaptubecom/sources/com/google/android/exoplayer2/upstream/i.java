package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import o.w36;
/* loaded from: classes2.dex */
public final class i implements a.InterfaceC0227a {
    public final a.InterfaceC0227a a;
    public final PriorityTaskManager b;
    public final int c;

    public i(a.InterfaceC0227a interfaceC0227a, PriorityTaskManager priorityTaskManager, int i) {
        this.a = interfaceC0227a;
        this.b = priorityTaskManager;
        this.c = i;
    }

    @Override // com.google.android.exoplayer2.upstream.a.InterfaceC0227a
    /* renamed from: a */
    public w36 createDataSource() {
        return new w36(this.a.createDataSource(), this.b, this.c);
    }
}
