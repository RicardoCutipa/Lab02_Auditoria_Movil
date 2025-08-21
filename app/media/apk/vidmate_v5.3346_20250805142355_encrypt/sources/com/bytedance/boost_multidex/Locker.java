package com.bytedance.boost_multidex;

import c.b;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class Locker {
    private FileLock cacheLock;
    private FileChannel lockChannel;
    private File lockFile;
    private RandomAccessFile lockRaf;

    public Locker(File file) {
        this.lockFile = file;
    }

    public void close() {
        FileLock fileLock = this.cacheLock;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (IOException unused) {
            }
        }
        Monitor monitor = Monitor.get();
        StringBuilder c6 = b.c("Released lock ");
        c6.append(this.lockFile.getPath());
        monitor.logInfo(c6.toString());
        Utility.closeQuietly(this.lockChannel);
        Utility.closeQuietly(this.lockRaf);
    }

    public void lock() {
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.lockFile, "rw");
        this.lockRaf = randomAccessFile;
        try {
            this.lockChannel = randomAccessFile.getChannel();
            try {
                Monitor monitor = Monitor.get();
                monitor.logInfo("Blocking on lock " + this.lockFile.getPath());
                this.cacheLock = this.lockChannel.lock();
                Monitor monitor2 = Monitor.get();
                monitor2.logInfo("Acquired on lock " + this.lockFile.getPath());
            } catch (IOException e) {
                Utility.closeQuietly(this.lockChannel);
                throw e;
            }
        } catch (IOException e6) {
            Utility.closeQuietly(this.lockRaf);
            throw e6;
        }
    }

    public boolean test() {
        Monitor monitor;
        StringBuilder sb;
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.lockFile, "rw");
        this.lockRaf = randomAccessFile;
        this.lockChannel = randomAccessFile.getChannel();
        boolean z5 = false;
        try {
            try {
                Monitor monitor2 = Monitor.get();
                monitor2.logInfo("Blocking on lock " + this.lockFile.getPath());
                FileLock tryLock = this.lockChannel.tryLock();
                this.cacheLock = tryLock;
                if (tryLock != null) {
                    z5 = true;
                }
                monitor = Monitor.get();
                sb = new StringBuilder();
            } catch (IOException unused) {
                Monitor monitor3 = Monitor.get();
                monitor3.logInfo("Aborting on lock " + this.lockFile.getPath());
                monitor = Monitor.get();
                sb = new StringBuilder();
            }
            sb.append("Acquired on lock ");
            sb.append(this.lockFile.getPath());
            monitor.logInfo(sb.toString());
            return z5;
        } catch (Throwable th) {
            Monitor monitor4 = Monitor.get();
            StringBuilder c6 = b.c("Acquired on lock ");
            c6.append(this.lockFile.getPath());
            monitor4.logInfo(c6.toString());
            throw th;
        }
    }
}
