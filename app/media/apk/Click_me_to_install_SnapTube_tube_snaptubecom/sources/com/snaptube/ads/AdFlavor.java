package com.snaptube.ads;

import com.vungle.ads.internal.protos.Sdk;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum BIG_CARD_TOP_COVER_WITH_TOP_PADDING_16DP uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:368)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:333)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:318)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:289)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes3.dex */
public final class AdFlavor {
    private static final /* synthetic */ AdFlavor[] $VALUES;
    public static final AdFlavor BIG_CARD_MIDDLE_COVER;
    public static final AdFlavor BIG_CARD_TOP_COVER_WITH_TOP_PADDING_16DP;
    public static final AdFlavor MEDIUM_SMALL_COVER_2;
    public static final AdFlavor SEARCH_RESULT_RECM_1;
    public static final AdFlavor SEARCH_RESULT_RECM_2;
    public static final AdFlavor SEARCH_RESULT_RECM_3;
    public static final AdFlavor STAGGER_CARD_MATRIX;
    public static final AdFlavor STAGGER_CARD_MATRIX_LONGER;
    public static final AdFlavor STAGGER_CARD_SQUARE;
    public static final AdFlavor VIDEO_PLAYING_1;
    public static final AdFlavor VIDEO_PLAYING_2;
    public static final AdFlavor VIDEO_PLAYING_3;
    public final int flavor;
    public final int resId;
    @Deprecated
    public static final AdFlavor FEEDSTREAM_FLAVOR_2 = new AdFlavor("FEEDSTREAM_FLAVOR_2", 0, 2, R$layout.card_ad_unit_for_discovery_list_new);
    @Deprecated
    public static final AdFlavor FEEDSTREAM_FLAVOR_3 = new AdFlavor("FEEDSTREAM_FLAVOR_3", 1, 3, R$layout.card_ad_unit_for_discovery_3);
    @Deprecated
    public static final AdFlavor BIG_CARD_MIDDLE_COVER_OLD = new AdFlavor("BIG_CARD_MIDDLE_COVER_OLD", 2, 4, R$layout.card_ad_unit_big_middle_cover_old);
    @Deprecated
    public static final AdFlavor BIG_CARD_TOP_COVER_OLD = new AdFlavor("BIG_CARD_TOP_COVER_OLD", 3, 5, R$layout.card_ad_unit_big_top_cover_old);
    @Deprecated
    public static final AdFlavor BIG_CARD_MIDDLE_COVER_ROUND_CORNER_OLD = new AdFlavor("BIG_CARD_MIDDLE_COVER_ROUND_CORNER_OLD", 4, 6, R$layout.card_ad_unit_big_middle_cover_round_corner_old);
    @Deprecated
    public static final AdFlavor BIG_CARD_TOP_COVER_ROUND_CORNER_OLD = new AdFlavor("BIG_CARD_TOP_COVER_ROUND_CORNER_OLD", 5, 7, R$layout.card_ad_unit_big_top_cover_round_corner_old);
    @Deprecated
    public static final AdFlavor MEDIUM_SMALL_COVER_OLD = new AdFlavor("MEDIUM_SMALL_COVER_OLD", 6, 8, R$layout.card_ad_unit_medium_small_cover_old);
    @Deprecated
    public static final AdFlavor MEDIUM_BIG_COVER_OLD = new AdFlavor("MEDIUM_BIG_COVER_OLD", 7, 9, R$layout.card_ad_unit_medium_big_cover_old);
    @Deprecated
    public static final AdFlavor BIG_ONLY_COVER_OLD = new AdFlavor("BIG_ONLY_COVER_OLD", 8, 10, R$layout.card_ad_unit_big_only_cover_old);
    public static final AdFlavor BIG_CARD_TOP_COVER = new AdFlavor("BIG_CARD_TOP_COVER", 9, 11, R$layout.card_ad_unit_big_top_cover);
    public static final AdFlavor MEDIUM_SMALL_COVER = new AdFlavor("MEDIUM_SMALL_COVER", 10, 12, R$layout.card_ad_unit_medium_small_cover);
    public static final AdFlavor SMALL_NO_COVER = new AdFlavor("SMALL_NO_COVER", 11, 13, R$layout.card_ad_unit_small_no_cover);
    public static final AdFlavor MEDIUM_BIG_COVER_8DP = new AdFlavor("MEDIUM_BIG_COVER_8DP", 12, 14, R$layout.card_ad_unit_medium_big_cover);
    public static final AdFlavor BIG_CARD_TOP_COVER_WITH_PADDING = new AdFlavor("BIG_CARD_TOP_COVER_WITH_PADDING", 13, 15, R$layout.card_ad_unit_big_top_cover_with_padding);
    public static final AdFlavor MEDIUM_BIG_COVER_16DP = new AdFlavor("MEDIUM_BIG_COVER_16DP", 14, 16, R$layout.card_ad_unit_medium_big_cover_16dp);
    public static final AdFlavor BIG_CARD_TOP_COVER_WITH_PADDING_16DP = new AdFlavor("BIG_CARD_TOP_COVER_WITH_PADDING_16DP", 15, 17, R$layout.card_ad_unit_big_top_cover_with_padding_16dp);

