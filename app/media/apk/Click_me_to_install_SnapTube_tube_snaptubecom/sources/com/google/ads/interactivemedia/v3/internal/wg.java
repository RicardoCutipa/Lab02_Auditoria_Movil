package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.Field;
import java.util.Locale;
/* loaded from: classes2.dex */
public enum wg implements wn {
    IDENTITY { // from class: com.google.ads.interactivemedia.v3.internal.wh
        @Override // com.google.ads.interactivemedia.v3.internal.wn
        public final String a(Field field) {
            return field.getName();
        }
    },
    UPPER_CAMEL_CASE { // from class: com.google.ads.interactivemedia.v3.internal.wi
        @Override // com.google.ads.interactivemedia.v3.internal.wn
        public final String a(Field field) {
            return wg.a(field.getName());
        }
    },
    UPPER_CAMEL_CASE_WITH_SPACES { // from class: com.google.ads.interactivemedia.v3.internal.wj
        @Override // com.google.ads.interactivemedia.v3.internal.wn
        public final String a(Field field) {
            return wg.a(wg.a(field.getName(), " "));
        }
    },
    LOWER_CASE_WITH_UNDERSCORES { // from class: com.google.ads.interactivemedia.v3.internal.wk
        @Override // com.google.ads.interactivemedia.v3.internal.wn
        public final String a(Field field) {
            return wg.a(field.getName(), "_").toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DASHES { // from class: com.google.ads.interactivemedia.v3.internal.wl
        @Override // com.google.ads.interactivemedia.v3.internal.wn
        public final String a(Field field) {
            return wg.a(field.getName(), "-").toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DOTS { // from class: com.google.ads.interactivemedia.v3.internal.wm
        @Override // com.google.ads.interactivemedia.v3.internal.wn
        public final String a(Field field) {
            return wg.a(field.getName(), ".").toLowerCase(Locale.ENGLISH);
        }
    };

    public static String a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    /* synthetic */ wg(byte b) {
        this();
    }

    public static String a(String str) {
        int i;
        String valueOf;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        char charAt = str.charAt(0);
        int length = str.length();
        while (i2 < length - 1 && !Character.isLetter(charAt)) {
            sb.append(charAt);
            i2++;
            charAt = str.charAt(i2);
        }
        if (Character.isUpperCase(charAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        if (i2 + 1 < str.length()) {
            valueOf = upperCase + str.substring(i);
        } else {
            valueOf = String.valueOf(upperCase);
        }
        sb.append(valueOf);
        return sb.toString();
    }
}
