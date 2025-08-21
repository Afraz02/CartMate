package com.example.cartmate.Activities;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.example.cartmate.R;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class MapsActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    LocationManager locationManager;
    public static final int REQUEST_LOCATION_PERMISSION = 1;
    double latitude, longitude;
    String address;
    private Marker currentMarker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);

       

        setupMapTypeSelection();


        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQUEST_LOCATION_PERMISSION);
        } else if (ActivityCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_COARSE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_COARSE_LOCATION},
                    REQUEST_LOCATION_PERMISSION);
        }

        if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,
                    10000, 10, new LocationListener() {
                        @Override
                        public void onLocationChanged(@NonNull Location location) {
                            latitude = location.getLatitude();
                            longitude = location.getLongitude();

                            Geocoder geocoder = new Geocoder(MapsActivity.this, Locale.getDefault());
                            try {
                                List<Address> addressList = geocoder.getFromLocation(latitude, longitude, 1);
                                address = addressList.get(0).getAddressLine(0) + "," +
                                        addressList.get(0).getLocality() + "," + addressList.get(0).getCountryCode();

                                LatLng myCurrentLocation = new LatLng(latitude, longitude);

                                if (currentMarker != null) {
                                    currentMarker.remove();
                                }

                                currentMarker = mMap.addMarker(new MarkerOptions().position(myCurrentLocation).title(address));
                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(myCurrentLocation, 16), 5000, null);

                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    });
        } else if (locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
            locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER,
                    10000, 10, new LocationListener() {
                        @Override
                        public void onLocationChanged(@NonNull Location location) {
                            latitude = location.getLatitude();
                            longitude = location.getLongitude();

                            Geocoder geocoder1 = new Geocoder(MapsActivity.this);
                            try {
                                List<Address> addressList1 = geocoder1.getFromLocation(latitude, longitude, 1);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    });
        }



    }

    private void setupMapTypeSelection() {
        View normal = findViewById(R.id.map_type_normal);
        View satellite = findViewById(R.id.map_type_satellite);
        View terrain = findViewById(R.id.map_type_terrain);
        View hybrid = findViewById(R.id.map_type_hybrid);
        View none = findViewById(R.id.map_type_none);

        if (normal != null)
            normal.setOnClickListener(v -> {
                if (mMap != null) mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
            });

        if (satellite != null)
            satellite.setOnClickListener(v -> {
                if (mMap != null) mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
            });

        if (terrain != null)
            terrain.setOnClickListener(v -> {
                if (mMap != null) mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);
            });

        if (hybrid != null)
            hybrid.setOnClickListener(v -> {
                if (mMap != null) mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);
            });

        if (none != null)
            none.setOnClickListener(v -> {
                if (mMap != null) mMap.setMapType(GoogleMap.MAP_TYPE_NONE);
            });
    }


    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;

        LatLng myhome = new LatLng(20.9296, 77.7442);
        mMap.addMarker(new MarkerOptions().position(myhome).title("Marker in Katora Naka"));
        mMap.addCircle(new CircleOptions()
                .center(myhome)
                .radius(400)
                .strokeWidth(4)
                .strokeColor(Color.parseColor("#550000FF"))
                .fillColor(Color.parseColor("#220000FF")));



            mMap.setBuildingsEnabled(true);
            CameraPosition cameraPosition = new CameraPosition.Builder()
                    .target(myhome)
                    .zoom(17)
                    .tilt(45)
                    .bearing(90)
                    .build();
            mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));

//        StreetViewPanoramaFragment streetViewPanoramaFragment =
//                (StreetViewPanoramaFragment) getFragmentManager().findFragmentById(R.id.street_view_fragment);
//
//        if (streetViewPanoramaFragment != null) {
//            streetViewPanoramaFragment.getStreetViewPanoramaAsync(panorama -> {
//                LatLng location = new LatLng(20.962399992021673, 77.75612625286539); // example: Katora Naka
//                panorama.setPosition(location);
//            });
//
//            // Hide the map and show street view
//            findViewById(R.id.map).setVisibility(View.GONE);
//            findViewById(R.id.street_view_fragment).setVisibility(View.VISIBLE);
//        }


    }


}


