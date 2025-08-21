package com.snaptube.plugin.extension.chooseformat.subtitles;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.subtitle.Subtitle;
import com.snaptube.plugin.extension.chooseformat.subtitles.pojo.SubtitleChoiceEntity;
import com.snaptube.premium.R;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import o.cr3;
import o.cz4;
import o.gt8;
import o.vu0;
import o.zd0;
/* loaded from: classes3.dex */
public final class SubtitleChoiceViewModel extends gt8 {
    public final cz4 a;
    public final LiveData b;

    public SubtitleChoiceViewModel() {
        cz4 cz4Var = new cz4();
        this.a = cz4Var;
        this.b = cz4Var;
    }

    public final LiveData C() {
        return this.b;
    }

    public final void N(LifecycleCoroutineScope lifecycleCoroutineScope, VideoInfo videoInfo, boolean z) {
        List<Subtitle> subtitles;
        cr3.f(lifecycleCoroutineScope, "lifecycleScope");
        if (videoInfo != null && (subtitles = videoInfo.getSubtitles()) != null && !subtitles.isEmpty()) {
            zd0.d(lifecycleCoroutineScope, null, null, new SubtitleChoiceViewModel$initData$1(this, videoInfo, z, null), 3, null);
        } else {
            this.a.p(vu0.j());
        }
    }

    public final List y(List list, boolean z) {
        String str;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        List g = SubtitleManager.g(list, z);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Subtitle subtitle = (Subtitle) it2.next();
            boolean contains = g.contains(subtitle);
            int h = subtitle.h();
            if (h != 0) {
                if (h == 1) {
                    linkedList2.add(new SubtitleChoiceEntity(2, subtitle.d(), contains, subtitle));
                }
            } else {
                linkedList.add(new SubtitleChoiceEntity(2, subtitle.d(), contains, subtitle));
            }
        }
        ArrayList arrayList = new ArrayList();
        String str2 = null;
        if (!linkedList.isEmpty()) {
            SubtitleChoiceEntity.a aVar = SubtitleChoiceEntity.Companion;
            Context appContext = GlobalConfig.getAppContext();
            if (appContext != null) {
                str = appContext.getString(R.string.subtitles_cc);
            } else {
                str = null;
            }
            arrayList.add(aVar.a(str));
            arrayList.addAll(linkedList);
        }
        if (!linkedList2.isEmpty()) {
            SubtitleChoiceEntity.a aVar2 = SubtitleChoiceEntity.Companion;
            Context appContext2 = GlobalConfig.getAppContext();
            if (appContext2 != null) {
                str2 = appContext2.getString(R.string.auto_translate);
            }
            arrayList.add(aVar2.a(str2));
            arrayList.addAll(linkedList2);
        }
        return arrayList;
    }
}
