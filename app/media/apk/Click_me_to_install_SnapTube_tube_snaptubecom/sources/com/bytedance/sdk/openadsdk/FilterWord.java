package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class FilterWord {
    private String EW;
    private String NP;
    private List<FilterWord> Zd;
    private boolean lc;

    public FilterWord(String str, String str2) {
        this.EW = str;
        this.NP = str2;
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.Zd == null) {
            this.Zd = new ArrayList();
        }
        this.Zd.add(filterWord);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof FilterWord) {
            FilterWord filterWord = (FilterWord) obj;
            if (filterWord.getId().equals(getId()) && filterWord.getName().equals(getName())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public String getId() {
        return this.EW;
    }

    public boolean getIsSelected() {
        return this.lc;
    }

    public String getName() {
        return this.NP;
    }

    public List<FilterWord> getOptions() {
        return this.Zd;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.Zd;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.EW) && !TextUtils.isEmpty(this.NP)) {
            return true;
        }
        return false;
    }

    public void setId(String str) {
        this.EW = str;
    }

    public void setIsSelected(boolean z) {
        this.lc = z;
    }

    public void setName(String str) {
        this.NP = str;
    }

    public FilterWord() {
    }
}
