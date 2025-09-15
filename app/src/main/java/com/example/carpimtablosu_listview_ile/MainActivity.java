package com.example.carpimtablosu_listview_ile;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.ListAdapter;

import android.app.ListActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

public class MainActivity extends ListActivity {

    private TextView number;
    private SeekBar sb;

    String[] sayilar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sayilar = new String[11];

        ArrayAdapter<String> adapter = new ArrayAdapter(this , android.R.layout.simple_list_item_1 , sayilar);
        setListAdapter(adapter);

        number = (TextView)findViewById(R.id.textView2);
        sb = (SeekBar)findViewById(R.id.seekBar);


        show();

        sb.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                show();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });


    }

    public void show(){

        String progress = String.valueOf(sb.getProgress());
        number.setText(progress);

        for(int i=0; i<=10; i++)
        {
            int itemContent = sb.getProgress()*i;
            sayilar[i] = sb.getProgress() + " * " + i + " = " + itemContent;
        }

        /*sayilar array'inde değişiklik olduğu için adapter güncellenir*/
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, sayilar);
        setListAdapter(adapter);

        adapter.notifyDataSetChanged();

    }
}
    /* String text = "Hello ";
    int number = 5;
    String result = text + number;
     Eğer + operatörü bir string ile bir başka değer arasında kullanılırsa, Java diğer değeri otomatik olarak bir stringe dönüştürür ve iki stringi birleştirir.
     */