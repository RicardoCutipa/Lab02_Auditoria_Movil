package com.snaptube.premium;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.List;
import o.cc1;
import o.dc1;
/* loaded from: classes2.dex */
public class DataBinderMapperImpl extends cc1 {
    public static final SparseIntArray a = new SparseIntArray(0);

    @Override // o.cc1
    public List a() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.dayuwuxian.clean.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // o.cc1
    public ViewDataBinding b(dc1 dc1Var, View view, int i) {
        if (a.get(i) > 0 && view.getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override // o.cc1
    public ViewDataBinding c(dc1 dc1Var, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || a.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
