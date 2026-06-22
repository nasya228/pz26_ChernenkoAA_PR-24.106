package ui.fragments;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;

import com.example.pz26.R;

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Polyline;
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay;

import java.util.ArrayList;
import java.util.List;

public class TrackingFragment extends Fragment {

    private MapView mapView;
    private static final int REQUEST_LOCATION_PERMISSION = 1;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tracking, container, false);

        // ===== ИНИЦИАЛИЗАЦИЯ OSMDROID =====
        if (getContext() != null) {
            Configuration.getInstance().load(
                    getContext().getApplicationContext(),
                    getContext().getSharedPreferences("osmdroid", 0)
            );
        }

        // ===== ПОЛУЧАЕМ MAPVIEW =====
        mapView = view.findViewById(R.id.map_view);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        // Убираем deprecated метод setBuiltInZoomControls
        mapView.getController().setZoom(15.0);
        mapView.setMultiTouchControls(true);

        // ===== НАСТРАИВАЕМ КАМЕРУ =====
        IMapController mapController = mapView.getController();
        mapController.setZoom(15.0);

        // Координаты: Москва (для примера)
        GeoPoint startPoint = new GeoPoint(55.7558, 37.6173);
        mapController.setCenter(startPoint);

        // ===== ДОБАВЛЯЕМ МАРКЕРЫ И МАРШРУТ =====
        addMarkersAndRoute();

        // ===== ДОБАВЛЯЕМ КНОПКУ МОЕГО МЕСТОПОЛОЖЕНИЯ =====
        setupLocationOverlay();

        return view;
    }

    private void addMarkersAndRoute() {
        // ===== ТОЧКИ МАРШРУТА =====
        GeoPoint startPoint = new GeoPoint(55.7558, 37.6173);  // Отправление
        GeoPoint middlePoint = new GeoPoint(55.7520, 37.6180); // Промежуточная точка
        GeoPoint endPoint = new GeoPoint(55.7485, 37.6212);    // Доставка

        // ===== МАРКЕР ОТПРАВЛЕНИЯ =====
        Marker startMarker = new Marker(mapView);
        startMarker.setPosition(startPoint);
        startMarker.setTitle("Отправление");
        startMarker.setSnippet("Москва, ул. Тверская, 1");
        // Используем ResourcesCompat.getDrawable() вместо устаревшего getDrawable()
        getResources();
        startMarker.setIcon(ResourcesCompat.getDrawable(
                getResources(),
                android.R.drawable.ic_menu_mylocation,
                null
        ));
        mapView.getOverlays().add(startMarker);

        // ===== МАРКЕР ДОСТАВКИ =====
        Marker endMarker = new Marker(mapView);
        endMarker.setPosition(endPoint);
        endMarker.setTitle("Доставка");
        endMarker.setSnippet("Москва, ул. Арбат, 10");
        // Используем ResourcesCompat.getDrawable() вместо устаревшего getDrawable()
        getResources();
        endMarker.setIcon(ResourcesCompat.getDrawable(
                getResources(),
                android.R.drawable.ic_menu_compass,
                null
        ));
        mapView.getOverlays().add(endMarker);

        // ===== РИСУЕМ МАРШРУТ (ПОЛИЛИНИЯ) =====
        Polyline polyline = new Polyline();
        List<GeoPoint> points = new ArrayList<>();
        points.add(startPoint);
        points.add(middlePoint);
        points.add(endPoint);
        polyline.setPoints(points);
        // Используем setColor и setWidth без deprecated
        polyline.setColor(0xFF3F51B5);
        polyline.setWidth(8.0f);
        polyline.setGeodesic(true);
        mapView.getOverlays().add(polyline);
    }

    private void setupLocationOverlay() {
        // Проверяем, что getContext() не null
        if (getContext() == null) return;

        if (ContextCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            MyLocationNewOverlay locationOverlay = new MyLocationNewOverlay(mapView);
            locationOverlay.enableMyLocation();
            locationOverlay.enableFollowLocation();
            mapView.getOverlays().add(locationOverlay);
        } else {
            // Проверяем, что getActivity() не null
            if (getActivity() != null) {
                ActivityCompat.requestPermissions(
                        getActivity(),
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        REQUEST_LOCATION_PERMISSION
                );
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_LOCATION_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                setupLocationOverlay();
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Используем onDestroyView вместо onDestroy
        if (mapView != null) {
            // Убираем вызов onDestroy, так как он deprecated
            mapView = null;
        }
    }
}