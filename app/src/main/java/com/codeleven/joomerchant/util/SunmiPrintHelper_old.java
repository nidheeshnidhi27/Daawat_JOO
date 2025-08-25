package com.codeleven.joomerchant.util;

import static com.codeleven.joomerchant.util.Session.PREF_NAME;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.RemoteException;
import android.util.Log;
import android.widget.Toast;

import com.codeleven.joomerchant.Model.Addon;
import com.codeleven.joomerchant.Model.bookingdetaildatamodel;
import com.codeleven.joomerchant.Model.endofreportmodelData;
import com.codeleven.joomerchant.Model.orderdetailmodel;
import com.codeleven.joomerchant.Model.ordermodel;
import com.codeleven.joomerchant.R;
import com.sunmi.peripheral.printer.ExceptionConst;
import com.sunmi.peripheral.printer.InnerLcdCallback;
import com.sunmi.peripheral.printer.InnerPrinterCallback;
import com.sunmi.peripheral.printer.InnerPrinterException;
import com.sunmi.peripheral.printer.InnerPrinterManager;
import com.sunmi.peripheral.printer.InnerResultCallback;
import com.sunmi.peripheral.printer.SunmiPrinterService;
import com.sunmi.peripheral.printer.WoyouConsts;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * <pre>
 *      This class is used to demonstrate various printing effects
 *      Developers need to repackage themselves, for details please refer to
 *      http://sunmi-ota.oss-cn-hangzhou.aliyuncs.com/DOC/resource/re_cn/Sunmiprinter%E5%BC%80%E5%8F%91%E8%80%85%E6%96%87%E6%A1%A31.1.191128.pdf
 *  </pre>
 * <p>
 * <p>
 * Referance URL https://github.com/shangmisunmi/SunmiPrinterDemo
 *
 * @author kaltin
 * @since create at 2020-02-14
 */
public class SunmiPrintHelper_old {

    public static int NoSunmiPrinter = 0x00000000;
    public static int CheckSunmiPrinter = 0x00000001;
    public static int FoundSunmiPrinter = 0x00000002;
    public static int LostSunmiPrinter = 0x00000003;

    /**
     * sunmiPrinter means checking the printer connection status
     */
    public int sunmiPrinter = CheckSunmiPrinter;
    /**
     * SunmiPrinterService for API
     */
    private SunmiPrinterService sunmiPrinterService;

    private static SunmiPrintHelper_old helper = new SunmiPrintHelper_old();

    private SunmiPrintHelper_old() {
    }

    public static SunmiPrintHelper_old getInstance() {
        return helper;
    }

    private InnerPrinterCallback innerPrinterCallback = new InnerPrinterCallback() {
        @Override
        protected void onConnected(SunmiPrinterService service) {
            sunmiPrinterService = service;
            checkSunmiPrinterService(service);
        }

        @Override
        protected void onDisconnected() {
            sunmiPrinterService = null;
            sunmiPrinter = LostSunmiPrinter;
        }
    };

    /**
     * init sunmi print service
     */
    public void initSunmiPrinterService(Context context) {
        try {
            boolean ret = InnerPrinterManager.getInstance().bindService(context, innerPrinterCallback);
            if (!ret) {
                sunmiPrinter = NoSunmiPrinter;
            }
        } catch (InnerPrinterException e) {
            e.printStackTrace();
        }
    }

    /**
     * deInit sunmi print service
     */
    public void deInitSunmiPrinterService(Context context) {
        try {
            if (sunmiPrinterService != null) {
                InnerPrinterManager.getInstance().unBindService(context, innerPrinterCallback);
                sunmiPrinterService = null;
                sunmiPrinter = LostSunmiPrinter;
            }
        } catch (InnerPrinterException e) {
            e.printStackTrace();
        }
    }

    /**
     * Check the printer connection,
     * like some devices do not have a printer but need to be connected to the cash drawer through a print service
     */
    private void checkSunmiPrinterService(SunmiPrinterService service) {
        boolean ret = false;
        try {
            ret = InnerPrinterManager.getInstance().hasPrinter(service);
        } catch (InnerPrinterException e) {
            e.printStackTrace();
        }
        sunmiPrinter = ret ? FoundSunmiPrinter : NoSunmiPrinter;
    }

    /**
     * Some conditions can cause interface calls to fail
     * For example: the version is too low、device does not support
     * You can see {@link ExceptionConst}
     * So you have to handle these exceptions
     */
    private void handleRemoteException(RemoteException e) {
        //TODO process when get one exception
    }

