package com.example.mycarservice;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class PaymentActivity extends AppCompatActivity {

    private RadioGroup radioPaymentMethod, radioInstallment;
    private EditText editCardNumber, editCardExpiry, editCardCVC;
    private Button btnPay;
    private TextView textTotalAmount, textInstallmentInfo;
    private LinearLayout layoutCardDetails, layoutInstallmentOptions;

    private double totalAmount = 15000.0; // Пример суммы

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        initViews();
        setupPaymentOptions();
    }

    private void initViews() {
        radioPaymentMethod = findViewById(R.id.radio_payment_method);
        radioInstallment = findViewById(R.id.radio_installment);
        editCardNumber = findViewById(R.id.edit_card_number);
        editCardExpiry = findViewById(R.id.edit_card_expiry);
        editCardCVC = findViewById(R.id.edit_card_cvc);
        btnPay = findViewById(R.id.btn_pay);
        textTotalAmount = findViewById(R.id.text_total_amount);
        textInstallmentInfo = findViewById(R.id.text_installment_info);
        layoutCardDetails = findViewById(R.id.layout_card_details);
        layoutInstallmentOptions = findViewById(R.id.layout_installment_options);

        textTotalAmount.setText(String.format("💰 К оплате: %.0f руб", totalAmount));
    }

    private void setupPaymentOptions() {
        // Обработчик выбора способа оплаты
        radioPaymentMethod.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.radio_card) {
                    layoutCardDetails.setVisibility(View.VISIBLE);
                    layoutInstallmentOptions.setVisibility(View.VISIBLE);
                } else if (checkedId == R.id.radio_google_pay) {
                    layoutCardDetails.setVisibility(View.GONE);
                    layoutInstallmentOptions.setVisibility(View.GONE);
                } else if (checkedId == R.id.radio_cash) {
                    layoutCardDetails.setVisibility(View.GONE);
                    layoutInstallmentOptions.setVisibility(View.GONE);
                }
            }
        });

        // Обработчик выбора рассрочки
        radioInstallment.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                updateInstallmentInfo(checkedId);
            }
        });

        btnPay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                processPayment();
            }
        });
    }

    private void updateInstallmentInfo(int checkedId) {
        double monthlyPayment = totalAmount;
        String info = "";

        if (checkedId == R.id.radio_installment_3) {
            monthlyPayment = totalAmount / 3;
            info = String.format("💳 Рассрочка 3 месяца\nЕжемесячный платеж: %.0f руб", monthlyPayment);
        } else if (checkedId == R.id.radio_installment_6) {
            monthlyPayment = totalAmount / 6;
            info = String.format("💳 Рассрочка 6 месяцев\nЕжемесячный платеж: %.0f руб", monthlyPayment);
        } else if (checkedId == R.id.radio_installment_12) {
            monthlyPayment = totalAmount / 12;
            info = String.format("💳 Рассрочка 12 месяцев\nЕжемесячный платеж: %.0f руб", monthlyPayment);
        } else {
            info = "💳 Оплата единоразово";
        }

        textInstallmentInfo.setText(info);
    }

    private void processPayment() {
        int paymentMethod = radioPaymentMethod.getCheckedRadioButtonId();

        if (paymentMethod == R.id.radio_card) {
            if (!validateCardDetails()) {
                return;
            }
        }

        // Имитация успешной оплаты
        generateReceipt();
        Toast.makeText(this, "✅ Оплата прошла успешно!", Toast.LENGTH_LONG).show();
        finish();
    }

    private boolean validateCardDetails() {
        String cardNumber = editCardNumber.getText().toString().replace(" ", "");
        String expiry = editCardExpiry.getText().toString();
        String cvc = editCardCVC.getText().toString();

        if (cardNumber.length() != 16) {
            Toast.makeText(this, "❌ Неверный номер карты", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (!expiry.matches("\\d{2}/\\d{2}")) {
            Toast.makeText(this, "❌ Неверный срок действия", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (cvc.length() != 3) {
            Toast.makeText(this, "❌ Неверный CVC код", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private void generateReceipt() {
        String receipt = "📄 ЭЛЕКТРОННЫЙ ЧЕК\n" +
                "Автосервис 'Профи'\n" +
                "Дата: " + new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(new Date()) + "\n" +
                "Сумма: " + totalAmount + " руб\n" +
                "Статус: ✅ Оплачено\n\n" +
                "Спасибо за заказ!";

        // Здесь можно сохранить чек или отправить на email
        Toast.makeText(this, receipt, Toast.LENGTH_LONG).show();
    }
}