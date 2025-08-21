package com.snaptube.premium.localplay;

import android.support.v4.media.session.MediaSessionCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import o.dd8;
import o.tu2;
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo/dd8;", "invoke", "()V", "<no name provided>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class LocalPlayerController$findNextExistMediaId$nextIndexPlus$1 extends Lambda implements tu2 {
    final /* synthetic */ Ref$IntRef $nextIndex;
    final /* synthetic */ List<MediaSessionCompat.QueueItem> $this_findNextExistMediaId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalPlayerController$findNextExistMediaId$nextIndexPlus$1(Ref$IntRef ref$IntRef, List<MediaSessionCompat.QueueItem> list) {
        super(0);
        this.$nextIndex = ref$IntRef;
        this.$this_findNextExistMediaId = list;
    }

    @Override // o.tu2
    public /* bridge */ /* synthetic */ Object invoke() {
        m145invoke();
        return dd8.a;
    }

    /* renamed from: invoke  reason: collision with other method in class */
    public final void m145invoke() {
        Ref$IntRef ref$IntRef = this.$nextIndex;
        int i = ref$IntRef.element + 1;
        ref$IntRef.element = i;
        if (i > this.$this_findNextExistMediaId.size() - 1) {
            this.$nextIndex.element = 0;
        }
    }
}
