package com.google.firebase.crashlytics.internal.log;

import android.content.Context;
import c.b;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.util.Set;
/* loaded from: classes.dex */
public class LogFileManager {

    /* renamed from: d  reason: collision with root package name */
    public static final NoopLogStore f679d = new NoopLogStore();

    /* renamed from: a  reason: collision with root package name */
    public final Context f680a;

    /* renamed from: b  reason: collision with root package name */
    public final DirectoryProvider f681b;

    /* renamed from: c  reason: collision with root package name */
    public FileLogStore f682c;

    /* loaded from: classes.dex */
    public interface DirectoryProvider {
        File getLogFileDir();
    }

    /* loaded from: classes.dex */
    public static final class NoopLogStore implements FileLogStore {
        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        public void closeLogFile() {
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        public void deleteLogFile() {
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        public byte[] getLogAsBytes() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        public String getLogAsString() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        public void writeToLog(long j6, String str) {
        }
    }

    public LogFileManager(Context context, DirectoryProvider directoryProvider) {
        this(context, directoryProvider, null);
    }

    public void clearLog() {
        this.f682c.deleteLogFile();
    }

    public void discardOldLogFiles(Set<String> set) {
        File[] listFiles = this.f681b.getLogFileDir().listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                String name = file.getName();
                int lastIndexOf = name.lastIndexOf(".temp");
                if (lastIndexOf != -1) {
                    name = name.substring(20, lastIndexOf);
                }
                if (!set.contains(name)) {
                    file.delete();
                }
            }
        }
    }

    public byte[] getBytesForLog() {
        return this.f682c.getLogAsBytes();
    }

    public String getLogString() {
        return this.f682c.getLogAsString();
    }

    public final void setCurrentSession(String str) {
        this.f682c.closeLogFile();
        this.f682c = f679d;
        if (str == null) {
            return;
        }
        if (!CommonUtils.getBooleanResourceValue(this.f680a, "com.crashlytics.CollectCustomLogs", true)) {
            Logger.getLogger().d("Preferences requested no custom logs. Aborting log file creation.");
            return;
        }
        this.f682c = new QueueFileLogStore(new File(this.f681b.getLogFileDir(), b.b("crashlytics-userlog-", str, ".temp")));
    }

    public void writeToLog(long j6, String str) {
        this.f682c.writeToLog(j6, str);
    }

    public LogFileManager(Context context, DirectoryProvider directoryProvider, String str) {
        this.f680a = context;
        this.f681b = directoryProvider;
        this.f682c = f679d;
        setCurrentSession(str);
    }
}
