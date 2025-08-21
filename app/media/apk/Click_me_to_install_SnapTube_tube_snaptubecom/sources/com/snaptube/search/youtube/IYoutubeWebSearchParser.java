package com.snaptube.search.youtube;

import com.snaptube.search.HttpGetRequest;
import com.snaptube.search.SearchResult;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
/* loaded from: classes4.dex */
public interface IYoutubeWebSearchParser {

    @Target({ElementType.PARAMETER, ElementType.METHOD, ElementType.FIELD})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes4.dex */
    public @interface SearchType {
    }

    SearchResult a(HttpGetRequest httpGetRequest, String str, String str2, String str3);

    HttpGetRequest b(String str, String str2, String str3, String str4, String str5);

    SearchResult c(HttpGetRequest httpGetRequest, String str, String str2);

    HttpGetRequest d(String str, String str2, String str3);
}
