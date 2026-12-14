package com.nguyenthitrangthi.lab4.NDII;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.nguyenthitrangthi.lab4.R;

import java.util.List;

public class NDIIActivity extends AppCompatActivity {

    private EditText etName, etPhone;
    private Button btnAdd;
    private ListView lvContacts;

    private DatabaseHandler db;
    private List<Contact> contactList;
    private ContactAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ndii_main);

        etName = findViewById(R.id.et_contact_name);
        etPhone = findViewById(R.id.et_contact_phone);
        btnAdd = findViewById(R.id.btn_add_contact);
        lvContacts = findViewById(R.id.lv_contacts);

        db = new DatabaseHandler(this);

        if (db.getContactsCount() == 0) {
            db.addContact(new Contact("Ngoc Anh", "9100000000"));
            db.addContact(new Contact("Dang Khoi", "9199999999"));
            db.addContact(new Contact("Bich Tuyen", "9522222222"));
            db.addContact(new Contact("Kien Cuong", "9533333333"));
        }

        loadContacts();

        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ Tên và SĐT", Toast.LENGTH_SHORT).show();
                return;
            }

            db.addContact(new Contact(name, phone));
            Toast.makeText(this, "Thêm contact thành công!", Toast.LENGTH_SHORT).show();

            etName.setText("");
            etPhone.setText("");
            etName.requestFocus();

            loadContacts();
        });

        lvContacts.setOnItemLongClickListener((parent, view, position, id) -> {
            Contact selectedContact = contactList.get(position);

            new AlertDialog.Builder(NDIIActivity.this)
                    .setTitle("Xác nhận xóa")
                    .setMessage("Bạn có chắc chắn muốn xóa: " + selectedContact.getName() + "?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        db.deleteContact(selectedContact);
                        Toast.makeText(NDIIActivity.this, "Đã xóa " + selectedContact.getName(), Toast.LENGTH_SHORT).show();
                        loadContacts();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();

            return true;
        });
    }

    private void loadContacts() {
        contactList = db.getAllContacts();
        adapter = new ContactAdapter(this, R.layout.item_contact, contactList);
        lvContacts.setAdapter(adapter);
    }
}