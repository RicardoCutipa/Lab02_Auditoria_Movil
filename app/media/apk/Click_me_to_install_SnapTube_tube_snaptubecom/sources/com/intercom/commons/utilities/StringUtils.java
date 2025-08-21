package com.intercom.commons.utilities;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class StringUtils {
    public static List<String> splitOnEmpty(String str) {
        String[] split;
        ArrayList arrayList = new ArrayList(str.length());
        for (String str2 : str.split("")) {
            if (!str2.isEmpty()) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }
}
