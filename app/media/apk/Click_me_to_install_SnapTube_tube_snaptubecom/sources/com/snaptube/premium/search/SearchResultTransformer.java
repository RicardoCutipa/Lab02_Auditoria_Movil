package com.snaptube.premium.search;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.snaptube.premium.search.model.BaseSuggestion;
import com.snaptube.premium.search.model.BaseSuggestions;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.d03;
/* loaded from: classes4.dex */
public class SearchResultTransformer {
    public static BaseSuggestions a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("\\((.*)\\)").matcher(str);
        if (!matcher.find()) {
            return null;
        }
        BaseSuggestions baseSuggestions = new BaseSuggestions();
        ArrayList arrayList = new ArrayList();
        for (Object obj : (List) d03.c(matcher.group(1), new TypeToken<List<Object>>() { // from class: com.snaptube.premium.search.SearchResultTransformer.1
        }.getType())) {
            if (obj instanceof List) {
                for (Object obj2 : (List) obj) {
                    BaseSuggestion baseSuggestion = new BaseSuggestion();
                    for (Object obj3 : (List) obj2) {
                        if (obj3 instanceof String) {
                            baseSuggestion.setQuery((String) obj3);
                        } else if (obj3 instanceof Integer) {
                            baseSuggestion.setWeight(((Integer) obj3).intValue());
                        }
                    }
                    baseSuggestion.setType("VIDEOS");
                    arrayList.add(baseSuggestion);
                }
            }
        }
        baseSuggestions.setSuggestions(arrayList);
        return baseSuggestions;
    }
}
