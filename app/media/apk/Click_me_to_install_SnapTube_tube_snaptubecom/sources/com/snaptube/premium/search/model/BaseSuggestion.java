package com.snaptube.premium.search.model;

import android.text.Html;
import android.text.TextUtils;
import java.io.Serializable;
/* loaded from: classes4.dex */
public class BaseSuggestion implements Serializable {
    private String query;
    private String type;
    private int weight;

    public String getQuery() {
        if (!TextUtils.isEmpty(this.query)) {
            return Html.fromHtml(this.query).toString();
        }
        return this.query;
    }

    public String getType() {
        return this.type;
    }

    public int getWeight() {
        return this.weight;
    }

    public void setQuery(String str) {
        this.query = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setWeight(int i) {
        this.weight = i;
    }
}
