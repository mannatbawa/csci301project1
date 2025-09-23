package com.example.gridlayout;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

//based on DisplayMessageActivity starter code
public class DisplayResultsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);

        Intent intent = getIntent();
        int time = intent.getIntExtra("time",0);
        boolean won = intent.getBooleanExtra("won",false);

        String message = "Used " + time + " seconds\n";
        if (won) {
            message += "You won\nGood job!";
        }
        else {
            message += "You lost.\nTry again!";
        }

        TextView textView = (TextView) findViewById(R.id.resultText);
        textView.setText(message);
    }

    public void backToMain(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }

}
