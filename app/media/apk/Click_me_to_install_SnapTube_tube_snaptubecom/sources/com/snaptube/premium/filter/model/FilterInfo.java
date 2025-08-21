package com.snaptube.premium.filter.model;

import android.text.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import java.io.Serializable;
import java.util.List;
import o.hj2;
/* loaded from: classes4.dex */
public class FilterInfo implements Serializable {
    public int columnNum;
    public final List<hj2> filterItemInfos;
    public final String name;
    public hj2 selectedItemInfo;

    public FilterInfo(String str, hj2 hj2Var, List<hj2> list) {
        this(str, null, hj2Var, list);
    }

    public FilterInfo setColumnNum(int i) {
        this.columnNum = i;
        return this;
    }

    public FilterInfo(String str, String str2, hj2 hj2Var, List<hj2> list) {
        this.name = str;
        this.filterItemInfos = list;
        list.add(0, new hj2(TextUtils.isEmpty(str2) ? PhoenixApplication.y().getString(R.string.filter_all) : str2, null));
        hj2Var = hj2Var == null ? list.get(0) : hj2Var;
        this.selectedItemInfo = hj2Var;
        hj2Var.b(this);
        for (hj2 hj2Var2 : list) {
            hj2Var2.b(this);
        }
    }
}
