package com.nguyenthitrangthi.lab4.NDIII;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.nguyenthitrangthi.lab4.R;

public class NDIIIDetailActivity extends AppCompatActivity {
    private EditText etCode, etName, etPhone, etEmail;
    private Button btnUpdate, btnDelete;
    private Student currentStudent;
    private DatabaseHandler db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ndiii_detail);

        etCode = findViewById(R.id.et_detail_code);
        etName = findViewById(R.id.et_detail_name);
        etPhone = findViewById(R.id.et_detail_phone);
        etEmail = findViewById(R.id.et_detail_email);
        btnUpdate = findViewById(R.id.btn_update);
        btnDelete = findViewById(R.id.btn_delete);

        db = new DatabaseHandler(this);

        currentStudent = (Student) getIntent().getSerializableExtra("student_data");

        if (currentStudent != null) {
            etCode.setText(currentStudent.getStudentId());
            etName.setText(currentStudent.getName());
            etPhone.setText(currentStudent.getPhone());
            etEmail.setText(currentStudent.getEmail());
        }

        btnUpdate.setOnClickListener(v -> {
            currentStudent.setStudentId(etCode.getText().toString().trim());
            currentStudent.setName(etName.getText().toString().trim());
            currentStudent.setPhone(etPhone.getText().toString().trim());
            currentStudent.setEmail(etEmail.getText().toString().trim());

            db.updateStudent(currentStudent);
            Toast.makeText(this, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnDelete.setOnClickListener(v -> {
            db.deleteStudent(currentStudent.getId());
            Toast.makeText(this, "Đã xóa sinh viên!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}