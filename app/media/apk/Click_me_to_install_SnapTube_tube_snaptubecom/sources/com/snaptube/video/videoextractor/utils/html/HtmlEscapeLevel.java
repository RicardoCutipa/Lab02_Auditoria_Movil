package com.snaptube.video.videoextractor.utils.html;
/* loaded from: classes4.dex */
public enum HtmlEscapeLevel {
    LEVEL_0_ONLY_MARKUP_SIGNIFICANT_EXCEPT_APOS(0),
    LEVEL_1_ONLY_MARKUP_SIGNIFICANT(1),
    LEVEL_2_ALL_NON_ASCII_PLUS_MARKUP_SIGNIFICANT(2),
    LEVEL_3_ALL_NON_ALPHANUMERIC(3),
    LEVEL_4_ALL_CHARACTERS(4);
    
    private final int escapeLevel;

    HtmlEscapeLevel(int i) {
        this.escapeLevel = i;
    }

    public static HtmlEscapeLevel forLevel(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return LEVEL_4_ALL_CHARACTERS;
                        }
                        throw new IllegalArgumentException("No escape level enum constant defined for level: " + i);
                    }
                    return LEVEL_3_ALL_NON_ALPHANUMERIC;
                }
                return LEVEL_2_ALL_NON_ASCII_PLUS_MARKUP_SIGNIFICANT;
            }
            return LEVEL_1_ONLY_MARKUP_SIGNIFICANT;
        }
        return LEVEL_0_ONLY_MARKUP_SIGNIFICANT_EXCEPT_APOS;
    }

    public int getEscapeLevel() {
        return this.escapeLevel;
    }
}
