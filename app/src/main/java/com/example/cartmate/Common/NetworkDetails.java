package com.example.cartmate.Common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

public class NetworkDetails {

    public static boolean isConnectedToInternet(Context context)
    {
        // device connected or not
        ConnectivityManager connectivityManager = (ConnectivityManager)
                context.getSystemService(Context.CONNECTIVITY_SERVICE);

        // if connected then if block will execute
        if(connectivityManager != null)
        {
            // networkinfo class collect the connected network info
            NetworkInfo[] networkInfos = connectivityManager.getAllNetworkInfo();

            if(networkInfos != null)
            {
                for (int i = 0 ; i < networkInfos.length ; i++)
                {
                    if(networkInfos[i].getState() == NetworkInfo.State.CONNECTED)
                    {
                        return true;
                    }
                }
            }

        }
        return false;
    }

}
