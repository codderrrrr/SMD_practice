package com.example.animations;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.app.AlertDialog;

import com.google.android.material.floatingactionbutton.FloatingActionButton;


public class MainActivity extends AppCompatActivity {

    Button btnEnter;
    EditText etname;
    TextView tvdescription;
    ImageView ivimg;
    FloatingActionButton fab, fabLocation, fabCall;
    boolean isFabOpen = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();

        btnEnter.setOnClickListener(v -> {
            String pokemonName = etname.getText().toString().trim().toLowerCase();
            if(!(pokemonName.isEmpty())) {
                if(pokemonName.contentEquals("pikachu")){
                    tvdescription.setText(getString(R.string.pikachu_description));
                    ivimg.setImageResource(R.drawable.pikachu);
                    tvdescription.setVisibility(View.VISIBLE);
                    ivimg.setVisibility(View.VISIBLE);
                }
                else{
                    tvdescription.setVisibility(View.INVISIBLE);
                    ivimg.setVisibility(View.INVISIBLE);
                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle("Pokemon not found")
                            .setMessage("Do you want to search on Google")
                            .setPositiveButton("Yes", (dialog, which) ->
                            {
                                Intent intent = new Intent(Intent.ACTION_VIEW,
                                        Uri.parse("https://www.google.com/search?q=" + pokemonName));
                                startActivity(intent);
                            })
                            .setNegativeButton("No", (dialog, which) -> {
                                dialog.dismiss();
                            })
                            .show();
                }
            }
            else{
                Toast.makeText(MainActivity.this, "Empty etname field", Toast.LENGTH_SHORT).show();
                tvdescription.setVisibility(View.INVISIBLE);
                ivimg.setVisibility(View.INVISIBLE);
            }
        });

        fab.setOnClickListener(v -> {
            if(!isFabOpen) {
                fabLocation.setVisibility(View.VISIBLE);
                fabCall.setVisibility(View.VISIBLE);
                tvdescription.setVisibility(View.INVISIBLE);
                ivimg.setVisibility(View.INVISIBLE);
                isFabOpen = true;
            }
            else {
                fabLocation.setVisibility(View.GONE);
                fabCall.setVisibility(View.GONE);
                if(!(tvdescription.getText().toString().trim().isEmpty())){
                    tvdescription.setVisibility(View.VISIBLE);
                    ivimg.setVisibility(View.VISIBLE);
                }
                isFabOpen = false;
            }
        });

        fabLocation.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("geo:0,0?q=Lahore"));
            intent.setPackage("com.google.android.apps.maps");
            startActivity(intent);
        });

        fabCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:123456789"));
            startActivity(intent);
        });

    }

    private void init() {
        btnEnter = findViewById(R.id.btnEnter);
        etname = findViewById(R.id.etname);
        tvdescription = findViewById(R.id.tvdescription);
        ivimg = findViewById(R.id.ivimg);
        fab = findViewById(R.id.fab);
        fabLocation = findViewById(R.id.fabLocation);
        fabCall = findViewById(R.id.fabCall);
    }
}