    static {
        int i = R$layout.card_ad_unit_big_top_cover_with_top_padding_16dp;
        BIG_CARD_TOP_COVER_WITH_TOP_PADDING_16DP = new AdFlavor("BIG_CARD_TOP_COVER_WITH_TOP_PADDING_16DP", 16, 18, i);
        STAGGER_CARD_MATRIX = new AdFlavor("STAGGER_CARD_MATRIX", 17, 19, R$layout.card_ad_unit_stragger_square);
        STAGGER_CARD_SQUARE = new AdFlavor("STAGGER_CARD_SQUARE", 18, 20, R$layout.card_ad_unit_stragger_martix);
        STAGGER_CARD_MATRIX_LONGER = new AdFlavor("STAGGER_CARD_MATRIX_LONGER", 19, 21, R$layout.card_ad_unit_stragger_martix_longer);
        SEARCH_RESULT_RECM_1 = new AdFlavor("SEARCH_RESULT_RECM_1", 20, 22, R$layout.card_ad_unit_search_result_recommend_1);
        SEARCH_RESULT_RECM_2 = new AdFlavor("SEARCH_RESULT_RECM_2", 21, 23, R$layout.card_ad_unit_search_result_recommend_2);
        SEARCH_RESULT_RECM_3 = new AdFlavor("SEARCH_RESULT_RECM_3", 22, 24, R$layout.card_ad_unit_search_result_recommend_3);
        MEDIUM_SMALL_COVER_2 = new AdFlavor("MEDIUM_SMALL_COVER_2", 23, 25, R$layout.card_ad_unit_medium_small_cover_2);
        BIG_CARD_MIDDLE_COVER = new AdFlavor("BIG_CARD_MIDDLE_COVER", 24, 26, i);
        VIDEO_PLAYING_1 = new AdFlavor("VIDEO_PLAYING_1", 25, Sdk.SDKError.Reason.AD_NO_FILL_VALUE, R$layout.ad_video_playing_1);
        VIDEO_PLAYING_2 = new AdFlavor("VIDEO_PLAYING_2", 26, Sdk.SDKError.Reason.AD_LOAD_TOO_FREQUENTLY_VALUE, R$layout.ad_video_playing_2);
        VIDEO_PLAYING_3 = new AdFlavor("VIDEO_PLAYING_3", 27, 10003, R$layout.ad_video_playing_3);
        $VALUES = a();
    }

    private AdFlavor(String str, int i, int i2, int i3) {
        this.flavor = i2;
        this.resId = i3;
    }

    public static /* synthetic */ AdFlavor[] a() {
        return new AdFlavor[]{FEEDSTREAM_FLAVOR_2, FEEDSTREAM_FLAVOR_3, BIG_CARD_MIDDLE_COVER_OLD, BIG_CARD_TOP_COVER_OLD, BIG_CARD_MIDDLE_COVER_ROUND_CORNER_OLD, BIG_CARD_TOP_COVER_ROUND_CORNER_OLD, MEDIUM_SMALL_COVER_OLD, MEDIUM_BIG_COVER_OLD, BIG_ONLY_COVER_OLD, BIG_CARD_TOP_COVER, MEDIUM_SMALL_COVER, SMALL_NO_COVER, MEDIUM_BIG_COVER_8DP, BIG_CARD_TOP_COVER_WITH_PADDING, MEDIUM_BIG_COVER_16DP, BIG_CARD_TOP_COVER_WITH_PADDING_16DP, BIG_CARD_TOP_COVER_WITH_TOP_PADDING_16DP, STAGGER_CARD_MATRIX, STAGGER_CARD_SQUARE, STAGGER_CARD_MATRIX_LONGER, SEARCH_RESULT_RECM_1, SEARCH_RESULT_RECM_2, SEARCH_RESULT_RECM_3, MEDIUM_SMALL_COVER_2, BIG_CARD_MIDDLE_COVER, VIDEO_PLAYING_1, VIDEO_PLAYING_2, VIDEO_PLAYING_3};
    }

    public static AdFlavor findByFlavor(int i) {
        AdFlavor[] values;
        for (AdFlavor adFlavor : values()) {
            if (adFlavor.flavor == i) {
                return adFlavor;
            }
        }
        return null;
    }

    public static AdFlavor valueOf(String str) {
        return (AdFlavor) Enum.valueOf(AdFlavor.class, str);
    }

    public static AdFlavor[] values() {
        return (AdFlavor[]) $VALUES.clone();
    }
}
