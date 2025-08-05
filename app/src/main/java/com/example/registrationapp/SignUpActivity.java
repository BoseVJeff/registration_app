package com.example.registrationapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputLayout;

public class SignUpActivity extends AppCompatActivity {
    private UserStore userStore;
    private Button createAccountButton;
    private EditText usernameEditText;
    private TextInputLayout usernameLayout;
    private EditText passwordEditText;
    private TextInputLayout passwordLayout;
    private EditText emailEditText;
    private TextInputLayout emailLayout;
    private EditText addressEditText;
    private TextInputLayout addresslayout;
    private EditText phoneEditText;
    private TextInputLayout phoneLayout;
    private EditText ageEditText;
    private TextInputLayout ageLayout;
    private RadioGroup genderRadioGroup;
    private RadioButton genderMaleRadioButton;
    private RadioButton genderFemaleRadioButton;
    private RadioButton genderUnknownRadioButton;
    private TextView genderWarningTextView;
    private Switch promoConsentSwitch;
    private CheckBox tncConsentCheckBox;
    private TextWatcher textWatcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        this.userStore = UserStore.getInstance();

        this.usernameEditText = findViewById(R.id.usernameRegisterEditText);
        this.usernameLayout = findViewById(R.id.usernameLayout);

        this.emailEditText = findViewById(R.id.emailRegisterEditText);
        this.emailLayout = findViewById(R.id.emailLayout);

        this.passwordEditText = findViewById(R.id.passwordRegsiterEditText);
        this.passwordLayout = findViewById(R.id.passwordLayout);

        this.addressEditText = findViewById(R.id.addressRegisterEditText);
        this.addresslayout = findViewById(R.id.addressLayout);

        this.phoneEditText = findViewById(R.id.phoneRegisterEditText);
        this.phoneLayout = findViewById(R.id.phoneLayout);

        this.ageEditText = findViewById(R.id.ageRegisterEditText);
        this.ageLayout = findViewById(R.id.ageLayout);

        this.genderRadioGroup = findViewById(R.id.genderRegisterRadioGroup);
        this.genderMaleRadioButton = findViewById(R.id.maleRadioBtn);
        this.genderFemaleRadioButton = findViewById(R.id.femaleRadioBtn);
        this.genderUnknownRadioButton = findViewById(R.id.unknownRadioBtn);
        this.genderWarningTextView = findViewById(R.id.genderErrorTextView);

        this.promoConsentSwitch = findViewById(R.id.promoConsentSwitch);

        this.tncConsentCheckBox = findViewById(R.id.tncConsentCheckBox);

        this.createAccountButton = findViewById(R.id.createAccountButton);

