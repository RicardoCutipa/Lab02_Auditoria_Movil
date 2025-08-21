package o;

import androidx.room.RoomDatabase;
import java.util.Collections;
import java.util.List;
/* loaded from: classes4.dex */
public final class q00 implements p00 {
    public final RoomDatabase a;
    public final b42 b;

    /* loaded from: classes4.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `BannerExposureRecord` (`id`,`banner_id`,`expose_time`) VALUES (nullif(?, 0),?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, r00 r00Var) {
            mt7Var.c0(1, r00Var.c());
            if (r00Var.a() == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.X(2, r00Var.a());
            }
            mt7Var.c0(3, r00Var.b());
        }
    }

    public q00(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
    }

    public static List a() {
        return Collections.emptyList();
    }
}
