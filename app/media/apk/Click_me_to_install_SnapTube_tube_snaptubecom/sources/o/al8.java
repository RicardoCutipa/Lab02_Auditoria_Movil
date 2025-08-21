package o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.chad.library.adapter.base.util.AdapterUtilsKt;
import com.dayuwuxian.safebox.R$layout;
import com.dayuwuxian.safebox.adapter.viewholder.MediaViewHolder;
import com.dayuwuxian.safebox.bean.MediaFile;
import java.util.ArrayList;
import o.km7;
/* loaded from: classes2.dex */
public final class al8 extends BaseItemBinder {
    public final km7.b a;

    public al8(km7.b bVar) {
        cr3.f(bVar, "multiSelectorOwner");
        this.a = bVar;
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: a */
    public void convert(MediaViewHolder mediaViewHolder, MediaFile mediaFile) {
        cr3.f(mediaViewHolder, "holder");
        cr3.f(mediaFile, "data");
        mediaViewHolder.y(mediaFile, null, new ArrayList());
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: b */
    public MediaViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        View itemView = AdapterUtilsKt.getItemView(viewGroup, R$layout.item_media_file_image);
        Context context = viewGroup.getContext();
        cr3.d(context, "null cannot be cast to non-null type com.dayuwuxian.safebox.interfaces.VaultModelProvider");
        return new MediaViewHolder(itemView, this.a.S(), ((qk8) context).A(), null, 8, null);
    }
}
