package o;

import androidx.room.RoomDatabase;
import java.util.Collections;
import java.util.List;
/* loaded from: classes4.dex */
public final class xt7 implements wt7 {
    public final RoomDatabase a;
    public final b42 b;
    public final a42 c;

    /* loaded from: classes4.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `user_sync` (`history_id`,`user_id`,`sync_time`) VALUES (?,?,?)";
        }

        @Override // o.b42
        public /* bridge */ /* synthetic */ void g(mt7 mt7Var, Object obj) {
            j58.a(obj);
            l(mt7Var, null);
        }

        public void l(mt7 mt7Var, au7 au7Var) {
            throw null;
        }
    }

    /* loaded from: classes4.dex */
    public class b extends a42 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM `user_sync` WHERE `history_id` = ? AND `user_id` = ?";
        }

        @Override // o.a42
        public /* bridge */ /* synthetic */ void g(mt7 mt7Var, Object obj) {
            j58.a(obj);
            j(mt7Var, null);
        }

        public void j(mt7 mt7Var, au7 au7Var) {
            throw null;
        }
    }

    public xt7(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
    }

    public static List a() {
        return Collections.emptyList();
    }
}
