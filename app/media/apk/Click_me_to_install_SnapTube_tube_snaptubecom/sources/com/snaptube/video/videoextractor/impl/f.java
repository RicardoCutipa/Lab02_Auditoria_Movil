package com.snaptube.video.videoextractor.impl;

import o.gz8;
import o.h08;
/* loaded from: classes4.dex */
public class f {

    /* loaded from: classes4.dex */
    public static class a {
        public String a;
        public int b;
        public int c;
    }

    /* loaded from: classes4.dex */
    public static class b {
        public String a;
        public String b;
        public int c = -1;
        public int d = -1;
    }

    public static String a(String str, int i) {
        String str2;
        if (h08.b(str)) {
            return null;
        }
        String k = gz8.k(str);
        if (!h08.b(k)) {
            str2 = k.toUpperCase();
        } else {
            str2 = "JPG";
        }
        if (i > 0) {
            return str2 + "-" + i;
        }
        return str2;
    }
}
