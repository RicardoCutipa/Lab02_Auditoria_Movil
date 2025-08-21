package com.vungle.ads.internal.task;

import com.snaptube.dataadapter.plugin.YouTubePlugin;
import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/vungle/ads/internal/task/JobCreator;", "", YouTubePlugin.METHOD_CRATE, "Lcom/vungle/ads/internal/task/Job;", Format.Fields.TAG, "", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes4.dex */
public interface JobCreator {
    @NotNull
    Job create(@NotNull String str) throws UnknownTagException;
}
