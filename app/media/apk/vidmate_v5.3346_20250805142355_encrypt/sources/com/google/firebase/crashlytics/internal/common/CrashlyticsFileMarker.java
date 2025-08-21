package com.google.firebase.crashlytics.internal.common;

import c.b;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.IOException;
/* loaded from: classes.dex */
class CrashlyticsFileMarker {

    /* renamed from: a  reason: collision with root package name */
    public final String f624a;

    /* renamed from: b  reason: collision with root package name */
    public final FileStore f625b;

    public CrashlyticsFileMarker(String str, FileStore fileStore) {
        this.f624a = str;
        this.f625b = fileStore;
    }

    public boolean create() {
        try {
            return new File(this.f625b.getFilesDir(), this.f624a).createNewFile();
        } catch (IOException e) {
            Logger logger = Logger.getLogger();
            StringBuilder c6 = b.c("Error creating marker: ");
            c6.append(this.f624a);
            logger.e(c6.toString(), e);
            return false;
        }
    }

    public boolean isPresent() {
        return new File(this.f625b.getFilesDir(), this.f624a).exists();
    }

    public boolean remove() {
        return new File(this.f625b.getFilesDir(), this.f624a).delete();
    }
}
