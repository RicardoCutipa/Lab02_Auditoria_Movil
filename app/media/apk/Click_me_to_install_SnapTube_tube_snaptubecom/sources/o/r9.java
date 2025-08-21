package o;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes3.dex */
public final class r9 implements q9 {
    public final RoomDatabase a;
    public final b42 b;
    public final n87 c;

    /* loaded from: classes3.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `ad_guide_statistics` (`package_name`,`activate_count`) VALUES (?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, p9 p9Var) {
            if (p9Var.b() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, p9Var.b());
            }
            mt7Var.c0(2, p9Var.a());
        }
    }

    /* loaded from: classes3.dex */
    public class b extends n87 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM ad_guide_statistics WHERE package_name =?";
        }
    }

    public r9(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
    }

    public static List d() {
        return Collections.emptyList();
    }

    @Override // o.q9
    public p9 a(String str) {
        tl6 c = tl6.c("SELECT * FROM ad_guide_statistics WHERE package_name = ?", 1);
        if (str == null) {
            c.k0(1);
        } else {
            c.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        p9 p9Var = null;
        String string = null;
        Cursor b2 = ea1.b(this.a, c, false, null);
        try {
            int e = y81.e(b2, CampaignEx.JSON_KEY_PACKAGE_NAME);
            int e2 = y81.e(b2, "activate_count");
            if (b2.moveToFirst()) {
                if (!b2.isNull(e)) {
                    string = b2.getString(e);
                }
                p9 p9Var2 = new p9(string);
                p9Var2.c(b2.getInt(e2));
                p9Var = p9Var2;
            }
            return p9Var;
        } finally {
            b2.close();
            c.release();
        }
    }

    @Override // o.q9
    public void b(p9 p9Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.i(p9Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.q9
    public List c() {
        String string;
        tl6 c = tl6.c("SELECT * FROM ad_guide_statistics", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c, false, null);
        try {
            int e = y81.e(b2, CampaignEx.JSON_KEY_PACKAGE_NAME);
            int e2 = y81.e(b2, "activate_count");
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                if (b2.isNull(e)) {
                    string = null;
                } else {
                    string = b2.getString(e);
                }
                p9 p9Var = new p9(string);
                p9Var.c(b2.getInt(e2));
                arrayList.add(p9Var);
            }
            return arrayList;
        } finally {
            b2.close();
            c.release();
        }
    }
}
