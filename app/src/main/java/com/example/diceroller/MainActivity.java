package com.example.diceroller;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.diceroller.databinding.ActivityMainBinding;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // عرض وجه مبدئي عند فتح التطبيق
        rollDice();

        binding.rollButton.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        int diceNumber = random.nextInt(6) + 1;

        int drawableRes;
        switch (diceNumber) {
            case 1:
                drawableRes = R.drawable.dice_1;
                break;
            case 2:
                drawableRes = R.drawable.dice_2;
                break;
            case 3:
                drawableRes = R.drawable.dice_3;
                break;
            case 4:
                drawableRes = R.drawable.dice_4;
                break;
            case 5:
                drawableRes = R.drawable.dice_5;
                break;
            default:
                drawableRes = R.drawable.dice_6;
                break;
        }

        binding.diceImage.setImageResource(drawableRes);
    }
}
