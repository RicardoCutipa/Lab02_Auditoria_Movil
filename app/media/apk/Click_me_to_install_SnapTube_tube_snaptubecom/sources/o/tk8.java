package o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.chad.library.adapter.base.util.AdapterUtilsKt;
import com.dayuwuxian.safebox.R$layout;
import com.dayuwuxian.safebox.adapter.viewholder.AudioVideoViewHolder;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.phoenix.view.SelectItemWrapper;
import com.snaptube.premium.base.ui.R$drawable;
import java.util.ArrayList;
import o.km7;
/* loaded from: classes2.dex */
public final class tk8 extends BaseItemBinder {
    public final km7.b a;

    public tk8(km7.b bVar) {
        cr3.f(bVar, "multiSelectorOwner");
        this.a = bVar;
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: a */
    public void convert(AudioVideoViewHolder audioVideoViewHolder, MediaFile mediaFile) {
        cr3.f(audioVideoViewHolder, "holder");
        cr3.f(mediaFile, "data");
        audioVideoViewHolder.y(mediaFile, null, new ArrayList());
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: b */
    public AudioVideoViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        View itemView = AdapterUtilsKt.getItemView(viewGroup, R$layout.item_media_file);
        Context context = viewGroup.getContext();
        cr3.d(context, "null cannot be cast to non-null type com.dayuwuxian.safebox.interfaces.VaultModelProvider");
        fk8 A = ((qk8) context).A();
        SelectItemWrapper selectItemWrapper = new SelectItemWrapper(viewGroup.getContext(), itemView, this.a.S(), true);
        selectItemWrapper.setSelectViewRes(R$drawable.selector_check_selector);
        return new AudioVideoViewHolder(selectItemWrapper, this.a.S(), A, null, 8, null);
    }
}
