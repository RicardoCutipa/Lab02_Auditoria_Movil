package o;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes3.dex */
public class zh6 extends da1 {
    public String a;
    public String b;
    public String c;
    public int d;
    public long e;
    public long f;
    public String g;

    public zh6() {
    }

    public void F() {
        int i = this.d - 1;
        this.d = i;
        if (i < 0) {
            this.d = 0;
        }
    }

    public long G() {
        return this.e;
    }

    public int H() {
        return this.d;
    }

    public String I() {
        return this.g;
    }

    public String J() {
        return this.a;
    }

    public String K() {
        return this.b;
    }

    public String L() {
        if (TextUtils.isEmpty(this.b)) {
            return "";
        }
        if ("logcat".equals(this.b)) {
            return "logcat";
        }
        if (this.b.startsWith("youtubeDataAdapter")) {
            return "youtubeDataAdapter";
        }
        if (this.b.startsWith("search")) {
            return "search";
        }
        if (this.b.startsWith("fb_extract")) {
            return "fb_extract";
        }
        if (this.b.startsWith("fb_download")) {
            return "fb_download";
        }
        if (this.b.startsWith("fb_play")) {
            return "fb_play";
        }
        if (this.b.startsWith("fb_common")) {
            return "fb_common";
        }
        return "extract";
    }

    public void M(String str) {
        this.c = str;
    }

    public void N() {
        this.d++;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zh6 zh6Var = (zh6) obj;
        if (this.e != zh6Var.e) {
            return false;
        }
        String str = this.a;
        if (str == null ? zh6Var.a != null : !str.equals(zh6Var.a)) {
            return false;
        }
        String str2 = this.b;
        String str3 = zh6Var.b;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }

    public String getUrl() {
        return this.c;
    }

    public int hashCode() {
        int i;
        String str = this.a;
        int i2 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        long j = this.e;
        return ((i3 + i2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    @Override // o.da1
    public void onAddToDatabase(ContentValues contentValues) {
        super.onAddToDatabase(contentValues);
        contentValues.put(DownloadModel.FILE_NAME, this.a);
        contentValues.put(Format.Fields.TAG, this.b);
        contentValues.put("url", this.c);
        contentValues.put("attempt", Integer.valueOf(this.d));
        contentValues.put("add_time", Long.valueOf(this.e));
        contentValues.put("last_attempt", Long.valueOf(this.f));
        contentValues.put("extras", this.g);
    }

    @Override // o.da1
    public void onReadFromDatabase(Cursor cursor) {
        super.onReadFromDatabase(cursor);
        this.a = cursor.getString(cursor.getColumnIndexOrThrow(DownloadModel.FILE_NAME));
        this.b = cursor.getString(cursor.getColumnIndexOrThrow(Format.Fields.TAG));
        this.c = cursor.getString(cursor.getColumnIndexOrThrow("url"));
        this.d = cursor.getInt(cursor.getColumnIndexOrThrow("attempt"));
        this.e = cursor.getLong(cursor.getColumnIndexOrThrow("add_time"));
        this.f = cursor.getLong(cursor.getColumnIndexOrThrow("last_attempt"));
        int columnIndex = cursor.getColumnIndex("extras");
        if (columnIndex != -1) {
            this.g = cursor.getString(columnIndex);
        }
    }

    public zh6(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.g = str4;
        this.d = 0;
        this.e = System.currentTimeMillis();
    }

    public zh6(String str, String str2, String str3) {
        this(str, str2, str3, null);
    }
}