    /**
     * send esc cmd
     */
    public void sendRawData(byte[] data) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }
        try {
            sunmiPrinterService.sendRAWData(data, null);
        } catch (RemoteException e) {
            handleRemoteException(e);
        }
    }

    /**
     * Printer cuts paper and throws exception on machines without a cutter
     */
    public void cutpaper() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }
        try {
            sunmiPrinterService.cutPaper(null);
        } catch (RemoteException e) {
            handleRemoteException(e);
        }
    }

    /**
     * Initialize the printer
     * All style settings will be restored to default
     */
    public void initPrinter() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }
        try {
            sunmiPrinterService.printerInit(null);
        } catch (RemoteException e) {
            handleRemoteException(e);
        }
    }

    /**
     * paper feed three lines
     * Not disabled when line spacing is set to 0
     */
    public void print3Line() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            sunmiPrinterService.lineWrap(3, null);
        } catch (RemoteException e) {
            handleRemoteException(e);
        }
    }

    /**
     * Get printer serial number
     */
    public String getPrinterSerialNo() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return "";
        }
        try {
            return sunmiPrinterService.getPrinterSerialNo();
        } catch (RemoteException e) {
            handleRemoteException(e);
            return "";
        }
    }

    /**
     * Get device model
     */
    public String getDeviceModel() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return "";
        }
        try {
            return sunmiPrinterService.getPrinterModal();
        } catch (RemoteException e) {
            handleRemoteException(e);
            return "";
        }
    }

    /**
     * Get firmware version
     */
    public String getPrinterVersion() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return "";
        }
        try {
            return sunmiPrinterService.getPrinterVersion();
        } catch (RemoteException e) {
            handleRemoteException(e);
            return "";
        }
    }

    /**
     * Get paper specifications
     */
    public String getPrinterPaper() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return "";
        }
        try {
            return sunmiPrinterService.getPrinterPaper() == 1 ? "58mm" : "80mm";
        } catch (RemoteException e) {
            handleRemoteException(e);
            return "";
        }
    }

    /**
     * Get paper specifications
     */
    public void getPrinterHead(InnerResultCallback callbcak) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }
        try {
            sunmiPrinterService.getPrinterFactory(callbcak);
        } catch (RemoteException e) {
            handleRemoteException(e);
        }
    }

    /**
     * Get printing distance since boot
     * Get printing distance through interface callback since 1.0.8(printerlibrary)
     */
    public void getPrinterDistance(InnerResultCallback callback) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }
        try {
            sunmiPrinterService.getPrintedLength(callback);
        } catch (RemoteException e) {
            handleRemoteException(e);
        }
    }

    /**
     * Set printer alignment
     */
    public void setAlign(int align) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }
        try {
            sunmiPrinterService.setAlignment(align, null);
        } catch (RemoteException e) {
            handleRemoteException(e);
        }
    }

    /**
     * Due to the distance between the paper hatch and the print head,
     * the paper needs to be fed out automatically
     * But if the Api does not support it, it will be replaced by printing three lines
     */
    public void feedPaper() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            sunmiPrinterService.autoOutPaper(null);
        } catch (RemoteException e) {
            print3Line();
        }
    }

    /**
     * print text
     * setPrinterStyle:Api require V4.2.22 or later, So use esc cmd instead when not supported
     * More settings reference documentation {@link WoyouConsts}
     * printTextWithFont:
     * Custom fonts require V4.14.0 or later!
     * You can put the custom font in the 'assets' directory and Specify the font name parameters
     * in the Api.
     */
    public void printText(String content, float size, boolean isBold, boolean isUnderLine, String typeface) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            try {
                sunmiPrinterService.setPrinterStyle(WoyouConsts.ENABLE_BOLD, isBold ? WoyouConsts.ENABLE : WoyouConsts.DISABLE);
            } catch (RemoteException e) {
                if (isBold) {
                    sunmiPrinterService.sendRAWData(ESCUtil.boldOn(), null);
                } else {
                    sunmiPrinterService.sendRAWData(ESCUtil.boldOff(), null);
                }
            }
            try {
                sunmiPrinterService.setPrinterStyle(WoyouConsts.ENABLE_UNDERLINE, isUnderLine ? WoyouConsts.ENABLE : WoyouConsts.DISABLE);
            } catch (RemoteException e) {
                if (isUnderLine) {
                    sunmiPrinterService.sendRAWData(ESCUtil.underlineWithOneDotWidthOn(), null);
                } else {
                    sunmiPrinterService.sendRAWData(ESCUtil.underlineOff(), null);
                }
            }
            sunmiPrinterService.printTextWithFont(content, typeface, size, null);
        } catch (RemoteException e) {
            e.printStackTrace();
        }

    }

    /**
     * print Bar Code
     */
    public void printBarCode(String data, int symbology, int height, int width, int textposition) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            sunmiPrinterService.printBarCode(data, symbology, height, width, textposition, null);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * print Qr Code
     */
    public void printQr(String data, int modulesize, int errorlevel) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            sunmiPrinterService.printQRCode(data, modulesize, errorlevel, null);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Print a row of a table
     */
    public void printTable(String[] txts, int[] width, int[] align) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            sunmiPrinterService.printColumnsString(txts, width, align, null);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Print pictures and text in the specified orde
     * After the picture is printed,
     * the line feed output needs to be called,
     * otherwise it will be saved in the cache
     * In this example, the image will be printed because the print text content is added
     */
    public void printBitmap(Bitmap bitmap, int orientation) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            if (orientation == 0) {
                sunmiPrinterService.printBitmap(bitmap, null);
                sunmiPrinterService.printText("横向排列\n", null);
                sunmiPrinterService.printBitmap(bitmap, null);
                sunmiPrinterService.printText("横向排列\n", null);
            } else {
                sunmiPrinterService.printBitmap(bitmap, null);
                sunmiPrinterService.printText("\n纵向排列\n", null);
                sunmiPrinterService.printBitmap(bitmap, null);
                sunmiPrinterService.printText("\n纵向排列\n", null);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Gets whether the current printer is in black mark mode
     */
    public boolean isBlackLabelMode() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return false;
        }
        try {
            return sunmiPrinterService.getPrinterMode() == 1;
        } catch (RemoteException e) {
            return false;
        }
    }

    /**
     * Gets whether the current printer is in label-printing mode
     */
    public boolean isLabelMode() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return false;
        }
        try {
            return sunmiPrinterService.getPrinterMode() == 2;
        } catch (RemoteException e) {
            return false;
        }
    }

    /**
     * Transaction printing:
     * enter->print->exit(get result) or
     * enter->first print->commit(get result)->twice print->commit(get result)->exit(don't care
     * result)
     */
    public void printTrans(Context context, InnerResultCallback callbcak) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            sunmiPrinterService.enterPrinterBuffer(true);
            printExample(context);
            sunmiPrinterService.exitPrinterBufferWithCallback(true, callbcak);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Open cash box
     * This method can be used on Sunmi devices with a cash drawer interface
     * If there is no cash box (such as V1、P1) or the call fails, an exception will be thrown
     * <p>
     * Reference to https://docs.sunmi.com/general-function-modules/external-device-debug/cash-box-driver/}
     */
    public void openCashBox() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            sunmiPrinterService.openDrawer(null);
        } catch (RemoteException e) {
            handleRemoteException(e);
        }
    }

    /**
     * LCD screen control
     *
     * @param flag 1 —— Initialization
     *             2 —— Light up screen
     *             3 —— Extinguish screen
     *             4 —— Clear screen contents
     */
    public void controlLcd(int flag) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            sunmiPrinterService.sendLCDCommand(flag);
        } catch (RemoteException e) {
            handleRemoteException(e);
        }
    }

    /**
     * Display text SUNMI,font size is 16 and format is fill
     * sendLCDFillString(txt, size, fill, callback)
     * Since the screen pixel height is 40, the font should not exceed 40
     */
    public void sendTextToLcd() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            sunmiPrinterService.sendLCDFillString("SUNMI", 16, true, new InnerLcdCallback() {
                @Override
                public void onRunResult(boolean show) throws RemoteException {
                    //TODO handle result
                }
            });
        } catch (RemoteException e) {
            e.printStackTrace();
        }

    }

    /**
     * Display two lines and one empty line in the middle
     */
    public void sendTextsToLcd() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            String[] texts = {"SUNMI", null, "SUNMI"};
            int[] align = {2, 1, 2};
            sunmiPrinterService.sendLCDMultiString(texts, align, new InnerLcdCallback() {
                @Override
                public void onRunResult(boolean show) throws RemoteException {
                    //TODO handle result
                }
            });
        } catch (RemoteException e) {
            e.printStackTrace();
        }

    }

    /**
     * Display one 128x40 pixels and opaque picture
     */
    public void sendPicToLcd(Bitmap pic) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            sunmiPrinterService.sendLCDBitmap(pic, new InnerLcdCallback() {
                @Override
                public void onRunResult(boolean show) throws RemoteException {
                    //TODO handle result
                }
            });
        } catch (RemoteException e) {
            e.printStackTrace();
        }

    }


    /**
     * print accepted or rejectd bookings
     *
     * @param model {@link TodayReportResponseData}
     */
