package com.codeleven.joomerchant.http;

import org.json.JSONException;

public interface OkHttpNetworkInterface {

    /**
     * get post response data
     */
    void onResponseReceived(String data, String requestedURL) throws JSONException;



    /**
     * send error details
     */
    void onNetworkError(String errorDetail, String requestedURL);

    /**
     * pass comments through the interface
     */
    void onCommentsReceived(String comment, String URL);
}

