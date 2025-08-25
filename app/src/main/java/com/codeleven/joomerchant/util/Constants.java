package com.codeleven.joomerchant.util;


public class Constants {


    public static final String URL_BASE_API = "";

    public static final String URL_LOGIN = URL_BASE_API +"merlogin";

    public static final String URL_PENDING_CHECK = URL_BASE_API +"pendings";

    public static final String URL_PENDING_DINE_CHECK = URL_BASE_API +"dpendings";

    public static final String URL_PENDING_DINE_PAYNOW_CHECK = URL_BASE_API +"ppendings";

    public static final String URL_GETORDER_PENDING = URL_BASE_API +"merpending";

    public static final String URL_GETORDER_DINEIN_PENDING = URL_BASE_API +"merdpending";

    public static final String URL_GETALL_ORDER = URL_BASE_API +"merallorders";

    public static final String URL_GETTODAY_ORDER = URL_BASE_API +"mertodayorders";

    public static final String URL_GETALL_DINE_ORDER = URL_BASE_API +"merdallorders";

    public static final String URL_NEW_OREDER = URL_BASE_API +"merneworder";

    public static final String URL_BOOKING_ORDER= URL_BASE_API +"merallbooking";

    public static final String URL_PENDING_BOOKING_ORDER= URL_BASE_API +"merpendingbooking";

    public static final String URL_GETORDERNEW_background = "merpending";

    public static final String URL_GETORDER_DINE_DETAILS = URL_BASE_API+"merdorderdetails?orderid=";

    public static final String URL_GETORDER_DETAILS = URL_BASE_API+"merorderdetails?orderid=";

    public static final String URL_ORDER_ACCEPT = URL_BASE_API+"meraccept";

    public static final String URL_ORDER_REJECT = URL_BASE_API+"merreject";

    public static final String URL_ORDER_DINE_ACCEPT = URL_BASE_API+"merdaccept";

    public static final String URL_GETALL_DINE_PAY_ORDER = URL_BASE_API +"merpallorders";

    public static final String URL_GETALL_DINE_PAY_ORDER_DETAILS = URL_BASE_API +"merporderdetails?orderid=";

    public static final String URL_GETALL_DINE_PAY_ORDER_ACCEPT = URL_BASE_API +"merpaccept";

    public static final String URL_BOOKING_ORDER_DETAILS = URL_BASE_API+"merbookdetails";

    public static final String URL_BOOKING__ACCEPT = URL_BASE_API+"merbookaccept";

    public static final String URL_BOOKING_REJECT = URL_BASE_API+"merbookrejects";

    public static final String URL_ALL_BOOKING_ORDER= URL_BASE_API+"merallbooking";

    public static final String URL_INSERT_USERID= URL_BASE_API+"merdeid";

    public static final String URL_GET_VOUCHER_LIST= URL_BASE_API+"merpendingvoucher";

    public static final String URL_GET_VOUCHER_DETAIL= URL_BASE_API+"mervoucherdetails";

    public static final String URL_GET_VOUCHER_ACCEPT= URL_BASE_API+"mervoucheraccept";

    public static final String URL_GET_VOUCHER_ALL= URL_BASE_API+"merallvoucher";

    public static final String URL_END_OF_DAY_REPORT= URL_BASE_API+"merreport";

    public static Boolean alramstart= false;




}
