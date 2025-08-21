package o;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import java.util.ArrayList;
/* loaded from: classes.dex */
public abstract class ea1 {
    public static void a(it7 it7Var) {
        ArrayList<String> arrayList = new ArrayList();
        Cursor i0 = it7Var.i0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (i0.moveToNext()) {
            try {
                arrayList.add(i0.getString(0));
            } catch (Throwable th) {
                i0.close();
                throw th;
            }
        }
        i0.close();
        for (String str : arrayList) {
            if (str.startsWith("room_fts_content_sync_")) {
                it7Var.G("DROP TRIGGER IF EXISTS " + str);
            }
        }
    }

    public static Cursor b(RoomDatabase roomDatabase, lt7 lt7Var, boolean z, CancellationSignal cancellationSignal) {
        int i;
        Cursor query = roomDatabase.query(lt7Var, cancellationSignal);
        if (z && (query instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) query;
            int count = abstractWindowedCursor.getCount();
            if (abstractWindowedCursor.hasWindow()) {
                i = abstractWindowedCursor.getWindow().getNumRows();
            } else {
                i = count;
            }
            if (Build.VERSION.SDK_INT < 23 || i < count) {
                return y81.a(abstractWindowedCursor);
            }
            return query;
        }
        return query;
    }

    public static int c(File file) {
        AbstractInterruptibleChannel abstractInterruptibleChannel = null;
        try {
            ByteBuffer allocate = ByteBuffer.allocate(4);
            FileChannel channel = new FileInputStream(file).getChannel();
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(allocate) == 4) {
                allocate.rewind();
                int i = allocate.getInt();
                channel.close();
                return i;
            }
            throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
        } catch (Throwable th) {
            if (0 != 0) {
                abstractInterruptibleChannel.close();
            }
            throw th;
        }
    }
}
