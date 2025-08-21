package o;

import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;
/* loaded from: classes.dex */
public class gr3 {
    public final Set a = Collections.newSetFromMap(new IdentityHashMap());
    public final RoomDatabase b;

    public gr3(RoomDatabase roomDatabase) {
        this.b = roomDatabase;
    }

    public LiveData a(String[] strArr, boolean z, Callable callable) {
        return new androidx.room.h(this.b, this, z, callable, strArr);
    }

    public void b(LiveData liveData) {
        this.a.add(liveData);
    }

    public void c(LiveData liveData) {
        this.a.remove(liveData);
    }
}
