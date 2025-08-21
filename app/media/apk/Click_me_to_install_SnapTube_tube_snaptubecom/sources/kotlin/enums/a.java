package kotlin.enums;

import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import o.c42;
import o.cr3;
/* loaded from: classes5.dex */
public abstract class a {
    public static final c42 a(Enum[] enumArr) {
        cr3.f(enumArr, RemoteConfigConstants$ResponseFieldKey.ENTRIES);
        return new EnumEntriesList(enumArr);
    }
}
