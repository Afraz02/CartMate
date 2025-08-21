package com.example.cartmate.Common;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.cartmate.Activities.EditProfileActivity;
import com.example.cartmate.Activities.HomeActivity;
import com.example.cartmate.NoInternetActivity;
import com.example.cartmate.R;

public class NetworkChangeListner  extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (!NetworkDetails.isConnectedToInternet(context)) {

            if (context instanceof HomeActivity) {
                Intent i = new Intent(context, NoInternetActivity.class);
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(i);
            }
            else {
                AlertDialog.Builder ad = new AlertDialog.Builder(context);
                View view = LayoutInflater.from(context).inflate(R.layout.no_internet, null);
                ad.setView(view);

                AlertDialog alertDialog = ad.create();
                alertDialog.show();
                alertDialog.setCancelable(false);
                alertDialog.setCanceledOnTouchOutside(false);

                Button btn_retry = view.findViewById(R.id.btn_retry);
                btn_retry.setOnClickListener(v -> {
                    alertDialog.dismiss();
                    onReceive(context, intent);
                });
            }
        } else {
            Toast.makeText(context, "You Are Connected To Internet", Toast.LENGTH_SHORT).show();
        }
    }

}
