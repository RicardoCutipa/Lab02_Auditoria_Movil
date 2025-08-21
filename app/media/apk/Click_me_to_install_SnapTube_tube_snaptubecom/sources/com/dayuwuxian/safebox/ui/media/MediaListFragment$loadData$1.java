package com.dayuwuxian.safebox.ui.media;

import com.dayuwuxian.safebox.bean.MediaFile;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.dd8;
import o.k31;
import o.tm4;
import o.vu2;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/dayuwuxian/safebox/bean/MediaFile;", "it", "Lo/dd8;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class MediaListFragment$loadData$1 extends Lambda implements vu2 {
    final /* synthetic */ boolean $loading;
    final /* synthetic */ MediaListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaListFragment$loadData$1(MediaListFragment mediaListFragment, boolean z) {
        super(1);
        this.this$0 = mediaListFragment;
        this.$loading = z;
    }

    public static final void b(MediaListFragment mediaListFragment, List list, boolean z) {
        cr3.f(mediaListFragment, "this$0");
        mediaListFragment.V3(list, z);
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((List) obj);
        return dd8.a;
    }

    public final void invoke(@Nullable final List<MediaFile> list) {
        if (k31.n()) {
            return;
        }
        tm4 A3 = this.this$0.A3();
        final MediaListFragment mediaListFragment = this.this$0;
        final boolean z = this.$loading;
        A3.D(list, new Runnable() { // from class: com.dayuwuxian.safebox.ui.media.a
            @Override // java.lang.Runnable
            public final void run() {
                MediaListFragment$loadData$1.b(MediaListFragment.this, list, z);
            }
        });
    }
}
