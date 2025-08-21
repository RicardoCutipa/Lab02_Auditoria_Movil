package com.bytedance.sdk.component.bTk.EW.EW.EW;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.bTk.EW.dZO;
import java.util.List;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class NP {
    private C0114NP EW;
    private Context NP;

    /* loaded from: classes.dex */
    public class EW extends AbstractCursor {
        private EW() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i) {
            return true;
        }
    }

    public NP(Context context) {
        try {
            this.NP = context.getApplicationContext();
            if (this.EW == null) {
                this.EW = new C0114NP();
            }
        } catch (Throwable unused) {
        }
    }

    public C0114NP EW() {
        return this.EW;
    }

    /* renamed from: com.bytedance.sdk.component.bTk.EW.EW.EW.NP$NP  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0114NP {
        private volatile SQLiteDatabase NP = null;

        public C0114NP() {
        }

        private void EW() {
            try {
                if (this.NP != null && this.NP.isOpen()) {
                    return;
                }
                synchronized (this) {
                    if (this.NP != null) {
                        if (!this.NP.isOpen()) {
                        }
                    }
                    this.NP = dZO.oIF().Zd().EW(dZO.oIF().bTk());
                    this.NP.setLockingEnabled(false);
                }
            } catch (Throwable th) {
                if (NP()) {
                    throw th;
                }
            }
        }

        private boolean NP() {
            SQLiteDatabase sQLiteDatabase = this.NP;
            if (sQLiteDatabase != null && sQLiteDatabase.inTransaction()) {
                return true;
            }
            return false;
        }

        public void EW(String str) throws SQLException {
            try {
                EW();
                this.NP.execSQL(str);
            } catch (Throwable th) {
                if (NP()) {
                    throw th;
                }
            }
        }

        public Cursor EW(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            try {
                EW();
                return this.NP.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                EW ew = new EW();
                if (NP()) {
                    throw th;
                }
                return ew;
            }
        }

        public int EW(String str, ContentValues contentValues, String str2, String[] strArr) {
            try {
                EW();
                return this.NP.update(str, contentValues, str2, strArr);
            } catch (Exception e) {
                if (NP()) {
                    throw e;
                }
                return 0;
            }
        }

        public long EW(String str, String str2, ContentValues contentValues) {
            try {
                EW();
                return this.NP.insert(str, str2, contentValues);
            } catch (Exception e) {
                if (NP()) {
                    throw e;
                }
                return -1L;
            }
        }

        public synchronized void EW(String str, String str2, List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list) {
            JSONObject oIF;
            try {
                EW();
                this.NP.beginTransaction();
                ContentValues contentValues = new ContentValues();
                for (int i = 0; i < list.size(); i++) {
                    com.bytedance.sdk.component.bTk.EW.Zd.EW ew = list.get(i);
                    if (ew != null && (oIF = ew.oIF()) != null) {
                        contentValues.put("id", ew.lc());
                        String NP = dZO.oIF().PS().NP(oIF.toString());
                        if (!TextUtils.isEmpty(NP)) {
                            contentValues.put("value", NP);
                            contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                            contentValues.put("retry", (Integer) 0);
                            contentValues.put("encrypt", (Integer) 1);
                            if (com.bytedance.sdk.component.bTk.EW.lc.EW.Zd()) {
                                if (ew.AJB() > 0) {
                                    if (ew.Zd() != 0) {
                                        if (ew.Zd() == 3) {
                                        }
                                    }
                                    contentValues.put("channel", Integer.valueOf(ew.AJB()));
                                }
                            }
                            this.NP.insert(str, str2, contentValues);
                        }
                        contentValues.clear();
                    }
                }
                this.NP.setTransactionSuccessful();
                list.size();
                if (this.NP != null) {
                    this.NP.endTransaction();
                }
            } catch (Exception e) {
                list.size();
                if (!NP()) {
                    if (this.NP != null) {
                        this.NP.endTransaction();
                    }
                } else {
                    throw e;
                }
            }
        }

        public int EW(String str, String str2, String[] strArr) {
            try {
                EW();
                return this.NP.delete(str, str2, strArr);
            } catch (Exception e) {
                if (NP()) {
                    throw e;
                }
                return 0;
            }
        }
    }
}
