package com.netchat.app;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Bundle;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import de.hdodenhof.circleimageview.*;
import java.io.*;
import java.io.InputStream;
import java.text.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.regex.*;
import org.json.*;

public class LoginActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private String email = "";
	private String password = "";
	private HashMap<String, Object> map = new HashMap<>();
	private boolean dark = false;
	
	private ArrayList<HashMap<String, Object>> listMap = new ArrayList<>();
	
	private LinearLayout linear1;
	private CircleImageView circleimageview1;
	private TextView textview3;
	private EditText edittext1;
	private EditText edittext2;
	private EditText edittext3;
	private Button button1;
	private Button button2;
	private TextView textview1;
	private TextView textview2;
	
	private FirebaseAuth GoogleLogin;
	private OnCompleteListener<AuthResult> _GoogleLogin_create_user_listener;
	private OnCompleteListener<AuthResult> _GoogleLogin_sign_in_listener;
	private OnCompleteListener<Void> _GoogleLogin_reset_password_listener;
	private OnCompleteListener<Void> GoogleLogin_updateEmailListener;
	private OnCompleteListener<Void> GoogleLogin_updatePasswordListener;
	private OnCompleteListener<Void> GoogleLogin_emailVerificationSentListener;
	private OnCompleteListener<Void> GoogleLogin_deleteUserListener;
	private OnCompleteListener<Void> GoogleLogin_updateProfileListener;
	private OnCompleteListener<AuthResult> GoogleLogin_phoneAuthListener;
	private OnCompleteListener<AuthResult> GoogleLogin_googleSignInListener;
	private Intent intent = new Intent();
	private Calendar date = Calendar.getInstance();
	private DatabaseReference Contas = _firebase.getReference("Contas");
	private ChildEventListener _Contas_child_listener;
	private SharedPreferences data;
	private DatabaseReference Status = _firebase.getReference("Status");
	private ChildEventListener _Status_child_listener;
	private SharedPreferences fordark;
	private ProgressDialog p;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.login);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		_app_bar = findViewById(R.id._app_bar);
		_coordinator = findViewById(R.id._coordinator);
		_toolbar = findViewById(R.id._toolbar);
		setSupportActionBar(_toolbar);
		getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		getSupportActionBar().setHomeButtonEnabled(true);
		_toolbar.setNavigationOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _v) {
				onBackPressed();
			}
		});
		linear1 = findViewById(R.id.linear1);
		circleimageview1 = findViewById(R.id.circleimageview1);
		textview3 = findViewById(R.id.textview3);
		edittext1 = findViewById(R.id.edittext1);
		edittext2 = findViewById(R.id.edittext2);
		edittext3 = findViewById(R.id.edittext3);
		button1 = findViewById(R.id.button1);
		button2 = findViewById(R.id.button2);
		textview1 = findViewById(R.id.textview1);
		textview2 = findViewById(R.id.textview2);
		GoogleLogin = FirebaseAuth.getInstance();
		data = getSharedPreferences("data", Activity.MODE_PRIVATE);
		fordark = getSharedPreferences("darkmode", Activity.MODE_PRIVATE);
		
		button1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if ((edittext2.getText().toString().length() > 0) && (edittext3.getText().toString().length() > 0)) {
					GoogleLogin.signInWithEmailAndPassword(edittext2.getText().toString(), edittext3.getText().toString()).addOnCompleteListener(LoginActivity.this, _GoogleLogin_sign_in_listener);
					p = new ProgressDialog(LoginActivity.this);
					p.setMessage("Logging in...");
					p.setMax((int)2);
					p.setProgress((int)2);
					p.setCancelable(true);
					p.setCanceledOnTouchOutside(false);
					p.show();
				} else {
					SKUtil.showMessage(getApplicationContext(), "all fields required");
				}
			}
		});
		
		button2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if ((edittext1.getText().toString().length() > 0) && ((edittext2.getText().toString().length() > 0) && (edittext3.getText().toString().length() > 0))) {
					GoogleLogin.createUserWithEmailAndPassword(edittext2.getText().toString(), edittext3.getText().toString()).addOnCompleteListener(LoginActivity.this, _GoogleLogin_create_user_listener);
					p = new ProgressDialog(LoginActivity.this);
					p.setMessage("Creating account...");
					p.setMax((int)2);
					p.setProgress((int)2);
					p.setCancelable(true);
					p.setCanceledOnTouchOutside(false);
					p.show();
				} else {
					SKUtil.showMessage(getApplicationContext(), "all fields required");
				}
			}
		});
		
		textview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				button1.setVisibility(View.GONE);
				textview1.setVisibility(View.GONE);
				edittext1.setVisibility(View.VISIBLE);
				button2.setVisibility(View.VISIBLE);
				textview2.setVisibility(View.VISIBLE);
			}
		});
		
		textview2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				edittext1.setVisibility(View.GONE);
				button2.setVisibility(View.GONE);
				textview2.setVisibility(View.GONE);
				button1.setVisibility(View.VISIBLE);
				textview1.setVisibility(View.VISIBLE);
			}
		});
		
		_Contas_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Contas.addChildEventListener(_Contas_child_listener);
		
		_Status_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Status.addChildEventListener(_Status_child_listener);
		
		GoogleLogin_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		GoogleLogin_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		GoogleLogin_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		GoogleLogin_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		GoogleLogin_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		GoogleLogin_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		GoogleLogin_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_GoogleLogin_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				if (_success) {
					map = new HashMap<>();
					map.put("nome", edittext1.getText().toString());
					map.put("foto", "");
					map.put("descrição", "This user has not added any description");
					map.put("status", "");
					map.put("gênero", "I prefer not to say");
					map.put("dia", "");
					map.put("mês ", "");
					map.put("ano", "");
					map.put("online", "");
					map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
					map.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
					map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
					map.put("backup", "");
					map.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
					map.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
					Contas.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
					intent.setClass(getApplicationContext(), HomeActivity.class);
					startActivity(intent);
					finish();
				} else {
					SKUtil.showMessage(getApplicationContext(), _errorMessage);
				}
			}
		};
		
		_GoogleLogin_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				if (_success) {
					SKUtil.showMessage(getApplicationContext(), "logged in as".concat(FirebaseAuth.getInstance().getCurrentUser().getEmail()));
					intent.setClass(getApplicationContext(), HomeActivity.class);
					startActivity(intent);
					finish();
				} else {
					SKUtil.showMessage(getApplicationContext(), _errorMessage);
				}
			}
		};
		
		_GoogleLogin_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		setTitle("Login & Register");
		if (getSupportActionBar() != null) {
			getSupportActionBar().setDisplayHomeAsUpEnabled(false);
		}
		if ((FirebaseAuth.getInstance().getCurrentUser() != null)) {
			intent.setClass(getApplicationContext(), HomeActivity.class);
			startActivity(intent);
			finish();
		}
		button2.setVisibility(View.GONE);
		textview2.setVisibility(View.GONE);
		edittext1.setVisibility(View.GONE);
	}
	private ProgressDialog prog;
	{
	}
	
	@Override
	public void onStart() {
		super.onStart();
		_Check_Dark_Mode();
		if (dark) {
			fordark.edit().putString("darkmode", "true").commit();
			linear1.setBackgroundColor(0xFF1A1A1A);
			button1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)55, 0xFF2B2B2B));
			button2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)55, 0xFF0C81DE));
			edittext1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)25, (int)4, 0xFF0C81DE, 0xFF1A1A1A));
			edittext2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)25, (int)4, 0xFF0C81DE, 0xFF1A1A1A));
			edittext3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)25, (int)4, 0xFF0C81DE, 0xFF1A1A1A));
			button1.setTextColor(0xFFFFFFFF);
			button2.setTextColor(0xFFFFFFFF);
			textview1.setTextColor(0xFF424242);
			textview2.setTextColor(0xFF424242);
			textview3.setTextColor(0xFFFFFFFF);
			edittext1.setTextColor(0xFFFFFFFF);
			edittext2.setTextColor(0xFFFFFFFF);
			edittext3.setTextColor(0xFFFFFFFF);
			edittext1.setHintTextColor(0xFFFFFFFF);
			edittext2.setHintTextColor(0xFFFFFFFF);
			edittext3.setHintTextColor(0xFFFFFFFF);
			getWindow().setStatusBarColor(0xFF1A1A1A);
			getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF1A1A1A));
		} else {
			linear1.setBackgroundColor(0xFFFFFFFF);
			button1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)55, 0xFF2B2B2B));
			button2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)55, 0xFF0C81DE));
			edittext1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)25, (int)4, 0xFF0C81DE, 0xFFFFFFFF));
			edittext2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)25, (int)4, 0xFF0C81DE, 0xFFFFFFFF));
			edittext3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)25, (int)4, 0xFF0C81DE, 0xFFFFFFFF));
			edittext1.setHintTextColor(0xFF000000);
			edittext2.setHintTextColor(0xFF000000);
			edittext3.setHintTextColor(0xFF000000);
			edittext1.setTextColor(0xFF000000);
			edittext2.setTextColor(0xFF000000);
			edittext3.setTextColor(0xFF000000);
			button1.setTextColor(0xFFFFFFFF);
			button2.setTextColor(0xFF000000);
			textview1.setTextColor(0xFF757575);
			textview2.setTextColor(0xFF757575);
			textview3.setTextColor(0xFF000000);
			getWindow().setStatusBarColor(0xFF5294C3);
			getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF5294C3));
			fordark.edit().putString("darkmode", "false").commit();
		}
	}
	public void _ProgresbarShow(final String _title) {
		prog = new ProgressDialog(LoginActivity.this);
		prog.setMax(100);
		prog.setMessage(_title);
		prog.setIndeterminate(true);
		prog.setCancelable(false);
		prog.show();
	}
	
	
	public void _ProgresbarDimiss() {
		if(prog != null)
		{
			prog.dismiss();
		}
	}
	
	
	public void _Check_Dark_Mode() {
		int nightModeFlags = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
		dark = true;
		dark = (nightModeFlags == android.content.res.Configuration.UI_MODE_NIGHT_YES);
	}
	
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}