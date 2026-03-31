package epen.tugas_1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    RadioGroup radioGroup;
    LinearLayout linearLayout;
    Button button2, button3;
    CheckBox hobi_1, hobi_2, hobi_3, hobi_4, hobi_5, hobi_6;

    Spinner spinner;

    //membuat AlertDialog




    private String[] jurusan = {
            "Pilih Jurusan",
            "Teknik Informatika",
            "Teknik Industri",
            "Desain Komunikasi Visual",
            "Bisnis Digital",
            "Menejemen Retail"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        radioGroup = findViewById(R.id.radioGroup);
        linearLayout = findViewById(R.id.linearLayout);

        hobi_1 = findViewById(R.id.hobi_1);
        hobi_2 = findViewById(R.id.hobi_2);
        hobi_3 = findViewById(R.id.hobi_3);
        hobi_4 = findViewById(R.id.hobi_4);
        hobi_5 = findViewById(R.id.hobi_5);
        hobi_6 = findViewById(R.id.hobi_6);

         spinner = findViewById(R.id.spinner);

         //
        ArrayAdapter<String> ad = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                jurusan
        );

        ad.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinner.setAdapter(ad);


        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);

        // Even tombol + Validasi
        button2.setOnClickListener(v -> {
            if (radioGroup.getCheckedRadioButtonId() == - 1){
                Toast.makeText(MainActivity2.this,
                        "Jenis Kelamin Belum Dipilih",
                        Toast.LENGTH_SHORT).show();
            } else if (!hobi_1.isChecked() &&
            !hobi_2.isChecked() &&
            !hobi_3.isChecked() &&
            !hobi_4.isChecked() &&
            !hobi_5.isChecked() &&
            !hobi_6.isChecked()) {
                Toast.makeText(MainActivity2.this,
                        "Hobi belum dipilih",
                        Toast.LENGTH_SHORT).show();

            } else if (spinner.getSelectedItemPosition()== 0) {
                Toast.makeText(MainActivity2.this,
                        "Jurusan Belum dipilih",
                        Toast.LENGTH_SHORT).show();
            }
            else {

                //Tombol Ya
                AlertDialog.Builder builder = new AlertDialog.Builder
                        (this);

                builder.setTitle("konfirmasi");
                builder.setMessage("Apakah Anda Yakin");

                builder.setPositiveButton("YES! YES! YES! YES!!!", ((dialog, which) -> {
                     Toast.makeText(this,
                             "Registrasi Sukses",
                             Toast.LENGTH_LONG).show();
                 }));

                //Tombol Tidak
                builder.setNegativeButton("NO! NO! NO!",null);

                //Tampil Dialog
                builder.show();


            }
        });


        button3.setOnClickListener( v -> {
            finish();
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


    }
}