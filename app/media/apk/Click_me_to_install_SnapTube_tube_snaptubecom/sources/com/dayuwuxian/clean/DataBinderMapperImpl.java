package com.dayuwuxian.clean;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.List;
import o.bs3;
import o.cc1;
import o.dc1;
import o.ds3;
import o.fs2;
import o.hs2;
import o.js2;
import o.o5;
import o.xr2;
import o.zr3;
/* loaded from: classes2.dex */
public class DataBinderMapperImpl extends cc1 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(8);
        a = sparseIntArray;
        sparseIntArray.put(R$layout.activity_base, 1);
        sparseIntArray.put(R$layout.fragment_photo_preview, 2);
        sparseIntArray.put(R$layout.fragment_scan_photo_detail, 3);
        sparseIntArray.put(R$layout.fragment_scan_photo_result, 4);
        sparseIntArray.put(R$layout.fragment_scan_photo_similar, 5);
        sparseIntArray.put(R$layout.item_photo_detail, 6);
        sparseIntArray.put(R$layout.item_photo_header, 7);
        sparseIntArray.put(R$layout.item_photo_result, 8);
    }

    @Override // o.cc1
    public List a() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // o.cc1
    public ViewDataBinding b(dc1 dc1Var, View view, int i) {
        int i2 = a.get(i);
        if (i2 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i2) {
                    case 1:
                        if ("layout/activity_base_0".equals(tag)) {
                            return new o5(dc1Var, view);
                        }
                        throw new IllegalArgumentException("The tag for activity_base is invalid. Received: " + tag);
                    case 2:
                        if ("layout/fragment_photo_preview_0".equals(tag)) {
                            return new xr2(dc1Var, view);
                        }
                        throw new IllegalArgumentException("The tag for fragment_photo_preview is invalid. Received: " + tag);
                    case 3:
                        if ("layout/fragment_scan_photo_detail_0".equals(tag)) {
                            return new fs2(dc1Var, view);
                        }
                        throw new IllegalArgumentException("The tag for fragment_scan_photo_detail is invalid. Received: " + tag);
                    case 4:
                        if ("layout/fragment_scan_photo_result_0".equals(tag)) {
                            return new hs2(dc1Var, view);
                        }
                        throw new IllegalArgumentException("The tag for fragment_scan_photo_result is invalid. Received: " + tag);
                    case 5:
                        if ("layout/fragment_scan_photo_similar_0".equals(tag)) {
                            return new js2(dc1Var, view);
                        }
                        throw new IllegalArgumentException("The tag for fragment_scan_photo_similar is invalid. Received: " + tag);
                    case 6:
                        if ("layout/item_photo_detail_0".equals(tag)) {
                            return new zr3(dc1Var, view);
                        }
                        throw new IllegalArgumentException("The tag for item_photo_detail is invalid. Received: " + tag);
                    case 7:
                        if ("layout/item_photo_header_0".equals(tag)) {
                            return new bs3(dc1Var, view);
                        }
                        throw new IllegalArgumentException("The tag for item_photo_header is invalid. Received: " + tag);
                    case 8:
                        if ("layout/item_photo_result_0".equals(tag)) {
                            return new ds3(dc1Var, view);
                        }
                        throw new IllegalArgumentException("The tag for item_photo_result is invalid. Received: " + tag);
                    default:
                        return null;
                }
            }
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
