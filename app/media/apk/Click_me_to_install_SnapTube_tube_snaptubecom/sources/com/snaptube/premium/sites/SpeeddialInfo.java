package com.snaptube.premium.sites;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.Keep;
import java.util.Collections;
import java.util.List;
@Keep
/* loaded from: classes4.dex */
public class SpeeddialInfo extends SiteInfo {
    static final String COL_POSITION = "position";
    static final int NO_POSITION = -1;
    List<String> packageNameList;
    int position;
    int siteId;

    public SpeeddialInfo() {
        this.packageNameList = Collections.emptyList();
        this.siteId = -1;
    }

    public int getPosition() {
        return this.position;
    }

    @Override // com.snaptube.premium.sites.SiteInfo, o.da1
    public void onAddToDatabase(ContentValues contentValues) {
        super.onAddToDatabase(contentValues);
        int i = this.position;
        if (i == -1) {
            return;
        }
        contentValues.put(COL_POSITION, Integer.valueOf(i));
    }

    @Override // com.snaptube.premium.sites.SiteInfo, o.da1
    public void onReadFromDatabase(Cursor cursor) {
        super.onReadFromDatabase(cursor);
        this.position = cursor.getInt(cursor.getColumnIndexOrThrow(COL_POSITION));
    }

    public void setPackageNameList(List<String> list) {
        this.packageNameList = list;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public SpeeddialInfo(String str, String str2, String str3, String str4, String str5, String str6, int i, long j, boolean z) {
        super(str, str2, str3, str4, str5, str6, i, j, z);
        this.packageNameList = Collections.emptyList();
        this.siteId = -1;
    }

    public SpeeddialInfo(SiteInfo siteInfo) {
        super(siteInfo.getUrl(), siteInfo.getTitle(), siteInfo.getSmallIconUrl(), siteInfo.getLargeIconUrl(), siteInfo.getBackgroundColor(), siteInfo.getForegroundColor(), siteInfo.getType(), siteInfo.isHot());
        this.packageNameList = Collections.emptyList();
        this.siteId = -1;
        this.position = -1;
    }
}
