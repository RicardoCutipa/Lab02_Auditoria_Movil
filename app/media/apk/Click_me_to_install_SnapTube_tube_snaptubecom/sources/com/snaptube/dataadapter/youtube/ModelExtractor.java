package com.snaptube.dataadapter.youtube;

import o.yu3;
/* loaded from: classes3.dex */
public interface ModelExtractor {
    public static final String ST_KEY = "st_key";
    public static final String ST_VALUE = "st_value";

    yu3 getContext();

    String[] getMatchedJsonNodes();
}
