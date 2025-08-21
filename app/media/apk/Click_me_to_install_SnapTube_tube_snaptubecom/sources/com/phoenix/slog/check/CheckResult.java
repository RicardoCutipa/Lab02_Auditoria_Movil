package com.phoenix.slog.check;

import androidx.annotation.Keep;
import com.google.gson.annotations.Expose;
@Keep
/* loaded from: classes3.dex */
public class CheckResult {
    @Expose
    public long hostBackOff;
    @Expose
    public boolean upload;
    @Expose
    public long urlBackOff;
}
