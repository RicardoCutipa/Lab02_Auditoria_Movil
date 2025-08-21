package com.snaptube.search.engine;

import androidx.annotation.Keep;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.SearchResult;
/* loaded from: classes4.dex */
public interface IVideoSearchEngine {
    @Keep
    String getName();

    boolean isEnabled();

    @Keep
    SearchResult listChannel(String str, String str2) throws SearchException;

    @Keep
    SearchResult listPlaylist(String str, String str2) throws SearchException;

    @Keep
    SearchResult query(String str, String str2, String str3, String str4, String str5, String str6) throws SearchException;
}