//    TODO_NIDHI
    public void printTodayReport(endofreportmodelData model, Context context) throws RemoteException {
        System.out.println("RECEIVED -- > " + model);
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        SharedPreferences pref1 = context.getSharedPreferences("MyPrefsFont", Context.MODE_PRIVATE);
        int textFontSize = Integer.parseInt(pref1.getString("text_font_size", "28"));


        SharedPreferences pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE); // Use the same name you used during saving
        String restaurantName = pref.getString("restaurant_name", "Restaurant").toUpperCase();
        String restaurantPhone = pref.getString("restaurant_phone", "Phone");
        String address = pref.getString("address", "Address");
//        int textFontSize = Integer.parseInt(pref.getString("text_font_size", "18"));

        try {
            int paper = sunmiPrinterService.getPrinterPaper();
            sunmiPrinterService.printerInit(null);
            try {
                sunmiPrinterService.setPrinterStyle(WoyouConsts.ENABLE_BOLD, WoyouConsts.ENABLE);
            } catch (RemoteException e) {
                sunmiPrinterService.sendRAWData(ESCUtil.boldOn(), null);
            }

            sunmiPrinterService.setAlignment(1, null);
            String[] restaurantname = restaurantName.split(" ");

            if (restaurantname.length <= 2) {
                sunmiPrinterService.printTextWithFont(restaurantName + " \b \n", null, 35, null);
            } else {
                StringBuilder restNameBuilder = new StringBuilder();
                restNameBuilder.append(restaurantname[0]).append(" ").append(restaurantname[1]).append("\n");

                for (int i = 2; i < restaurantname.length; i++) {
                    restNameBuilder.append(restaurantname[i]).append(" ");
                }
                sunmiPrinterService.printTextWithFont(restNameBuilder.toString() + " \b \n", null, 35, null);
            }
            sunmiPrinterService.setAlignment(1, null);
//            sunmiPrinterService.printText(address + " \n", null);
            sunmiPrinterService.printTextWithFont(address + " \n", null, textFontSize, null);
            // restaurant mobile
            sunmiPrinterService.setAlignment(1, null);
            sunmiPrinterService.printTextWithFont(restaurantPhone + " \n", null, textFontSize, null);
//            sunmiPrinterService.printTextWithFont(restaurantPhone + " \n", null, 30, null);
            // report section
            sunmiPrinterService.printTextWithFont(" ----------------- \n", null, 30, null);
            sunmiPrinterService.printTextWithFont("TODAY'S REPORT \b \n", null, 30, null);
            sunmiPrinterService.setAlignment(0, null);
            sunmiPrinterService.printText("Total cash orders : " + model.getTotalcashorders() + " \n", null);
            sunmiPrinterService.printText("Total cash  : \u00A3" + model.getTotalcash() + " \n", null);
            sunmiPrinterService.printText("Total card orders : " + model.getTotalcardorders() + " \n", null);
            sunmiPrinterService.printText("Total card payment  : \u00A3" + model.getTotalcard() + " \n", null);
            sunmiPrinterService.printText("Total Amount  : \u00A3" + model.getTotalamount() + " \n", null);
            sunmiPrinterService.autoOutPaper(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * print accepted or rejectd bookings
     *
     * @param model         {@link BookingDetailDataItemsModel}
     * @param bookingStatus
     */

//    TODO_NIDHI
    public void printBooking(List<bookingdetaildatamodel> model, String bookingStatus, Context context) throws RemoteException {

        SharedPreferences pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE); // Use the same name you used during saving

        String restaurantName = pref.getString("restaurant_name", "Restaurant").toUpperCase();
        String restaurantPhone = pref.getString("restaurant_phone", "Phone");
        String address = pref.getString("address", "Address");
        System.out.println("RECEIVED -- > " + model);
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

//        Typeface customFont = Typeface.createFromAsset(application.getAssets(), "font/Poppins-Medium.ttf");

        //get local databse for restaurant details
//        LoginData loginResponse = JooApplication.jooDatabase.registrationDAO().getUserDetails().getData().get(0);


        try {
            int paper = sunmiPrinterService.getPrinterPaper();
            sunmiPrinterService.printerInit(null);

            //set hotel name
            try {
                sunmiPrinterService.setPrinterStyle(WoyouConsts.ENABLE_BOLD, WoyouConsts.ENABLE);
            } catch (RemoteException e) {
                sunmiPrinterService.sendRAWData(ESCUtil.boldOn(), null);
            }

            String txts_restaurant[] = new String[]{"", restaurantName, ""};
            int width_restaurant[] = new int[]{0, 5, 0}; // defines the width range with wrap content
            int align_restaurant[] = new int[]{0, 1, 0}; // 0-> left 1> center 2> right
//            sunmiPrinterService.printColumnsString(txts_restaurant, width_restaurant, align_restaurant, null);

            sunmiPrinterService.setAlignment(1, null);

            String[] restaurantname = restaurantName.split(" ");


            if (restaurantname.length <= 2)
                sunmiPrinterService.printTextWithFont(restaurantName + " \b \n", null, 35, null);
            else {
                StringBuilder restNameBuilder = new StringBuilder();
                restNameBuilder.append(restaurantname[0]);
                restNameBuilder.append(" ");
                restNameBuilder.append(restaurantname[1]);
                restNameBuilder.append(" ");
                restNameBuilder.append("\n");

                for (int i = 2; i < restaurantname.length; i++) {
                    restNameBuilder.append(restaurantname[i]);
                    restNameBuilder.append(" ");
                }

                sunmiPrinterService.printTextWithFont(restNameBuilder.toString() + " \b \n", null, 35, null);

            }

//            try {
//                sunmiPrinterService.setPrinterStyle(WoyouConsts.ENABLE_BOLD, WoyouConsts.DISABLE);
//            } catch (RemoteException e) {
//                sunmiPrinterService.sendRAWData(ESCUtil.boldOff(), null);
//            }


            // restaurant address
            sunmiPrinterService.setAlignment(1, null);
            sunmiPrinterService.printText(address + " \n", null);


            // restaurant mobile
            sunmiPrinterService.setAlignment(1, null);
            sunmiPrinterService.printTextWithFont(restaurantPhone + " \n", null, 30, null);
            sunmiPrinterService.printTextWithFont(" ----------------- \n", null, 30, null);

            //order ID -- MAKE BOLD
//            try {
//                sunmiPrinterService.setPrinterStyle(WoyouConsts.ENABLE_BOLD, WoyouConsts.ENABLE);
//            } catch (RemoteException e) {
//                sunmiPrinterService.sendRAWData(ESCUtil.boldOn(), null);
//            }
            sunmiPrinterService.setAlignment(1, null);
//            sunmiPrinterService.printText("ORDER ID " + orderDetail.getData().getId() + " \n", null);
            sunmiPrinterService.printTextWithFont("BOOKING ID : #" + model.get(0).getBookingId() + "\b \n", null, 30, null);


            sunmiPrinterService.printTextWithFont(/*"BOOKING STATUS : " +*/ bookingStatus.toUpperCase() + "\b \n", null, 30, null);
            sunmiPrinterService.printTextWithFont(" ----------------- \n", null, 30, null);

            sunmiPrinterService.setAlignment(0, null);


            sunmiPrinterService.printTextWithFont("Name : " + model.get(0).getBookingName() + "\b \n", null, 28, null);
            sunmiPrinterService.printTextWithFont("Email : " + model.get(0).getEmail() + "\b \n", null, 28, null);
            sunmiPrinterService.printTextWithFont("Ph Number : " + model.get(0).getMobile() + "\b \n", null, 28, null);
            sunmiPrinterService.printTextWithFont("Booking Notes : " + model.get(0).getBookingNotes() + "\b \n", null, 28, null);
            sunmiPrinterService.printTextWithFont("No of guests : " + model.get(0).getNumberGuest() + "\b \n", null, 28, null);
            sunmiPrinterService.printTextWithFont("Date of booking:" + model.get(0).getDateBooking() + "\b \n", null, 27, null);
            sunmiPrinterService.printTextWithFont("Time : " + model.get(0).getBookingTime() + "\b \n", null, 28, null);
            sunmiPrinterService.setAlignment(1, null);

            sunmiPrinterService.printTextWithFont(" ---------------------- \n", null, 30, null);
            sunmiPrinterService.autoOutPaper(null);
            sunmiPrinterService.printTextWithFont(" PLEASE RETAIN RECEIPT \b \n", null, 30, null);
            sunmiPrinterService.printTextWithFont(" THANK YOU \b \n", null, 30, null);
//            sunmiPrinterService.printTextWithFont(" www.joopium.com \n", null, 30, null);


            sunmiPrinterService.autoOutPaper(null);


        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * print accepted order details
     *
     * @param orderDetail     details of the order accepted
     * @param application
     * @param timeForDelivery
     */


//    TODO_NIDHI
    public void printAcceptedOrders(ordermodel orderDetail, Context context, int timeForDelivery) throws RemoteException {

        SharedPreferences pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE); // Use the same name you used during saving

        String restaurantName = pref.getString("restaurant_name", "Restaurant").toUpperCase();
        String restaurantPhone = pref.getString("restaurant_phone", "Phone");
        String address = pref.getString("address", "Address");
        System.out.println("RECEIVED -- > " + orderDetail);
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        //get local databse for restaurant details
//        LoginData loginResponse = JooApplication.jooDatabase.registrationDAO().getUserDetails().getData().get(0);

        try {
            int paper = sunmiPrinterService.getPrinterPaper();
            sunmiPrinterService.printerInit(null);

            //set hotel name
            try {
                sunmiPrinterService.setPrinterStyle(WoyouConsts.ENABLE_BOLD, WoyouConsts.ENABLE);
            } catch (RemoteException e) {
                sunmiPrinterService.sendRAWData(ESCUtil.boldOn(), null);
            }

            String txts_restaurant[] = new String[]{"", restaurantName, ""};
            int width_restaurant[] = new int[]{0, 5, 0}; // defines the width range with wrap content
            int align_restaurant[] = new int[]{0, 1, 0}; // 0-> left 1> center 2> right

            sunmiPrinterService.setAlignment(1, null);

            String[] restaurantname = restaurantName.split(" ");


            if (restaurantname.length <= 2)
                sunmiPrinterService.printTextWithFont(restaurantName + " \b \n", null, 35, null);
            else {
                StringBuilder restNameBuilder = new StringBuilder();
                restNameBuilder.append(restaurantname[0]);
                restNameBuilder.append(" ");
                restNameBuilder.append(restaurantname[1]);
                restNameBuilder.append(" ");
                restNameBuilder.append("\n");

                for (int i = 2; i < restaurantname.length; i++) {
                    restNameBuilder.append(restaurantname[i]);
                    restNameBuilder.append(" ");
                }

                sunmiPrinterService.printTextWithFont(restNameBuilder.toString() + " \b \n", null, 35, null);

            }

            // restaurant address
            sunmiPrinterService.setAlignment(1, null);
            sunmiPrinterService.printText(address + " \n", null);

            // restaurant mobile
            sunmiPrinterService.setAlignment(1, null);
            sunmiPrinterService.printTextWithFont(restaurantPhone + " \n", null, 30, null);

            sunmiPrinterService.setAlignment(1, null);
            sunmiPrinterService.printTextWithFont("ORDER ID : #" + orderDetail.getData().getId() + "\b \n", null, 35, null);

            //ORDER collection type
            sunmiPrinterService.setAlignment(1, null);
            sunmiPrinterService.printTextWithFont("** " + orderDetail.getData().getOrderType().toUpperCase() + "** \b \n", null, 35, null);

            //ORDER payment type
            sunmiPrinterService.setAlignment(1, null);

            String paymentMethod = orderDetail.getData().getPaymentMethod();
            String paymentStatus;

            if (paymentMethod.equalsIgnoreCase("cashondelivery")) {
                paymentStatus = "** NOT PAID **";
            } else {
                paymentStatus = "** PAID **";
            }

            sunmiPrinterService.printTextWithFont(paymentStatus + " \b \n", null, 30, null);

            //TIME

            String apiOrderTime = orderDetail.getData().getOrderTime(); // Example: "2025-04-22 06:33:49"
            String formattedOrderTime = "";

            try {
                // Step 1: Parse the API date-time
                SimpleDateFormat apiFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                Date date = apiFormat.parse(apiOrderTime);

                // Step 2: Reformat to "yyyy-MM-dd hh:mm a"
                SimpleDateFormat displayFormat = new SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault());
                formattedOrderTime = displayFormat.format(date);

                // Step 3: Convert AM/PM to small letters
                formattedOrderTime = formattedOrderTime.replace("AM", "am").replace("PM", "pm");

            } catch (ParseException e) {
                e.printStackTrace();
            }

// Print to Sunmi printer
            sunmiPrinterService.setAlignment(1, null);
            sunmiPrinterService.printTextWithFont(/*"TIME " +*/ formattedOrderTime + "\n", null, 25, null);


            /*sunmiPrinterService.setAlignment(1, null);
            sunmiPrinterService.printTextWithFont("TIME " + orderDetail.getData().getOrderTime() + "\b \n", null, 25, null);*/

            sunmiPrinterService.printText("--------------------------------\n", null);

            //Customer name
            sunmiPrinterService.setAlignment(0, null);
            sunmiPrinterService.printTextWithFont("Name : " + orderDetail.getData().getFirstname() + "\b", null, 25, null);
            //Customer Last name
            sunmiPrinterService.setAlignment(0, null);
            sunmiPrinterService.printTextWithFont(orderDetail.getData().getLastname() + "\b \n", null, 25, null);
            //Contact
            sunmiPrinterService.setAlignment(0, null);
            sunmiPrinterService.printTextWithFont("TEL : " + orderDetail.getData().getContactno() + "\b \n", null, 25, null);


            if (orderDetail.getData().getOrderType().trim().equals("delivery")) {
                //address
                sunmiPrinterService.setAlignment(0, null);
                sunmiPrinterService.printTextWithFont("Address : " + orderDetail.getData().getAddress() + "\b \n", null, 25, null);
                sunmiPrinterService.printTextWithFont("Postal Code : " + orderDetail.getData().getPostcode() + "\b \n", null, 25, null);

                sunmiPrinterService.setAlignment(0, null);
                sunmiPrinterService.printTextWithFont("Note : " + orderDetail.getData().getInstruction() + "\b \n", null, 25, null);
            }
            sunmiPrinterService.printText("--------------------------------\n", null);


            Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), R.drawable.ic_menu_gallery);
            sunmiPrinterService.printBitmap(bitmap, null);
            sunmiPrinterService.lineWrap(1, null);
            sunmiPrinterService.setAlignment(0, null);
            try {
                sunmiPrinterService.setPrinterStyle(WoyouConsts.SET_LINE_SPACING, 0);
            } catch (RemoteException e) {
                sunmiPrinterService.sendRAWData(new byte[]{0x1B, 0x33, 0x00}, null);
            }

            // TODO:referance here the printing part with table
            String txts[] = new String[]{"Qty", "Items", "Amt"};
            int width[] = new int[]{1, 5, 2}; // defines the width range with wrap content
            int align[] = new int[]{0, 0, 1}; // 0-> left 1> center 2> right
            sunmiPrinterService.printColumnsString(txts, width, align, null);

            if (paper == 1) {
                sunmiPrinterService.printText("--------------------------------\n", null);
            } else {
                sunmiPrinterService.printText("------------------------------------------------\n", null);
            }

            // from here loop the orders
            for (int orderIndex = 0; orderIndex < orderDetail.getDetails().size(); orderIndex++) {
                List<Addon> addonItem = orderDetail.getDetails().get(orderIndex).getAddon();

                orderdetailmodel detailsItem = orderDetail.getDetails().get(orderIndex);

                try {
                    sunmiPrinterService.setPrinterStyle(WoyouConsts.ENABLE_BOLD, WoyouConsts.ENABLE);
                } catch (RemoteException e) {
                    sunmiPrinterService.sendRAWData(ESCUtil.boldOn(), null);
                }

                txts[0] = String.valueOf(detailsItem.getQuantity());
                txts[1] = detailsItem.getItem().toUpperCase();
                txts[2] = detailsItem.getAmount();

                sunmiPrinterService.printColumnsString(txts, width, align, null);


                if (addonItem.get(0).getAdName().isBlank()) {
                    System.out.println("NO NOTES");
                } else {
                    for (Addon itemAddom : addonItem) {
                        txts[0] = "";
                        txts[1] = itemAddom.getAdQty() + " * " + itemAddom.getAdName();
                        txts[2] = itemAddom.getAdPrice();
                        sunmiPrinterService.printColumnsString(txts, width, align, null);
                    }
                }

                if (!detailsItem.getOther().equals(""))
//                    printText("Note :" + detailsItem.getOther(), 25, false, true, "font/Poppins-Medium.ttf");
                    sunmiPrinterService.printTextWithFont("Note : " + detailsItem.getOther() + "\b \n", null, 25, null);

            }


            if (paper == 1) {
                sunmiPrinterService.printText("--------------------------------\n", null);
            } else {
                sunmiPrinterService.printText("------------------------------------------------\n", null);
            }

            // print sub total , discount , total to pay, accepted for ( show current date with time )
            sunmiPrinterService.setAlignment(2, null);
            sunmiPrinterService.printTextWithFont("SUB TOTAL : " + context.getString(R.string.currentType) + orderDetail.getData().getSubTotal() + "\b \n", null, 25, null);
            sunmiPrinterService.setAlignment(2, null);
            sunmiPrinterService.printTextWithFont("DISCOUNT : " + context.getString(R.string.currentType) + orderDetail.getData().getDiscount() + "\b \n", null, 23, null);
            if (!orderDetail.getData().getDeliveryfee().equals("")) {
                sunmiPrinterService.printTextWithFont("DELIVERY FEE : " + context.getString(R.string.currentType) + orderDetail.getData().getDeliveryfee() + "\b \n", null, 23, null);
            }
            sunmiPrinterService.setAlignment(2, null);

            sunmiPrinterService.printTextWithFont("GRAND TOTAL : " + context.getString(R.string.currentType) + orderDetail.getData().getGrandtotal() + "\b \n", null, 30, null);

            sunmiPrinterService.setAlignment(2, null);
            sunmiPrinterService.printTextWithFont("Accepted for : " + orderDetail.getData().getDeliverytime() + "\b \n", null, 23, null);
            Log.i("TAG", "printAcceptedOrders: ");
            /*try {
                sunmiPrinterService.printTextWithFont("Accepted for : " + Helper.getTimeForAccepted(timeForDelivery) + "\b \n", null, 23, null);
                Log.i("TAG", "printAcceptedOrders: ");
            } catch (ParseException e) {
                sunmiPrinterService.printTextWithFont("Accepted for : " + Helper.getCurrentTime() + " CONTACT SUPPORT \b \n", null, 23, null);
                Log.i("TAG", "printAcceptedOrders: ");

            }*/
            sunmiPrinterService.setAlignment(2, null);


            sunmiPrinterService.printText("--------------------------------\n", null);


//            sunmiPrinterService.printQRCode("谢谢惠顾", 10, 0, null);
//            sunmiPrinterService.setFontSize(36, null);
            sunmiPrinterService.setAlignment(1, null);

            sunmiPrinterService.printText("PLEASE RETAIN RECEIPT \n", null);
//            sunmiPrinterService.autoOutPaper(null);
            sunmiPrinterService.setAlignment(1, null);

            sunmiPrinterService.printText("THANK YOU", null);

            try {
                sunmiPrinterService.setPrinterStyle(WoyouConsts.ENABLE_BOLD, WoyouConsts.DISABLE);
            } catch (RemoteException e) {
                sunmiPrinterService.sendRAWData(ESCUtil.boldOff(), null);
            }
            sunmiPrinterService.autoOutPaper(null);

        } catch (RemoteException e) {
            e.printStackTrace();
        }

    }

    /**
     * Sample print receipt
     */
    public void printExample(Context context) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }

        try {
            int paper = sunmiPrinterService.getPrinterPaper();
            sunmiPrinterService.printerInit(null);
            sunmiPrinterService.setAlignment(1, null);
            sunmiPrinterService.printText("测试样张\n", null);
//            Todo_Nidhi
            Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), R.drawable.ic_menu_gallery);
            sunmiPrinterService.printBitmap(bitmap, null);
            sunmiPrinterService.lineWrap(1, null);
            sunmiPrinterService.setAlignment(0, null);
            try {
                sunmiPrinterService.setPrinterStyle(WoyouConsts.SET_LINE_SPACING, 0);
            } catch (RemoteException e) {
                sunmiPrinterService.sendRAWData(new byte[]{0x1B, 0x33, 0x00}, null);
            }
            sunmiPrinterService.printTextWithFont("说明：这是一个自定义的小票样式例子,开发者可以仿照此进行自己的构建\n", null, 12, null);
            if (paper == 1) {
                sunmiPrinterService.printText("--------------------------------\n", null);
            } else {
                sunmiPrinterService.printText("------------------------------------------------\n", null);
            }
            try {
                sunmiPrinterService.setPrinterStyle(WoyouConsts.ENABLE_BOLD, WoyouConsts.ENABLE);
            } catch (RemoteException e) {
                sunmiPrinterService.sendRAWData(ESCUtil.boldOn(), null);
            }

            // TODO:referance here the printing part with table
            String txts[] = new String[]{"sl", "Item details", "Amount"};
            int width[] = new int[]{1, 3, 1}; // defines the width range with wrap content
            int align[] = new int[]{0, 0, 1}; // 0-> left 1> center 2> right
            sunmiPrinterService.printColumnsString(txts, width, align, null);
            try {
                sunmiPrinterService.setPrinterStyle(WoyouConsts.ENABLE_BOLD, WoyouConsts.DISABLE);
            } catch (RemoteException e) {
                sunmiPrinterService.sendRAWData(ESCUtil.boldOff(), null);
            }
            if (paper == 1) {
                sunmiPrinterService.printText("--------------------------------\n", null);
            } else {
                sunmiPrinterService.printText("------------------------------------------------\n", null);
            }
            txts[0] = "1";
            txts[1] = "chicken tikka with all possible items added";
            txts[2] = "17 $";
            sunmiPrinterService.printColumnsString(txts, width, align, null);
            txts[0] = "可乐";
            txts[1] = "10¥";
            sunmiPrinterService.printColumnsString(txts, width, align, null);
            txts[0] = "薯条";
            txts[1] = "11¥";
            sunmiPrinterService.printColumnsString(txts, width, align, null);
            txts[0] = "炸鸡";
            txts[1] = "11¥";
            sunmiPrinterService.printColumnsString(txts, width, align, null);
            txts[0] = "圣代";
            txts[1] = "10¥";
            sunmiPrinterService.printColumnsString(txts, width, align, null);
            if (paper == 1) {
                sunmiPrinterService.printText("--------------------------------\n", null);
            } else {
                sunmiPrinterService.printText("------------------------------------------------\n", null);
            }
            sunmiPrinterService.printTextWithFont("总计:          59¥\b", null, 40, null);
            sunmiPrinterService.setAlignment(1, null);
            sunmiPrinterService.printQRCode("谢谢惠顾", 10, 0, null);
            sunmiPrinterService.setFontSize(36, null);
            sunmiPrinterService.printText("谢谢惠顾", null);
            sunmiPrinterService.autoOutPaper(null);

        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Used to report the real-time query status of the printer, which can be used before each
     * printing
     */
    public void showPrinterStatus(Context context) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }
        String result = "Interface is too low to implement interface";
        try {
            int res = sunmiPrinterService.updatePrinterState();
            switch (res) {
                case 1:
                    result = "printer is running";
                    break;
                case 2:
                    result = "printer found but still initializing";
                    break;
                case 3:
                    result = "printer hardware interface is abnormal and needs to be reprinted";
                    break;
                case 4:
                    result = "printer is out of paper";
                    break;
                case 5:
                    result = "printer is overheating";
                    break;
                case 6:
                    result = "printer's cover is not closed";
                    break;
                case 7:
                    result = "printer's cutter is abnormal";
                    break;
                case 8:
                    result = "printer's cutter is normal";
                    break;
                case 9:
                    result = "not found black mark paper";
                    break;
                case 505:
                    result = "printer does not exist";
                    break;
                default:
                    break;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        Toast.makeText(context, result, Toast.LENGTH_LONG).show();
    }

    /**
     * Demo printing a label
     * After printing one label, in order to facilitate the user to tear the paper, call
     * labelOutput to push the label paper out of the paper hatch
     * 演示打印一张标签
     * 打印单张标签后为了方便用户撕纸可调用labelOutput,将标签纸推出纸舱口
     */
    public void printOneLabel() {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }
        try {
            sunmiPrinterService.labelLocate();
            printLabelContent();
            sunmiPrinterService.labelOutput();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Demo printing multi label
     * <p>
     * After printing multiple labels, choose whether to push the label paper to the paper hatch according to the needs
     * 演示打印多张标签
     * 打印多张标签后根据需求选择是否推出标签纸到纸舱口
     */
    public void printMultiLabel(int num) {
        if (sunmiPrinterService == null) {
            //TODO Service disconnection processing
            return;
        }
        try {
            for (int i = 0; i < num; i++) {
                sunmiPrinterService.labelLocate();
                printLabelContent();
            }
            sunmiPrinterService.labelOutput();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Custom label ticket content
     * In the example, not all labels can be applied. In actual use, please pay attention to adapting the size of the label. You can adjust the font size and content position.
     * 自定义的标签小票内容
     * 例子中并不能适用所有标签纸，实际使用时注意要自适配标签纸大小，可通过调节字体大小，内容位置等方式
     */
    private void printLabelContent() throws RemoteException {
        sunmiPrinterService.setPrinterStyle(WoyouConsts.ENABLE_BOLD, WoyouConsts.ENABLE);
        sunmiPrinterService.lineWrap(1, null);
        sunmiPrinterService.setAlignment(0, null);
        sunmiPrinterService.printText("商品         豆浆\n", null);
        sunmiPrinterService.printText("到期时间         12-13  14时\n", null);
        sunmiPrinterService.printBarCode("{C1234567890123456", 8, 90, 2, 2, null);
        sunmiPrinterService.lineWrap(1, null);
    }
}
