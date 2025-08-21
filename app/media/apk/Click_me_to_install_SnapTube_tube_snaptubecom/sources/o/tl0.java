package o;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.slog.record.log.ExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes3.dex */
public class tl0 extends da1 {
    public long a = System.currentTimeMillis();
    public String b;
    public String c;
    public String d;
    public long e;
    public String f;

    public tl0() {
    }

    public String F() {
        String str = this.c;
        str.hashCode();
        if (!str.equals("logcat") && !str.equals("youtubeDataAdapter")) {
            return "extract";
        }
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.d;
        String str2 = ((tl0) obj).d;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.d;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // o.da1
    public void onAddToDatabase(ContentValues contentValues) {
        super.onAddToDatabase(contentValues);
        contentValues.put("add_time", Long.valueOf(this.a));
        contentValues.put("url", this.b);
        contentValues.put(Format.Fields.TAG, this.c);
        contentValues.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, this.d);
        contentValues.put("next_check", Long.valueOf(this.e));
        contentValues.put("extras", this.f);
    }

    @Override // o.da1
    public void onReadFromDatabase(Cursor cursor) {
        super.onReadFromDatabase(cursor);
        this.a = cursor.getLong(cursor.getColumnIndexOrThrow("add_time"));
        this.b = cursor.getString(cursor.getColumnIndexOrThrow("url"));
        this.c = cursor.getString(cursor.getColumnIndexOrThrow(Format.Fields.TAG));
        this.d = cursor.getString(cursor.getColumnIndexOrThrow(MBridgeConstans.DYNAMIC_VIEW_WX_PATH));
        this.e = cursor.getLong(cursor.getColumnIndexOrThrow("next_check"));
        int columnIndex = cursor.getColumnIndex("extras");
        if (columnIndex != -1) {
            this.f = cursor.getString(columnIndex);
        }
    }

    public tl0(ExtractLog extractLog, String str) {
        this.b = extractLog.a;
        this.c = extractLog.b;
        this.d = str;
        this.f = extractLog.d;
    }

    public tl0(String str) {
        this.c = str;
    }
}
