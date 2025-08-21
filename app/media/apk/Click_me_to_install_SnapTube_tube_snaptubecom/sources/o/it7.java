package o;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;
/* loaded from: classes.dex */
public interface it7 extends Closeable {
    void B();

    List F();

    void G(String str);

    void J();

    void K(String str, Object[] objArr);

    void L();

    Cursor M(lt7 lt7Var);

    void P();

    void W(int i);

    Cursor a0(lt7 lt7Var, CancellationSignal cancellationSignal);

    mt7 b0(String str);

    int getVersion();

    Cursor i0(String str);

    boolean isOpen();

    long j0(String str, int i, ContentValues contentValues);

    boolean m0();

    boolean t0();

    String z();
}
