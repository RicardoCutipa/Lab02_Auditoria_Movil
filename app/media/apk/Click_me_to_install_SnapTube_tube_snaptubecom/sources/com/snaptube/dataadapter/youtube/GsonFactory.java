package com.snaptube.dataadapter.youtube;

import o.b03;
import o.c03;
@Deprecated
/* loaded from: classes3.dex */
public class GsonFactory {
    private static b03 gson;

    private GsonFactory() {
    }

    public static b03 getGson() {
        if (gson == null) {
            synchronized (GsonFactory.class) {
                try {
                    if (gson == null) {
                        gson = new c03().d().b();
                    }
                } finally {
                }
            }
        }
        return gson;
    }
}
