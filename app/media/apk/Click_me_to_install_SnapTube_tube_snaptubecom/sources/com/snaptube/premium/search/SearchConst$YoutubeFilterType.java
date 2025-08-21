package com.snaptube.premium.search;

import com.snaptube.premium.R;
import net.pubnative.library.request.PubnativeRequest;
/* loaded from: classes4.dex */
public enum SearchConst$YoutubeFilterType {
    DURATION_SHORT(R.string.video_filter_duration_short_name, "short"),
    DURATION_MEDIUM(R.string.video_filter_duration_medium_name, "medium"),
    DURATION_LONG(R.string.video_filter_duration_long_name, PubnativeRequest.Parameters.LONG),
    UPLOADTIME_TODAY(R.string.video_filter_uploadtime_today_name, "today"),
    UPLOADTIME_WEEK(R.string.video_filter_uploadtime_week_name, "this_week"),
    UPLOADTIME_MONTH(R.string.video_filter_uploadtime_month_name, "this_month");
    
    private final int filterNameId;
    private final String filterValue;

    SearchConst$YoutubeFilterType(int i, String str) {
        this.filterNameId = i;
        this.filterValue = str;
    }

    public int getFilterNameId() {
        return this.filterNameId;
    }

    public String getFilterValue() {
        return this.filterValue;
    }
}
