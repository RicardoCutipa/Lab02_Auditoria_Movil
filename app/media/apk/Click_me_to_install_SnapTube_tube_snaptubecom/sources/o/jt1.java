package o;

import android.content.ContentValues;
import android.database.Cursor;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes3.dex */
public class jt1 extends da1 {
    public String a;
    public String b;
    public String c;
    public String d;
    public long e;

    public jt1() {
    }

    public String F() {
        return this.d;
    }

    public String G() {
        return this.a;
    }

    public String H() {
        return this.b;
    }

    public void I(String str) {
        this.d = str;
    }

    @Override // o.da1
    public void onAddToDatabase(ContentValues contentValues) {
        super.onAddToDatabase(contentValues);
        contentValues.put("source", this.a);
        contentValues.put("type", this.b);
        contentValues.put("file", this.c);
        contentValues.put(Format.Fields.DOWNLOAD_URL, this.d);
        contentValues.put("addTime", Long.valueOf(this.e));
    }

    @Override // o.da1
    public void onReadFromDatabase(Cursor cursor) {
        super.onReadFromDatabase(cursor);
        this.a = cursor.getString(cursor.getColumnIndexOrThrow("source"));
        this.b = cursor.getString(cursor.getColumnIndexOrThrow("type"));
        this.c = cursor.getString(cursor.getColumnIndexOrThrow("file"));
        this.d = cursor.getString(cursor.getColumnIndexOrThrow(Format.Fields.DOWNLOAD_URL));
        this.e = cursor.getLong(cursor.getColumnIndexOrThrow("addTime"));
    }

    public jt1(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = System.currentTimeMillis();
    }
}
