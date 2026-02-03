package com.example.listview;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView cityListView;
    Button addCityBtn, deleteCityBtn;
    EditText cityInput;

    ArrayList<String> cityList;
    ArrayAdapter<String> adapter;

    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityListView = findViewById(R.id.cityListView);
        addCityBtn = findViewById(R.id.addCityBtn);
        deleteCityBtn = findViewById(R.id.deleteCityBtn);
        cityInput = findViewById(R.id.cityInput);

        cityList = new ArrayList<>();
        cityList.add("Edmonton");

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_activated_1,
                cityList
        );

        cityListView.setAdapter(adapter);
        cityListView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        cityListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedPosition = position;
                cityListView.setItemChecked(position, true);
            }
        });

        addCityBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String cityName = cityInput.getText().toString().trim();

                if (!cityName.isEmpty()) {
                    cityList.add(cityName);
                    adapter.notifyDataSetChanged();
                    cityInput.setText("");
                }
            }
        });

        deleteCityBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedPosition != -1) {
                    cityList.remove(selectedPosition);
                    adapter.notifyDataSetChanged();
                    selectedPosition = -1;
                    cityListView.clearChoices();
                }
            }
        });
    }
}
