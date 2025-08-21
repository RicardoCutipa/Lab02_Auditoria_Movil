package com.snaptube.plugin.extension.chooseformat;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
@Retention(RetentionPolicy.SOURCE)
/* loaded from: classes3.dex */
public @interface SubtitleStatus {
    public static final int AUTO_DOWNLOAD_LANGUAGE = 2;
    public static final int DISABLE = 4;
    public static final int EMPTY = 0;
    public static final int NO_LANGUAGE = 3;
    public static final int SELECTED_LANGUAGE = 1;
}
