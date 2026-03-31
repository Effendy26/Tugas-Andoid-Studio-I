package epen.tugas_1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText InputUsername, Inputemail, InputPassword, KonfirmasiPassword;
    RadioGroup radioGroup;

    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Menghubungkan XML ke Java
        InputUsername = findViewById(R.id.InputUsername);
        Inputemail = findViewById(R.id.Inputemail);
        InputPassword = findViewById(R.id.InputPassword);
        KonfirmasiPassword = findViewById(R.id.KonfirmasiPassword);


        button = findViewById(R.id.button);

        // Event tombol + validation
        button.setOnClickListener(v -> {

            String username = InputUsername.getText().toString();
            String email = Inputemail.getText().toString();
            String password = InputPassword.getText().toString();
            String konfirmasi = KonfirmasiPassword.getText().toString();

            // VALIDATION

            if (username.isEmpty()) {
                InputUsername.setError("Username tidak boleh kosong");
                InputUsername.requestFocus();
            }

            else if (email.isEmpty()) {
                    Inputemail.setError("Email Tidak Boleh Kosong");
                    Inputemail.requestFocus();
                }

            else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                    Inputemail.setError("Format Email Tidak Valid");
            }

            else if (password.isEmpty()) {
                InputPassword.setError("Password tidak boleh kosong");
                InputPassword.requestFocus();
            }

            else if (konfirmasi.isEmpty()) {
                KonfirmasiPassword.setError("Konfirmasi password tidak boleh kosong");
                KonfirmasiPassword.requestFocus();
            }

            else if (!password.equals(konfirmasi)) {
                KonfirmasiPassword.setError("Password tidak sama");
                KonfirmasiPassword.requestFocus();
            }

            else {
                Intent intent = new Intent(
                        MainActivity.this,
                        MainActivity2.class
                );
                startActivity(intent);
            }



        });
    }
}