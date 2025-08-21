package com.google.firebase.crashlytics.internal.persistence;

import android.content.Context;
import com.google.firebase.crashlytics.internal.Logger;
import java.io.File;
/* loaded from: classes.dex */
public class FileStoreImpl implements FileStore {
    public static final String FILES_PATH = ".com.google.firebase.crashlytics";

    /* renamed from: a  reason: collision with root package name */
    public final Context f916a;

    public FileStoreImpl(Context context) {
        this.f916a = context;
    }

    @Override // com.google.firebase.crashlytics.internal.persistence.FileStore
    public File getFilesDir() {
        File file = new File(this.f916a.getFilesDir(), FILES_PATH);
        if (!file.exists() && !file.mkdirs()) {
            Logger.getLogger().w("Couldn't create file");
            return null;
        }
        return file;
    }

    @Override // com.google.firebase.crashlytics.internal.persistence.FileStore
    public String getFilesDirPath() {
        return new File(this.f916a.getFilesDir(), FILES_PATH).getPath();
    }
}
