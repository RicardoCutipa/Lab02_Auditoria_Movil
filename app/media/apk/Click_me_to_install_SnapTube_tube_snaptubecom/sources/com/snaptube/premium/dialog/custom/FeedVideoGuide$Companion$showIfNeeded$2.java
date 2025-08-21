package com.snaptube.premium.dialog.custom;

import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.trello.rxlifecycle.android.FragmentEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.dd8;
import o.vu2;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/trello/rxlifecycle/android/FragmentEvent;", "kotlin.jvm.PlatformType", "it", "Lo/dd8;", "invoke", "(Lcom/trello/rxlifecycle/android/FragmentEvent;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class FeedVideoGuide$Companion$showIfNeeded$2 extends Lambda implements vu2 {
    final /* synthetic */ MixedListFragment $fragment;
    final /* synthetic */ RecyclerView $recyclerView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedVideoGuide$Companion$showIfNeeded$2(MixedListFragment mixedListFragment, RecyclerView recyclerView) {
        super(1);
        this.$fragment = mixedListFragment;
        this.$recyclerView = recyclerView;
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((FragmentEvent) obj);
        return dd8.a;
    }

    public final void invoke(FragmentEvent fragmentEvent) {
        FeedVideoGuide.h.d(this.$fragment, this.$recyclerView);
    }
}
