package com.snaptube.premium.search.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class BaseSuggestions implements Serializable {
    public List<BaseSuggestion> suggestions;

    public List<BaseSuggestion> getSuggestions() {
        return this.suggestions;
    }

    public List<String> getSuggestionsStringList() {
        ArrayList arrayList = new ArrayList();
        List<BaseSuggestion> list = this.suggestions;
        if (list != null) {
            for (BaseSuggestion baseSuggestion : list) {
                arrayList.add(baseSuggestion.getQuery());
            }
        }
        return arrayList;
    }

    public void setSuggestions(List<BaseSuggestion> list) {
        this.suggestions = list;
    }
}
