package ui.fragments;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.pz26.R;

import java.util.Locale;

public class DeliverySuccessFragment extends Fragment {

    private ProgressBar progressBar;
    private TextView tvStatus;
    private Handler handler;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_delivery_success, container, false);

        // ===== ИНИЦИАЛИЗАЦИЯ =====
        // ВАЖНО: проверьте, что в XML файле ID называются ТОЧНО ТАК:
        // android:id="@+id/progressBar" и android:id="@+id/tvStatus"
        progressBar = view.findViewById(R.id.progress_bar);
        tvStatus = view.findViewById(R.id.tv_status);
        handler = new Handler(Looper.getMainLooper());

        // ===== ИМИТАЦИЯ ЗАГРУЗКИ =====
        simulateProgress();

        return view;
    }

    private void simulateProgress() {
        handler.postDelayed(new Runnable() {
            int progress = 0;

            @Override
            public void run() {
                if (progress <= 100) {
                    progressBar.setProgress(progress);
                    // Используем Locale для безопасного форматирования
                    String statusText = String.format(Locale.getDefault(),
                            "Доставка в процессе... %d%%", progress);
                    tvStatus.setText(statusText);
                    progress += 10;
                    handler.postDelayed(this, 300);
                } else {
                    tvStatus.setText("✅ Доставка завершена!");
                }
            }
        }, 500);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Очищаем Handler, чтобы избежать утечек памяти
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}