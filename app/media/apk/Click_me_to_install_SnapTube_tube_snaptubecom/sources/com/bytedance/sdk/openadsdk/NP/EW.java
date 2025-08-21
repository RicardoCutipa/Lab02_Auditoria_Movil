package com.bytedance.sdk.openadsdk.NP;

import com.bytedance.sdk.component.utils.bTk;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes.dex */
public abstract class EW {
    protected boolean EW = false;
    private final ExecutorService NP = Executors.newSingleThreadExecutor();

    /* renamed from: com.bytedance.sdk.openadsdk.NP.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class CallableC0132EW implements Callable<Void> {
        private final File NP;

        @Override // java.util.concurrent.Callable
        /* renamed from: EW */
        public Void call() throws Exception {
            EW.this.NP(this.NP);
            return null;
        }

        private CallableC0132EW(File file) {
            this.NP = file;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(File file) throws IOException {
        if (this.EW) {
            List<File> EW = bTk.EW(file);
            EW.toString();
            EW(EW);
            return;
        }
        try {
            bTk.NP(file);
        } catch (Throwable unused) {
        }
        EW(bTk.EW(file.getParentFile()));
    }

    public abstract void EW(List<File> list);

    public abstract boolean EW(long j, int i);

    public abstract boolean EW(File file, long j, int i);

    public void EW(File file) throws IOException {
        this.NP.submit(new CallableC0132EW(file));
    }

    public long NP(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }
}
