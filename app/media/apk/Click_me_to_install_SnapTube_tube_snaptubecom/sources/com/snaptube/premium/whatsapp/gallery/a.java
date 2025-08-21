package com.snaptube.premium.whatsapp.gallery;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.snaptube.premium.whatsapp.gallery.GalleryItemFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import o.cr3;
import o.z19;
/* loaded from: classes4.dex */
public final class a extends FragmentStateAdapter {
    public AppCompatActivity i;
    public ArrayList j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity appCompatActivity, ArrayList arrayList) {
        super(appCompatActivity);
        cr3.f(appCompatActivity, "activity");
        cr3.f(arrayList, "cardArrayList");
        this.i = appCompatActivity;
        this.j = arrayList;
    }

    public final Card C(int i) {
        if (i >= 0 && i < getItemCount()) {
            return (Card) this.j.get(i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment k(int i) {
        Card C = C(i);
        int k = z19.k(C);
        GalleryItemFragment.a aVar = GalleryItemFragment.f;
        cr3.c(C);
        return aVar.a(k, C, i);
    }
}
