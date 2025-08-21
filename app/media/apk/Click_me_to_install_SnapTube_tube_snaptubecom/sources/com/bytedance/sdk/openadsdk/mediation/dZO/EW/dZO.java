package com.bytedance.sdk.openadsdk.mediation.dZO.EW;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
/* loaded from: classes.dex */
public class dZO {
    private static final Object lc = new Object();
    private EW EW;
    private Context NP;

    /* loaded from: classes.dex */
    public class EW {
        private SQLiteDatabase NP = null;

        public EW() {
        }

        private synchronized void NP() {
            try {
                synchronized (dZO.lc) {
                    SQLiteDatabase sQLiteDatabase = this.NP;
                    if (sQLiteDatabase != null) {
                        if (!sQLiteDatabase.isOpen()) {
                        }
                    }
                    SQLiteDatabase writableDatabase = new seu(dZO.this.lc()).getWritableDatabase();
                    this.NP = writableDatabase;
                    writableDatabase.setLockingEnabled(false);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("DBHelper", th.getMessage());
                if (!lc()) {
                    return;
                }
                throw th;
            }
        }

        private synchronized boolean lc() {
            SQLiteDatabase sQLiteDatabase = this.NP;
            if (sQLiteDatabase != null) {
                if (sQLiteDatabase.inTransaction()) {
                    return true;
                }
            }
            return false;
        }

        public SQLiteDatabase EW() {
            NP();
            return this.NP;
        }
    }

    public dZO(Context context) {
        Context applicationContext;
        try {
            if (context == null) {
                applicationContext = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
            } else {
                applicationContext = context.getApplicationContext();
            }
            this.NP = applicationContext;
            if (this.EW == null) {
                this.EW = new EW();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context lc() {
        Context context = this.NP;
        if (context == null) {
            return com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
        }
        return context;
    }

    public EW EW() {
        return this.EW;
    }
}
