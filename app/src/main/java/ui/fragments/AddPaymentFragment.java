package ui.fragments;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.pz26.R;
import com.google.android.material.button.MaterialButton;

public class AddPaymentFragment extends Fragment {

    private TextView tvSelectedOption;

    @SuppressLint("SetTextI18n")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_payment, container, false);

        RadioGroup radioGroup = view.findViewById(R.id.radio_group);
        tvSelectedOption = view.findViewById(R.id.tv_selected_option);
        MaterialButton btnAddPayment = view.findViewById(R.id.btn_add_payment);

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            String selected = "";
            if (checkedId == R.id.radio_card) {
                selected = getString(R.string.radio_card);
            } else if (checkedId == R.id.radio_paypal) {
                selected = getString(R.string.radio_paypal);
            } else if (checkedId == R.id.radio_google_pay) {
                selected = getString(R.string.radio_google_pay);
            }
            tvSelectedOption.setText("Выбрано: " + selected);
        });

        btnAddPayment.setOnClickListener(v -> Toast.makeText(getContext(),
                getString(R.string.payment_added),
                Toast.LENGTH_SHORT).show());

        return view;
    }
}
