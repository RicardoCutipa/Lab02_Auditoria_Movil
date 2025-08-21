package com.tencent.shadow.core.loader.infos;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
/* compiled from: ComponentInfoExtension.kt */
/* loaded from: classes.dex */
public final class ComponentInfoExtensionKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends Parcelable> List<T> readMyParcelableList(Parcel parcel, List<T> list, ClassLoader classLoader) {
        int readInt = parcel.readInt();
        if (readInt == -1) {
            list.clear();
            return list;
        }
        int size = list.size();
        int i6 = 0;
        while (i6 < size && i6 < readInt) {
            list.set(i6, parcel.readParcelable(classLoader));
            i6++;
        }
        while (i6 < readInt) {
            list.add(parcel.readParcelable(classLoader));
            i6++;
        }
        while (i6 < size) {
            list.remove(readInt);
            i6++;
        }
        return list;
    }

    public static final <T extends Parcelable> void writeMyParcelableList(Parcel parcel, List<? extends T> list, int i6) {
        if (list == null) {
            parcel.writeInt(-1);
            return;
        }
        int size = list.size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            parcel.writeParcelable(list.get(i7), i6);
        }
    }
}