        this.textWatcher = new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                minimalValidation(false);
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        };

        this.createAccountButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                User user = fullValidation();
                if (user != null) {
                    userStore.addUser(user);

                    finish();
                } else {
                    // User has attempted to prematurely submit once
                    // Attach listeners and message proactively from this point on
                    usernameEditText.addTextChangedListener(textWatcher);
                    passwordEditText.addTextChangedListener(textWatcher);
                    emailEditText.addTextChangedListener(textWatcher);
                    addressEditText.addTextChangedListener(textWatcher);
                    ageEditText.addTextChangedListener(textWatcher);
                    phoneEditText.addTextChangedListener(textWatcher);
                    genderRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                            minimalValidation(false);
                        }
                    });
                    promoConsentSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                            minimalValidation(false);
                        }
                    });
                    tncConsentCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                            minimalValidation(false);
                        }
                    });
                }
            }
        });
    }

    @Nullable
    private User fullValidation() {
        if (!minimalValidation(true)) {
            return null;
        }

        boolean tnc = getTncConsent();
        if (!tnc) {
            this.tncConsentCheckBox.requestFocus();
            Toast toast = Toast.makeText(getApplicationContext(), "You must agree to the Terms & Conditions to register.", Toast.LENGTH_LONG);
            toast.show();
            return null;
        }

        // No need to steal focus here as that has already been handled above
        String username = getUsername(false);
        String password = getPassword(false);
        String email = getEmail(false);
        String address = getAddress(false);
        String phone = getPhone(false);
        Gender gender = getGender(false);
        Integer temp = getAge(false);
        int age;
        if (temp != null) {
            age = temp;
        } else {
            return null;
        }
        boolean marketing = getMarketingConsent();
        return new User(username, password, email, address, phone, age, gender, marketing);
    }

    // Validate basic input fields only
    private boolean minimalValidation(boolean stealFocus) {
        if (getUsername(stealFocus) == null) {
            return false;
        }
        if (getPassword(stealFocus) == null) {
            return false;
        }
        if (getEmail(stealFocus) == null) {
            return false;
        }
        if (getAddress(stealFocus) == null) {
            return false;
        }
        if (getPhone(stealFocus) == null) {
            return false;
        }
        if (getAge(stealFocus) == null) {
            return false;
        }
        if (getGender(stealFocus) == null) {
            return false;
        }

        return true;
    }

    @Nullable
    private String getUsername(boolean stealFocus) {
        String uname = usernameEditText.getText().toString();
        if (uname.isEmpty()) {
            usernameLayout.setError("Username is missing!");
            usernameLayout.setErrorEnabled(true);
            if (stealFocus) {
                usernameEditText.requestFocus();
            }
            return null;
        }
        usernameLayout.setErrorEnabled(false);
        return uname;
    }

    @Nullable
    private String getPassword(boolean stealFocus) {
        String password = passwordEditText.getText().toString();
        if (password.isEmpty()) {
            passwordLayout.setError("Password is missing!");
            passwordLayout.setErrorEnabled(true);
            if (stealFocus) {
                passwordEditText.requestFocus();
            }
            return null;
        }
        passwordLayout.setErrorEnabled(false);
        return password;
    }

    @Nullable
    private String getEmail(boolean stealFocus) {
        String email = emailEditText.getText().toString();
        if (email.isEmpty()) {
            emailLayout.setError("Email is missing!");
            emailLayout.setErrorEnabled(true);
            if (stealFocus) {
                emailEditText.requestFocus();
            }
            return null;
        } else if (!email.contains("@")) {
            emailLayout.setError("Email is invalid!");
            emailLayout.setErrorEnabled(true);
            if (stealFocus) {
                emailEditText.requestFocus();
            }
            return null;
        }
        emailLayout.setErrorEnabled(false);
        return email;
    }

    @Nullable
    private String getAddress(boolean stealFocus) {
        String address = addressEditText.getText().toString();
        if (address.isEmpty()) {
            addresslayout.setError("Address is missing!");
            addresslayout.setErrorEnabled(true);
            if (stealFocus) {
                addressEditText.requestFocus();
            }
            return null;
        }
        addresslayout.setErrorEnabled(false);
        return address;
    }

    @Nullable
    private String getPhone(boolean stealFocus) {
        String phone = phoneEditText.getText().toString();
        if (phone.isEmpty()) {
            phoneLayout.setError("Phone number is missing!");
            phoneLayout.setErrorEnabled(true);
            if (stealFocus) {
                phoneEditText.requestFocus();
            }
            return null;
        } else if (phone.length() != 10) {
            phoneLayout.setError("Phone number should be exactly 10 digits long!");
            phoneLayout.setErrorEnabled(true);
            if (stealFocus) {
                phoneEditText.requestFocus();
            }
            return null;
        }
        phoneLayout.setErrorEnabled(false);
        return phone;
    }

    @Nullable
    private Integer getAge(boolean stealFocus) {
        String age = ageEditText.getText().toString();
        if (age.isEmpty()) {
            ageLayout.setError("Age is required!");
            ageLayout.setErrorEnabled(true);
            if (stealFocus) {
                ageEditText.requestFocus();
            }
            return null;
        }
        int ageNum;
        try {
            ageNum = Integer.parseUnsignedInt(age, 10);
        } catch (NumberFormatException e) {
            ageLayout.setError("Age is invalid!");
            ageLayout.setErrorEnabled(true);
            if (stealFocus) {
                ageEditText.requestFocus();
            }
            return null;
        }
        ageLayout.setErrorEnabled(false);
        return ageNum;
    }

    @Nullable
    private Gender getGender(boolean stealFocus) {
        Gender gender;
        @IdRes int buttonId = genderRadioGroup.getCheckedRadioButtonId();

        @IdRes final int maleBtn = R.id.maleRadioBtn;
        @IdRes final int femaleBtn = R.id.femaleRadioBtn;
        @IdRes final int unknownBtn = R.id.unknownRadioBtn;

        if (buttonId == maleBtn) {
            genderWarningTextView.setText("");
            return Gender.Male;
        } else if (buttonId == femaleBtn) {
            genderWarningTextView.setText("");
            return Gender.Female;
        } else if (buttonId == unknownBtn) {
            genderWarningTextView.setText("");
            return Gender.Unknown;
        } else {
            genderWarningTextView.setText("Select a gender!");
            if (stealFocus) {
                genderRadioGroup.requestFocus();
            }
            return null;
        }
    }

    private boolean getMarketingConsent() {
        return this.promoConsentSwitch.isChecked();
    }

    private boolean getTncConsent() {
        return this.tncConsentCheckBox.isChecked();
    }
}