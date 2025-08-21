package com.snaptube.premium.sites;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.Keep;
import com.wandoujia.mvc.BaseModel;
import java.util.Date;
import o.da1;
@Keep
/* loaded from: classes4.dex */
public class SiteInfo extends da1 implements BaseModel {
    static final String COL_BG_COLOR = "background_color";
    static final String COL_CREATE_TIME = "create_time";
    static final String COL_FG_COLOR = "foreground_color";
    static final String COL_HOT = "hot";
    static final String COL_LARGE_ICON_URL = "large_icon_url";
    static final String COL_SMALL_ICON_URL = "small_icon_url";
    static final String COL_TIMESTAMP = "timestamp";
    static final String COL_TITLE = "title";
    static final String COL_TYPE = "type";
    static final String COL_URL = "url";
    public static final int TYPE_HEADER = 4;
    public static final int TYPE_HIDDEN = 5;
    public static final int TYPE_ONLINE = 2;
    public static final int TYPE_ONLINE_HIDDEN = 3;
    public static final int TYPE_USER_ADDED = 1;
    String backgroundColor;
    long createTime;
    String foregroundColor;
    boolean hot;
    String largeIconUrl;
    String smallIconUrl;
    long timestamp;
    String title;
    @SiteType
    int type;
    String url;

    /* loaded from: classes4.dex */
    public @interface SiteType {
    }

    public SiteInfo() {
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getForegroundColor() {
        return this.foregroundColor;
    }

    public String getLargeIconUrl() {
        return this.largeIconUrl;
    }

    public String getSmallIconUrl() {
        return this.smallIconUrl;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isHot() {
        return this.hot;
    }

    @Override // o.da1
    public void onAddToDatabase(ContentValues contentValues) {
        super.onAddToDatabase(contentValues);
        contentValues.put("url", this.url);
        contentValues.put("title", this.title);
        contentValues.put(COL_SMALL_ICON_URL, this.smallIconUrl);
        contentValues.put(COL_LARGE_ICON_URL, this.largeIconUrl);
        contentValues.put(COL_BG_COLOR, this.backgroundColor);
        contentValues.put(COL_FG_COLOR, this.foregroundColor);
        contentValues.put(COL_CREATE_TIME, Long.valueOf(this.createTime));
        contentValues.put(COL_TYPE, Integer.valueOf(this.type));
        contentValues.put("timestamp", Long.valueOf(this.timestamp));
        contentValues.put(COL_HOT, Integer.valueOf(this.hot ? 1 : 0));
    }

    @Override // o.da1
    public void onReadFromDatabase(Cursor cursor) {
        boolean z;
        super.onReadFromDatabase(cursor);
        this.url = cursor.getString(cursor.getColumnIndexOrThrow("url"));
        this.title = cursor.getString(cursor.getColumnIndexOrThrow("title"));
        this.smallIconUrl = cursor.getString(cursor.getColumnIndexOrThrow(COL_SMALL_ICON_URL));
        this.largeIconUrl = cursor.getString(cursor.getColumnIndexOrThrow(COL_LARGE_ICON_URL));
        this.backgroundColor = cursor.getString(cursor.getColumnIndexOrThrow(COL_BG_COLOR));
        this.foregroundColor = cursor.getString(cursor.getColumnIndexOrThrow(COL_FG_COLOR));
        this.createTime = cursor.getLong(cursor.getColumnIndexOrThrow(COL_CREATE_TIME));
        this.type = cursor.getInt(cursor.getColumnIndexOrThrow(COL_TYPE));
        this.timestamp = cursor.getLong(cursor.getColumnIndexOrThrow("timestamp"));
        if (cursor.getInt(cursor.getColumnIndexOrThrow(COL_HOT)) > 0) {
            z = true;
        } else {
            z = false;
        }
        this.hot = z;
    }

    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public void setForegroundColor(String str) {
        this.foregroundColor = str;
    }

    public SiteInfo(String str) {
        this.url = "";
        this.title = str;
        this.smallIconUrl = "";
        this.largeIconUrl = "";
        this.backgroundColor = "";
        this.foregroundColor = "";
        this.createTime = new Date().getTime() / 1000;
        this.type = 4;
        this.timestamp = 0L;
        this.hot = false;
    }

    public SiteInfo(String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z) {
        this.url = str;
        this.title = str2;
        this.smallIconUrl = str3;
        this.largeIconUrl = str4;
        this.backgroundColor = str5;
        this.foregroundColor = str6;
        this.createTime = new Date().getTime() / 1000;
        this.type = i;
        this.timestamp = 0L;
        this.hot = z;
    }

    public SiteInfo(String str, String str2, String str3, String str4, String str5, String str6, int i, long j, boolean z) {
        this.url = str;
        this.title = str2;
        this.smallIconUrl = str3;
        this.largeIconUrl = str4;
        this.backgroundColor = str5;
        this.foregroundColor = str6;
        this.createTime = new Date().getTime() / 1000;
        this.type = i;
        this.timestamp = j;
        this.hot = z;
    }
}
