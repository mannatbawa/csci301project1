package com.example.gridlayout;

import com.example.gridlayout.MinesweeperExpert;
import androidx.appcompat.app.AppCompatActivity;
import androidx.gridlayout.widget.GridLayout;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private MinesweeperExpert game;

    private static final int COLUMN_COUNT = 10;
    // added ROW_COUNT to make 10 by 10 grid
    private static final int ROW_COUNT = 10;

    // used in the timer feature
    private boolean running = false;
    private boolean flagMode = false;
    private int seconds = 0;

    // save the TextViews of all cells in an array, so later on,
    // when a TextView is clicked, we know which cell it is
    private ArrayList<TextView> cell_tvs;

    private int dpToPixel(int dp) {
        float density = Resources.getSystem().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        GridLayout grid = findViewById(R.id.gridLayout01);
        grid.setColumnCount(COLUMN_COUNT);
        grid.setRowCount(ROW_COUNT);

        cell_tvs = new ArrayList<TextView>();

        // Chose Method 3 from the starter code
        // Method (3): add four dynamically created cells with LayoutInflater
        LayoutInflater li = LayoutInflater.from(this);
        for (int i = 0; i< ROW_COUNT; i++) {
            for (int j=0; j< COLUMN_COUNT; j++) {
                TextView tv = (TextView) li.inflate(R.layout.custom_cell_layout, grid, false);
                //tv.setText(String.valueOf(i)+String.valueOf(j));
                tv.setTextColor(Color.GRAY);
                tv.setBackgroundColor(Color.GRAY);
                tv.setOnClickListener(this::onClickTV);

                GridLayout.LayoutParams lp = (GridLayout.LayoutParams) tv.getLayoutParams();
                lp.rowSpec = GridLayout.spec(i,1f);
                lp.columnSpec = GridLayout.spec(j, 1f);
                lp.width = 0;
                lp.height = 0;

                grid.addView(tv, lp);

                cell_tvs.add(tv);
            }
        }

        game = new MinesweeperExpert();
        running = true;
        game.startGame();
        runTimer();

    }

    private int findIndexOfCellTextView(TextView tv) {
        for (int n=0; n<cell_tvs.size(); n++) {
            if (cell_tvs.get(n) == tv)
                return n;
        }
        return -1;
    }

    public void toggleFlag(View view){
        TextView toggle = (TextView) view;
        flagMode = !flagMode;
        if (flagMode){
            toggle.setText(getString(R.string.flag));
        }
        else {
            toggle.setText(getString(R.string.pick));
        }
    }
    public void onClickTV(View view){
        TextView tv = (TextView) view;
        int n = findIndexOfCellTextView(tv);
        int i = n/COLUMN_COUNT;
        int j = n%COLUMN_COUNT;
        tv.setText(String.valueOf(i)+String.valueOf(j));
        if (tv.getCurrentTextColor() == Color.GRAY) {
            tv.setTextColor(Color.GREEN);
            tv.setBackgroundColor(Color.parseColor("lime"));
        }else {
            tv.setTextColor(Color.GRAY);
            tv.setBackgroundColor(Color.LTGRAY);
        }

        if (flagMode){
            if (tv.getText().equals(getString(R.string.flag))){
                tv.setText("");
            }
            else{
                tv.setText(getString(R.string.flag));
            }
        }
        else{
            if (game.hasMine(i,j)){
                tv.setText(getString(R.string.mine));
                running = false;
            }
            else{
                int surroundings = game.getNumber(i,j);
                if (surroundings == 0){
                    tv.setText("");
                }
                else{
                    tv.setText(String.valueOf(surroundings));
                }

            }
        }
    }

    // starter code from git
    private void runTimer() {
        final TextView timeView = (TextView) findViewById(R.id.textView11);
        final Handler handler = new Handler();

        handler.post(new Runnable() {
            @Override
            public void run() {
                timeView.setText(String.valueOf(seconds));

                if (running) {
                    seconds++;
                }
                handler.postDelayed(this, 1000);
            }
        });
    }
}