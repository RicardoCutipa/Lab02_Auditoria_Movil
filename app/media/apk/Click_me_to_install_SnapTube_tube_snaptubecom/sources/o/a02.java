package o;

import com.bykv.vk.openvk.EW.EW.NP.NP.seu;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.InputStream;
import java.util.List;
/* loaded from: classes.dex */
public abstract class a02 {
    public List a;
    public uj9 b;

    public abstract int a();

    public seu.b b(String str) {
        List list;
        if (str != null && (list = this.a) != null && list.size() > 0) {
            for (seu.b bVar : this.a) {
                if (str.equals(bVar.a)) {
                    return bVar;
                }
            }
        }
        return null;
    }

    public String c(int i) {
        switch (i) {
            case 200:
                return "OK";
            case 201:
                return "Created";
            case AD_CONSUMED_VALUE:
                return "Accepted";
            case AD_IS_LOADING_VALUE:
                return "Non-Authoritative";
            case AD_ALREADY_LOADED_VALUE:
                return "No Content";
            case AD_IS_PLAYING_VALUE:
                return "Reset Content";
            case AD_ALREADY_FAILED_VALUE:
                return "Partial Content";
            default:
                switch (i) {
                    case 300:
                        return "Multiple Choices";
                    case MRAID_ERROR_VALUE:
                        return "Moved Permanently";
                    case INVALID_IFA_STATUS_VALUE:
                        return "Temporary Redirect";
                    case 303:
                        return "See Other";
                    case AD_EXPIRED_VALUE:
                        return "Not Modified";
                    case MRAID_BRIDGE_ERROR_VALUE:
                        return "Use Proxy";
                    default:
                        switch (i) {
                            case 400:
                                return "Bad Request";
                            case 401:
                                return "Unauthorized";
                            case 402:
                                return "Payment Required";
                            case 403:
                                return "Forbidden";
                            case 404:
                                return "Not Found";
                            case 405:
                                return "Method Not Allowed";
                            case 406:
                                return "Not Acceptable";
                            case TTAdConstant.DOWNLOAD_APP_INFO_CODE /* 407 */:
                                return "Proxy Authentication Required";
                            case TTAdConstant.DOWNLOAD_URL_CODE /* 408 */:
                                return "Request Time-Out";
                            case TTAdConstant.IMAGE_LIST_CODE /* 409 */:
                                return "Conflict";
                            case TTAdConstant.IMAGE_LIST_SIZE_CODE /* 410 */:
                                return "Gone";
                            case TTAdConstant.IMAGE_CODE /* 411 */:
                                return "Length Required";
                            case TTAdConstant.IMAGE_URL_CODE /* 412 */:
                                return "Precondition Failed";
                            case TTAdConstant.VIDEO_INFO_CODE /* 413 */:
                                return "Request Entity Too Large";
                            case TTAdConstant.VIDEO_URL_CODE /* 414 */:
                                return "Request-URI Too Large";
                            case TTAdConstant.VIDEO_COVER_URL_CODE /* 415 */:
                                return "Unsupported Media Type";
                            default:
                                switch (i) {
                                    case 500:
                                        return "Internal Server Error";
                                    case PglCryptUtils.LOAD_SO_FAILED /* 501 */:
                                        return "Not Implemented";
                                    case PglCryptUtils.INPUT_INVALID /* 502 */:
                                        return "Bad Gateway";
                                    case PglCryptUtils.COMPRESS_FAILED /* 503 */:
                                        return "Service Unavailable";
                                    case PglCryptUtils.BASE64_FAILED /* 504 */:
                                        return "Gateway Timeout";
                                    case PglCryptUtils.ENCRYPT_FAILED /* 505 */:
                                        return "HTTP Version Not Supported";
                                    default:
                                        return "";
                                }
                        }
                }
        }
    }

    public abstract String d(String str, String str2);

    public abstract boolean e();

    public abstract InputStream f();

    public abstract String g();

    public abstract List h();

    public abstract String i();

    public uj9 j() {
        return this.b;
    }
}
