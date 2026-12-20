package com.netchat.app;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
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
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.text.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.regex.*;
import org.json.*;

public class TextoActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String cor = "";
	private HashMap<String, Object> map = new HashMap<>();
	private HashMap<String, Object> status = new HashMap<>();
	
	private ArrayList<String> cores = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listMap = new ArrayList<>();
	
	private LinearLayout linear1;
	private LinearLayout linear3;
	private LinearLayout linear2;
	private EditText edittext1;
	private ImageView imageview3;
	private TextView textview2;
	private ImageView imageview2;
	private TextView textview1;
	
	private DatabaseReference Status = _firebase.getReference("Status");
	private ChildEventListener _Status_child_listener;
	private FirebaseAuth Auth;
	private OnCompleteListener<AuthResult> _Auth_create_user_listener;
	private OnCompleteListener<AuthResult> _Auth_sign_in_listener;
	private OnCompleteListener<Void> _Auth_reset_password_listener;
	private OnCompleteListener<Void> Auth_updateEmailListener;
	private OnCompleteListener<Void> Auth_updatePasswordListener;
	private OnCompleteListener<Void> Auth_emailVerificationSentListener;
	private OnCompleteListener<Void> Auth_deleteUserListener;
	private OnCompleteListener<Void> Auth_updateProfileListener;
	private OnCompleteListener<AuthResult> Auth_phoneAuthListener;
	private OnCompleteListener<AuthResult> Auth_googleSignInListener;
	private Calendar date = Calendar.getInstance();
	private SharedPreferences data;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.texto);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		linear3 = findViewById(R.id.linear3);
		linear2 = findViewById(R.id.linear2);
		edittext1 = findViewById(R.id.edittext1);
		imageview3 = findViewById(R.id.imageview3);
		textview2 = findViewById(R.id.textview2);
		imageview2 = findViewById(R.id.imageview2);
		textview1 = findViewById(R.id.textview1);
		Auth = FirebaseAuth.getInstance();
		data = getSharedPreferences("data", Activity.MODE_PRIVATE);
		
		imageview3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
			}
		});
		
		imageview2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				// Mevcut listeniz
				List<String> cores = new ArrayList<>();
				cores.add("#FF2196F3");
				cores.add("#FF009688");
				cores.add("#FFFF5722");
				cores.add("#FF607D8B");
				cores.add("#FF00BCD4");
				
				// İki farklı rastgele renk seç
				int randomIndex1 = (int)(Math.random() * cores.size());
				int randomIndex2 = (int)(Math.random() * cores.size());
				
				// Aynı renk seçilirse, ikinciyi değiştir
				while (randomIndex2 == randomIndex1) {
					randomIndex2 = (int)(Math.random() * cores.size());
				}
				
				String color1 = cores.get(randomIndex1);
				String color2 = cores.get(randomIndex2);
				
				// Gradient oluştur
				GradientDrawable gradient = new GradientDrawable(
				GradientDrawable.Orientation.TL_BR,
				new int[]{
					Color.parseColor(color1),
					Color.parseColor(color2)
				}
				);
				
				gradient.setShape(GradientDrawable.RECTANGLE);
				linear1.setBackground(gradient);
				cor = cores.get((int)(SKUtil.getRandom((int)(0), (int)(4))));
			}
		});
		
		textview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (edittext1.getText().toString().trim().equals("")) {
					SKUtil.showMessage(getApplicationContext(), "Write something");
				} else {
					if (edittext1.getText().toString().trim().length() > 500) {
						SKUtil.showMessage(getApplicationContext(), "Write something");
					} else {
						map = new HashMap<>();
						map.put("nome", data.getString("nome", ""));
						map.put("descrição", edittext1.getText().toString());
						map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
						map.put("foto", data.getString("foto", ""));
						map.put("cor", cor);
						map.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
						map.put("url", "");
						map.put("progresso", "0");
						map.put("venceu", "false");
						map.put("atualizar", "true");
						map.put("likes", "0");
						map.put("p_likes", "");
						map.put("views", "0");
						map.put("p_views", "");
						map.put("lista", "[]");
						map.put("horas", new SimpleDateFormat("HH:mm").format(date.getTime()));
						map.put("tipo", "texto");
						listMap.add(map);
						status = new HashMap<>();
						status.put("nome", data.getString("nome", ""));
						status.put("foto", data.getString("foto", ""));
						status.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
						status.put("views", "0");
						status.put("capa", "");
						status.put("atualizar", "true");
						status.put("horas", new SimpleDateFormat("HH:mm").format(date.getTime()));
						status.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
						status.put("status", new Gson().toJson(listMap));
						status.put("childkey", FirebaseAuth.getInstance().getCurrentUser().getUid());
						Status.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(status);
						finish();
					}
				}
			}
		});
		
		_Status_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						listMap = new Gson().fromJson(_childValue.get("status").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
					}
				} catch(Exception _e){
				}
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
		
		Auth_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		Auth_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_Auth_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Auth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Auth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		// Mevcut listeniz
		List<String> cores = new ArrayList<>();
		cores.add("#FF2196F3");
		cores.add("#FF009688");
		cores.add("#FFFF5722");
		cores.add("#FF607D8B");
		cores.add("#FF00BCD4");
		
		// İki farklı rastgele renk seç
		int randomIndex1 = (int)(Math.random() * cores.size());
		int randomIndex2 = (int)(Math.random() * cores.size());
		
		// Aynı renk seçilirse, ikinciyi değiştir
		while (randomIndex2 == randomIndex1) {
			randomIndex2 = (int)(Math.random() * cores.size());
		}
		
		String color1 = cores.get(randomIndex1);
		String color2 = cores.get(randomIndex2);
		
		// Gradient oluştur
		GradientDrawable gradient = new GradientDrawable(
		GradientDrawable.Orientation.TL_BR,
		new int[]{
			Color.parseColor(color1),
			Color.parseColor(color2)
		}
		);
		
		gradient.setShape(GradientDrawable.RECTANGLE);
		linear1.setBackground(gradient);
		cor = cores.get((int)(SKUtil.getRandom((int)(0), (int)(4))));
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