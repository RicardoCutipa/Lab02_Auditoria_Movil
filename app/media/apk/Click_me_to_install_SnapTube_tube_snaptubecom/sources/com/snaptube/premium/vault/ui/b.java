package com.snaptube.premium.vault.ui;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.List;
import o.cr3;
import o.wu0;
/* loaded from: classes4.dex */
public final class b extends FragmentStateAdapter {
    public final List i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        cr3.f(fragmentActivity, "fa");
        this.i = new ArrayList();
    }

    public final String C(int i) {
        return (String) this.i.get(i);
    }

    public final void D(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        int indexOf = this.i.indexOf(str);
        if (this.i.remove(str)) {
            notifyItemRemoved(indexOf);
        }
    }

    public final void E(List list) {
        cr3.f(list, "pathList");
        this.i.clear();
        this.i.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return ((String) this.i.get(i)).hashCode();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public boolean j(long j) {
        List<String> list = this.i;
        ArrayList arrayList = new ArrayList(wu0.t(list, 10));
        for (String str : list) {
            arrayList.add(Long.valueOf(str.hashCode()));
        }
        return arrayList.contains(Long.valueOf(j));
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment k(int i) {
        return ImagePreviewFragment.i.a((String) this.i.get(i));
    }
}
