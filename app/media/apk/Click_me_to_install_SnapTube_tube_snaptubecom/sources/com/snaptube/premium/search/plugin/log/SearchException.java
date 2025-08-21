package com.snaptube.premium.search.plugin.log;

import androidx.annotation.Keep;
import com.youtube.netwrok.HttpException;
import o.re6;
@Keep
/* loaded from: classes4.dex */
public class SearchException extends Exception {
    private SearchError error;
    private String errorJson;
    private int httpErrorCode;
    private boolean isLoadMore;

    public SearchException(SearchError searchError) {
        this.isLoadMore = false;
        this.httpErrorCode = -1;
        this.error = searchError;
    }

    public static SearchException fill(SearchException searchException, Throwable th) {
        if (searchException == th) {
            return searchException;
        }
        while (th != null) {
            String name = th.getClass().getName();
            if (name.equals(SearchException.class.getName())) {
                Object a = re6.a(th, "getHttpErrorCode");
                if (a != null) {
                    searchException.setHttpErrorCode(((Integer) a).intValue());
                }
                Object a2 = re6.a(th, "isLoadMore");
                if (a2 != null) {
                    searchException.setLoadMore(((Boolean) a2).booleanValue());
                }
                Object a3 = re6.a(th, "getErrorJson");
                if (a3 != null) {
                    searchException.setErrorJson((String) a3);
                }
                return searchException;
            } else if (name.equals(HttpException.class.getName())) {
                Object a4 = re6.a(th, "getHttpCode");
                if (a4 != null) {
                    searchException.setHttpErrorCode(((Integer) a4).intValue());
                }
                return searchException;
            } else {
                th = th.getCause();
            }
        }
        return searchException;
    }

    public SearchError getError() {
        return this.error;
    }

    public String getErrorJson() {
        return this.errorJson;
    }

    public int getHttpErrorCode() {
        return this.httpErrorCode;
    }

    public boolean isLoadMore() {
        return this.isLoadMore;
    }

    public void setErrorJson(String str) {
        this.errorJson = str;
    }

    public void setHttpErrorCode(int i) {
        this.httpErrorCode = i;
    }

    public void setLoadMore(boolean z) {
        this.isLoadMore = z;
    }

    public SearchException(SearchError searchError, String str) {
        super(str);
        this.isLoadMore = false;
        this.httpErrorCode = -1;
        this.error = searchError;
    }

    public SearchException(SearchError searchError, String str, String str2) {
        super(str2);
        this.isLoadMore = false;
        this.httpErrorCode = -1;
        this.errorJson = str;
        this.error = searchError;
    }

    public SearchException(SearchError searchError, Throwable th) {
        super(th);
        this.isLoadMore = false;
        this.httpErrorCode = -1;
        this.error = searchError;
    }
}
