package com.example.lab7_1_sqlite;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SQLiteActivity extends AppCompatActivity {

    private MyOpenHelper myHelper = null;
    private EditText field1, field2, result;
    private SQLiteDatabase DB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sqlite);

        myHelper = new MyOpenHelper(this, "myDB", null, 1);
        field1 = findViewById(R.id.field1);
        field2 = findViewById(R.id.field2);
        result = findViewById(R.id.dbResult);
    }

    public void insertIntoDatabase(View v) {
        String val1 = field1.getText().toString().trim();
        String val2 = field2.getText().toString().trim();

        if (!val1.isEmpty() && !val2.isEmpty()) {
            Log.d("myLogs", "Insert INTO DB (" + val1 + ", " + val2 + ")");
            DB = myHelper.getWritableDatabase();

            ContentValues cv = new ContentValues();
            cv.put(MyOpenHelper.FIELD_NAME_1, val1);
            cv.put(MyOpenHelper.FIELD_NAME_2, val2);

            long rowId = DB.insert(MyOpenHelper.TABLE_NAME, null, cv);
            DB.close();

            field1.setText("");
            field2.setText("");
            Toast.makeText(this, "Запись добавлена (ID = " + rowId + ")", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Заполните оба поля Field 1 и Field 2", Toast.LENGTH_SHORT).show();
        }
    }

    public void readDatabase(View v) {
        result.setText("");
        Log.d("myLogs", "READ FROM DB");

        DB = myHelper.getReadableDatabase();
        String[] columns = {"_id", MyOpenHelper.FIELD_NAME_1, MyOpenHelper.FIELD_NAME_2};
        Cursor cursor = DB.query(MyOpenHelper.TABLE_NAME, columns, null, null, null, null, "_id");

        StringBuilder sb = new StringBuilder();
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    sb.append(cursor.getString(0))
                      .append(") ")
                      .append(cursor.getString(1))
                      .append(", ")
                      .append(cursor.getString(2))
                      .append("\n");
                } while (cursor.moveToNext());
            } else {
                sb.append("База данных пуста.");
            }
            cursor.close();
        }
        result.setText(sb.toString());
        DB.close();
    }

    public void deleteDatabase(View v) {
        Log.d("myLogs", "Delete Database");
        DB = myHelper.getWritableDatabase();
        int deletedRows = DB.delete(MyOpenHelper.TABLE_NAME, null, null);
        DB.close();

        result.setText("Таблица очищена. Удалено записей: " + deletedRows);
        Toast.makeText(this, "Удалено записей: " + deletedRows, Toast.LENGTH_SHORT).show();
    }
}
